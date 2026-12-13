# 3 · FHIR datatypes and shared terminology

[Hierarchy](01-hierarchy.md) · [R5 datatype inventory and specification links](../hcim-datatypes.md#complete-r5-type-dispositions)

Adopt the inventory's 71 type dispositions for native preservation, with the following replacements for the earlier HCIM Identifier, Reference and coding rules. Use [R5 5.0.0](https://hl7.org/fhir/R5/datatypes.html) as the default semantic definition. Apply actual release, profile, slicing, bindings and invariants at the boundary. Type names here denote canonical values, independent of a Java library. Native Element.id and extensions are value metadata, separate from cim.Element mechanics.

## Field decisions

These are selected base paths. Each item is optional singular unless marked + (1..\*), ! (1..1) or \* (0..\*). A required element still obeys FHIR primitive extension rules. Keep primitive metadata at every legal occurrence.

| EIS or exchange path | Candidate canonical field and constraint |
|---|---|
| Identifier string use/type/system/value, assigner | use code, type CodeableConcept, system uri, value string, period Period, assigner Reference(Organization). Preserve leading zeroes. A partial identifier can survive without supporting a join. |
| ElementReference used for a FHIR target | Reference has reference string, type uri, identifier Identifier and display string. Preserve extensions and the applicable presence invariant. Keep literal and logical forms together even in dispute. Validate stated type against resolvable target. No mandatory list of keys. |
| HumanName, Address, ContactPoint | Keep text, family, given\*, prefix\*, suffix\*, line\*, locality and country strings as applicable. Use code for name/address use, address type, contact system/use. Retain Period on each. Contact rank positiveInt, require system if value supplied. |
| Person and Patient | identifier\*, name\*, address\*, telecom\*, gender code, birthDate date, active boolean. Preserve absence separately from false. Person.link\* has target! and assurance code per link. Patient.maritalStatus CodeableConcept, deceased[x] boolean or dateTime, multipleBirth[x] boolean or integer. Never populate both alternatives. |
| Practitioner.qualification\* | identifier\*, code CodeableConcept!, period Period, issuer Reference(Organization). Keep role specialties on the appropriate role. |
| PractitionerRole | practitioner and organization optional typed References, period Period, code\* and specialty\* CodeableConcept, location\*, healthcareService\* and endpoint\* typed References, contact\* ExtendedContactDetail, availability\* Availability. |
| Organization and HealthcareService | type\* CodeableConcept and contact\* ExtendedContactDetail. Service category\*, specialty\*, communication\* and program\* use CodeableConcept. Keep eligibility\* grouped with code and markdown comment. appointmentRequired is optional boolean. |
| Location | status and mode code, operationalStatus Coding, type\* CodeableConcept, form CodeableConcept, hoursOfOperation\* Availability. Position, if present, requires decimal longitude and latitude, altitude optional. |
| Observation | status code!, code CodeableConcept!, subject Reference, effective[x] dateTime, Period, Timing or instant. value[x] at most one permitted choice. Preserve component\* with code! and its own value choice. At each level dataAbsentReason requires absent value. Apply obs-7 for same-code components. |
| Quantity | value decimal, comparator code, unit string, system uri, code code. Require system with code. SimpleQuantity excludes comparator. Do not convert a bounded quantity into an equality. |
| ArchiMate strings | Relationship type follows subclass. Access mode is a constrained enum. Keep Influence strength where meaningful. Use domain vocabularies for typed status and preserve genuine free text. |

Period bounds are optional dateTime with inclusive native end and ordered bounds when both known. Retain partial dates, decimal scale, offsets, instant precision, absent versus empty and primitive array alignment. Distinguish uri, url, canonical with optional version/fragment and id. CodeableReference keeps both permitted channels under profile rules. Preserve Narrative XHTML, Attachment bytes or URL and signature coverage. Preserve BackboneElement groups, modifier placement and element ids. An Extension has url and nested extensions or value[x], never both. Unknown modifiers or implicit rules block affected interpretation. A code with a required binding remains a coded primitive.

Resource carries id, meta, implicitRules and language as allowed. DomainResource adds narrative, contained resources, extension and modifierExtension. Enforce containment restrictions, fragment and back-reference scope. Binary, Bundle and Parameters lack these root additions. Keep entry fullUrl, reference base, requests, conditions, responses and order in Bundle. Basic requires profile-specific interpretation. Parameters requires operation, direction and name with the permitted value/resource/part choice. Preserve canonical publication URL, business version, algorithm and metadata as defined for each resource. None supplies IU revision.

## Coding proposal

* **Coding** preserves optional system uri, version string, code code, display string and userSelected boolean with extensions. Keep language context, untranslated spellings and partial occurrences. **CodeableConcept** holds coding 0..* in occurrence order and text 0..1. Preserve text-only concepts. Require usable meaning for the intended interpretation. Display alone cannot establish a code.
* **ManagedCode** is a governed interpretation of a coding. Require definingSystem Topic, value Topic and a released vocabulary binding. Optional instanceAuthority Topic and description. Retain omission even if a binding defaults authority to definingSystem. **PrioritizedManagedCode extends ManagedCode** adds PRIMARY, SECONDARY, ALTERNATIVE or NONE (default). Tied primaries are allowed. This is local preference, independent of userSelected, evidence quality and clinical priority.
* Associate zero or one selected managed interpretation with each occurrence for a particular mapping and purpose. Keep the source Coding even when unmapped. Alternative candidate mappings stay unresolved in transformation evidence. A canonical author can supply the managed value and its governed coding explicitly. No parallel mutable set, forced unique Topic, concept-wide system or fabricated display.
* Record system URI and actual code-system version when known, value set and expansion version, binding strength, mapping release, direction, context and equivalence grade. Missing version remains missing. An approved default must be evidenced separately. Keep mutable dataset membership outside model definitions.

| Comparison | Rule and example |
|---|---|
| Structural equality | Compare all stored fields including order, duplicates, absent authority, priority and extensions. Compare Topic entries including versions. Hash the same fields. A changed spelling changes the record. |
| Search | Topic path equality or a TopicMask may find candidates. Same path across releases may match. Text-only concepts share no code. |
| Meaning | Require compatible system, code, release and interpretation under the named binding or a validated translation for that purpose. Different displays can denote one meaning. A reused code with changed meaning must not match. Unknown compatibility remains unresolved. |

**Naming API decision.** [Topic](../../src/main/java/net/fhirfactory/harmonia/model/core/naming/Topic.java) has no getShortName(). Recommend omitting ManagedCode.getShortName() from the first API. If the requirement is the last value, explicitly document value.getFriendlyName() for that use. getName() joins values and getRelativeName() encodes qualifier and value. A future getShortName() delegation requires a separately approved Naming contract and tests for escaped values, versions and collisions. No Naming change here.

## Release discrimination

Share one canonical vocabulary where meaning is proven. Bind by standard, exact release, profile and version, interaction and interpretation release. Use a distinct concept path where a meaning differs and consumers compare only paths. Preserve exact bindings even for shared meanings. Never infer compatibility from Topic.equals.

For example R4 4.0.1 Encounter.class is one required Coding. R5 class is zero or more CodeableConcepts. Preserve groups, text and occurrence order. One compatible R4 coding can populate one R5-shaped group with its source binding. Two groups or no class cannot silently become one required R4 coding. Refuse a lossless downgrade absent an approved preserving rule. Patient demographics may share a meaning while policy bindings remain separate. Review RequestGroup to RequestOrchestration field by field.
