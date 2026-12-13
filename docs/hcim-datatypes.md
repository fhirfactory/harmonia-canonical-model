# Datatypes and terminology

[Candidate architecture](hcim-candidate-architecture.md) · R1, R2, R4, N and G02 A05

## Identifiers and references

Start with [R5 Identifier](https://hl7.org/fhir/R5/datatypes.html#Identifier). Preserve use, type (CodeableConcept), system (URI namespace), value (string), period and assigner (organisation Reference), each 0..1 in base R5. A namespace need not be the assigner, service endpoint or asserting organisation. Retain leading zeroes, case, escaping and reuse periods. Scope comparison by registry rules, tenant, type and effective time. A partial native identifier can be retained without being usable for matching.

**HCIM Reference** has identifiers 1..*, optional targetType (released kind constraint) and optional ApplicationInterface. Each identifier denotes the same intended target. Require at least one usable value and known namespace or explicit source scope. Distinguish business and native keys by scheme. Preserve contradictions for adjudication rather than selecting the first resolvable identifier. A version intrinsic to identity uses a scheme-defined versioned key, for example a scoped FHIR history URI retained verbatim. A request for a state at a date belongs to the association selector. No appended IU revision.

ApplicationInterface describes a service access point, optionally citing protocol, endpoint and contract version. Allow a bounded descriptor by key to avoid recursive object graphs including assigners. Multiple access points belong in the catalogue. An identifier remains valid without a route. Resolve through the appropriate authority subject to permission, type, period and version checks. An address supplies neither credentials nor permission to invoke anything. Distinguish inaccessible, ambiguous and missing targets internally. See [validation](hcim-relationships.md).

| Source | Treatment |
|---|---|
| [R5 Reference](https://hl7.org/fhir/R5/references.html) | Keep literal reference, type, single logical identifier, display and extensions, including original base, Bundle fullUrl or containing scope. Local #id is local only. Preserve relative paths and history. Map a literal to a native scoped key only with governing context. Display-only or unusable references remain native with unresolved interpretation. Never fabricate an identifier. |
| HCIM → R5 | Restore the source form on unchanged replay. For newly authored multi-key references select a permitted literal and/or one identifier by target profile. Carry alternatives only via sanctioned structures or extensions. Otherwise report loss and withhold a required lossless export. Interface metadata is private unless explicitly bound. |
| Topic and TopicMask | Name/classify and select within Naming. Neither implies subject identity or network resolution. No automatic URI parsing into Topic entries. |
| IU relationship and operational references | Keep IU URI links, exact InformationUnitReference, SoftwareComponentInstanceReference and work identifiers in typed fields beside domain references. Preserve canonical forms. No coercion through Identifier. |

## Coding contract

| Candidate value | Shape and semantics |
|---|---|
| ManagedCode | definingSystem Topic 1, instanceAuthority Topic 0..1 (effective default definingSystem), value Topic 1, description String 0..1. Define system as vocabulary owner namespace, instance authority as authority for this instantiation, independently of assertion author. |
| PrioritizedManagedCode | Specialises ManagedCode with priority PRIMARY, SECONDARY, ALTERNATIVE or NONE. Permit multiple PRIMARY values. NONE expresses no stated preference. |
| CodeableConcept | codeSet list of PrioritizedManagedCode, conceptDescription and conceptDisplay optional strings. Allow text-only meaning. Require meaningful content for interpreted values. Preserve source ordering separately. |

* Require unique value within a concept by Topic equality, even across systems. Define governed system-qualified value paths with reversible mappings. Reject collisions in the interpreted set while preserving native codings. Do not discard parallel releases, distinct displays or repeated occurrences. Topic equality ignores versions. Check exact version evidence separately for translation and validation. Never use a mask as a code.
* Concept equality compares the unordered collection of full (definingSystem, instanceAuthority, value, description) tuples plus both concept strings. Ignore only priority and order. Compare strings exactly and Topics by their existing equality. Hash the same fields order-independently. Recommend comparing stored optional authority to preserve absent versus explicit default while using the effective authority for interpretation. Confirm this edge case with the architect. Keep release-sensitive comparison separate.
* sharesCodeWith means a nonempty intersection of value Topics. Swapping order and priorities preserves equality. Changing one description breaks equality while preserving overlap. Two text-only copies can be equal and share no code. Version-only variants can overlap despite changed meaning. Neither predicate certifies clinical equivalence.
* Requested ManagedCode.getShortName() delegates to value.getShortName(). **Blocked API detail** — [Topic](../src/main/java/net/fhirfactory/harmonia/model/core/naming/Topic.java) has no such method. getFriendlyName returns last value and getRelativeName encodes qualifier and value. Preserve the proposed delegation as pending Naming review. No silent alias or API change.
* FHIR Coding.system, version, code, display and userSelected need explicit native preservation. Neither priority nor authority corresponds to userSelected. CodeableConcept.text need not equal a preferred display. Keep source text, exact versions, language, translations, extensions and absent fields. A partial Coding need not qualify as ManagedCode. Require released maps with direction, context, equivalence grade, unmapped handling and evidence. Calliope-Models release definitions cannot decide mutable DataSets membership. Reproduce binding strength and applicable value set version at validation time. Keep R4 4.0.1 and R5 5.0.0 distinct ([compatibility](hcim-compatibility.md)).

## Complete R5 type dispositions

Inventory from [5.0.0 profiles-types.json](https://hl7.org/fhir/R5/profiles-types.json) (SHA-256 prefix 0665193eff0b), [datatypes](https://hl7.org/fhir/R5/datatypes.html), [metadata types](https://hl7.org/fhir/R5/metadatatypes.html), [extensions](https://hl7.org/fhir/R5/extensibility.html) and [JSON](https://hl7.org/fhir/R5/json.html). All 71 StructureDefinitions including abstract and constrained forms. **Keep** reuses semantics directly, without mandating a library. **Map** requires care when projecting a native value. **Own** adds the HCIM counterpart above. **Base** retains only native structure. In all cases preserve native element ids, allowed extensions, primitive metadata including arrays with absent values, exact choice types, constraints and significant ordering. Apply profile narrowing at the boundary. Internal additions never become implicit FHIR fields.

| Types | Decision | Preservation or check |
|---|---|---|
| Base, Element, DataType, PrimitiveType | Base | Native abstraction and element metadata where supported. No HCIM superclass obligation. |
| BackboneElement, BackboneType | Base | Preserve owner path and local modifier scope. Interpret modifiers before projecting children. |
| boolean, integer, positiveInt, unsignedInt | Keep | Respect ranges, distinguish absent, false and zero. |
| integer64, decimal | Map | JSON string for integer64, preserve decimal precision and trailing significant zeros. |
| string, markdown, code, id | Keep | Distinct whitespace, rendering and lexical constraints. No case folding. |
| uri, url, oid, uuid | Keep | Retain scheme and URN forms. No implicit dereference or IU identity. |
| canonical | Map | Preserve canonical URL, optional business version and fragment. No REST history substitution. |
| date, dateTime, instant, time | Map | Retain partial precision, zone requirements and fractions. Never invent midnight or a zone. |
| base64Binary | Keep | Preserve octets and content associations. |
| xhtml, Narrative | Map | Preserve constrained XHTML div, namespace, status and additional clinical meaning. Safe presentation separate from source. |
| Identifier, Reference | Own | Apply scope and cardinality rules above. |
| Coding, CodeableConcept | Own | Keep native coding detail beyond Topic-based equality. |
| CodeableReference | Map | Preserve concept and reference together when supplied, evaluate consistency and target binding. |
| Quantity | Map | Keep value, comparator, human unit, system and code. Validate UCUM when applicable. Never turn a bound into a point. |
| SimpleQuantity, MoneyQuantity | Map | Respect constrained Quantity profiles incl. comparator restrictions. Keep currency quantity distinct from Money. |
| Age, Count, Distance, Duration | Keep | Preserve specialised unit, dimension and value restrictions. No automatic calendar conversion. |
| Range, Ratio, RatioRange | Keep | Maintain comparable limits, numerator bounds, denominator and units. |
| Money, MonetaryComponent | Keep | Currency, factor, component type and amounts remain separate. |
| Period | Map | Inclusive native boundaries, precision and open ends. Preserve original when deriving half-open schedules. |
| Timing | Map | Event list, coded schedule, repeat, bounds, offsets and modifiers. No inferred administered doses. |
| Availability | Map | Day windows and exceptions require local time context. No booking guarantee. |
| HumanName | Keep | Ordered parts, full text, use, period, cultural variants. No mandatory family name. |
| Address | Keep | Lines in order, text, type, use, jurisdiction and period. No assumed coordinates. |
| ContactPoint | Keep | System, value, use, rank and period. No consent inference. |
| ContactDetail, ExtendedContactDetail, Contributor | Keep | Preserve purpose, names, organisation, applicable time and contributor roles where defined. |
| VirtualServiceDetail | Map | Channel, address choice, links and sensitive session data require controlled disclosure. |
| Annotation | Keep | Author choice, time and markdown. Distinguish recorder from source. |
| Attachment | Map | Bytes or URL, media, language, size, hash, title, dimensions, creation and retrieval context. Track applicable binary version. |
| Signature | Map | Keep original signed material, signer, delegation, time, formats and bytes. Reformatting can invalidate verification. |
| SampledData | Map | Origin, scaling, bounds, interval units, dimensions, offsets, code map and exceptional samples. |
| Dosage | Map | Preserve text, sequences, timing, as-needed conditions, routes, rates, maxima and modifiers. |
| MarketingStatus, ProductShelfLife | Map | Preserve jurisdictions, dated status or shelf period choice, precautions and modifiers. |
| DataRequirement, ParameterDefinition | Keep | Retain filters, profile, sorting, usage and cardinality. No query execution. |
| Expression, TriggerDefinition | Map | Retain language, expression/reference, event, data and timing choices. No automatic execution. |
| RelatedArtifact, UsageContext | Keep | Preserve typed link variants, publication context and coded applicability. |
| ElementDefinition | Map | Retain paths, slicing, cardinality, bindings, invariants, flags and choice constraints in native profiles. |
| Extension | Map | Preserve URL, nesting versus value choice, placement and release. Unknown modifier semantics block affected interpretation. |
| Meta | Map | Preserve versionId, lastUpdated, source, profiles, security and tags. Never substitute IU revision or trust labels as policy. |
