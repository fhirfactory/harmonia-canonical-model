# 03 · Candidate disposition matrix

**Investigation only.** P Patient, R PractitionerRole, E Encounter, L Plan. Numbers denote note sections. Each row counts once, including preliminary Roster fields and the 81 distinct R5 table claims assessed separately from model fields. Repeated examples and conclusions count under their underlying provision. The superseded P5.5 sketch is recorded as one conflict. Counts measure review scope, never implementation effort or mapping completeness.

Read each field against its named owner and the [source and test inventory](02-existing-model-inventory.md). For absent owners compare P with Patient, R with PractitionerRole, E with Encounter and L with CarePlan plus the listed foundation types. New means missing semantic representation, which may be a binding or field on a reusable type. Conformance is limited to the stated capability. A field may need adding even where target detail is deferred. Open design items are separated from structural findings. D-numbers refer to the [decision register](06-outstanding-architectural-decisions.md).

| Code | Disposition | Count |
|---|---|---:|
| C | Existing — conformant | 27 |
| A | Existing — adaptation required | 66 |
| X | Existing — semantic conflict | 20 |
| N | New — required | 103 |
| I | Inherited — conformant | 5 |
| R | Redundant | 3 |
| D | Deferred | 26 |
| U | Unresolved | 33 |
| | **Total** | **283** |

## Decision cross-reference

Each unresolved row falls within the following review requests. The identifiers group choices that depend on the same architectural rule. Field declarations were checked against all 107 occurrences in the four class sketches, including the superseded P5.5 field and the preliminary Roster fields. A field alone can use a different Java accessor name. The two relationships conflicts concern the conventional same-name accessor and its meaning.

| Note sections | Decision requests |
|---|---|
| P3–6 | D02–05 identity, responsibilities, time and party targets, D06 nomination, D07 relationship terms |
| P7–11 | D01 summary and preference values, D04 time, D05 consent and directives, D06 communication, D14 vocabulary |
| R3–8 | D02–04 identity, qualifications and time, D07–08 context and organisational facts, D14 bindings |
| R9–13 | D06–08 address, service and Roster boundaries |
| E3–8 | D02–04 reference integrity, responsibility and time, D06 contact, D09 lifecycle and recursion, D13 Plan target |
| E9–18 | D01 summary, D03 duties, D09–11 scope and evidence, D13 initiation, D14 governed concepts |
| L4–13 | D01–04 evidence and time, D07 inherited views, D11–14 clinical information, graph, Task and terminology |
| P12 R12 E19 L14/18 | D15–17 manifestations, semantic preservation and verification, plus the family decisions above |

## Patient

| Note | Class, field or scope | Code | Implementation evidence and reason |
|---|---|---|---|
| P2 | Provision | I | Local identity and intrinsic digest for Patient, contexts and roles via Element. Durable cross-root identity remains D02. |
| P3 | Provision | X | Registration as constitutive Assignment and patientRole per old Patient.java contradict direct collaboration. No PatientManifestation or required PatientRole. |
| P3 | Provision | N | Person needs independent demographic authority. BusinessActor reusable but field-free. |
| P4 | `Patient extends CompositeBusinessElement` | A | Keep CompositeBusinessElement and keyed constructors. Replace registration-centred contents. |
| P4 | `Patient.person · InternalReference` | X | Contained BusinessActor person violates independent identity. Registration Snapshot fixture shows a possible pin. |
| P4 | `Patient.healthcareContexts · List<InternalReference>` | N | No collaboration list. Registration cannot span providers. |
| P4 | `Patient.relatedPersons · List<InternalReference>` | N | No scoped personal role links. |
| P4 | `Patient.communicationRequirements · List<CommunicationRequirement>` | N | Telecom lists addresses of channels without requirements. |
| P4 | `Patient.healthcarePreferences · List<HealthcarePreference>` | N | No graded healthcare preferences. |
| P4 | `Patient.healthcareDirectives · List<InternalReference>` | N | No independent directive links. |
| P4 | `Patient.consents · List<InternalReference>` | N | No consent links. Policy decisions cannot supply these. |
| P4 | `Patient.currentDisposition · PatientDisposition` | N | No assessed cross-context summary. |
| P4 | `Patient.intendedDisposition · PatientDisposition` | N | No distinct summary of recorded intent. |
| P5 | `HealthcareContext extends BusinessCollaboration` | N | Open BusinessCollaboration fits persistent Person/provider collaboration. No concrete manifestation with its own lifecycle. |
| P5 | `HealthcareContext.person · InternalReference` | N | New participant reference must agree with Patient.person. |
| P5 | `HealthcareContext.provider · InternalReference` | N | Managing organisation denotes custody and cannot establish provider. |
| P5 | `HealthcareContext.service · InternalReference` | N | BusinessService is available but no scoped service link. |
| P5 | `HealthcareContext.identifiers · List<Identifier>` | A | Move applicable Patient.identifiers occurrences here without moving unrelated identifiers. |
| P5 | `HealthcareContext.purposes · List<CodeableConcept>` | N | No repeated purposes. Changes must leave context identity stable. |
| P5 | `HealthcareContext.responsibilities · List<InternalReference>` | A | Reuse Assignment endpoints with designated duty evidence. Registration has different meaning. |
| P5 | `HealthcareContext.status · HealthcareContextStatus` | N | No collaboration lifecycle. Patient.active describes record use. |
| P5 | `HealthcareContext.temporalScope · EffectiveDateTime` | U | No EffectiveDateTime. Point versus interval unresolved in D04. |
| P5 | Provision | U | HealthcareContextStatus, provider/service targets and cardinalities absent from BusinessCollaboration, D05. |
| P5 | Provision | X | P5.5 Encounter extends BusinessInteraction with healthcareContext. E3–4 explicitly supersede both provisions. |
| P6 | `RelatedPerson extends BusinessRole` | N | BusinessRole supports a capacity independent of Person and Assignment. No patient-relative subtype. |
| P6 | `RelatedPerson.person · InternalReference` | N | No reference to the related individual. |
| P6 | `RelatedPerson.patient · InternalReference` | N | No inverse patient scope. |
| P6 | `RelatedPerson.healthcareContext · Optional<InternalReference>` | N | Absent context means patient-wide. Existing roles lack this optional link. |
| P6 | `RelatedPerson.relationships · List<Topic>` | X | Element.relationships() returns contained edges. Relationship Topics require separate naming and vocabulary. |
| P6 | `RelatedPerson.temporalScope · EffectiveDateTime` | U | EffectiveDateTime meaning unknown. No role period inherited. |
| P6 | Provision | U | ContactDesignation absent. Organisation may be nominated independently of RelatedPerson, D06. |
| P6 | Provision | U | Relationship Topics need governed multiplicity and context rules, D05. |
| P7 | `CommunicationRequirement` | N | No grouped cross-scope value. ContactPoint gives channel details only. |
| P7 | `CommunicationRequirement.language · CodeableConcept` | N | CodeableConcept can carry language but no preference group exists. |
| P7 | `CommunicationRequirement.communicationMethod · CodeableConcept` | N | Need coded method independently of language. |
| P7 | `CommunicationRequirement.requirementLevel · CommunicationRequirementLevel` | N | No distinction between acceptable, preferred and required. |
| P7 | `CommunicationRequirement.interpreterRequired · boolean` | N | No interpreter indicator. Primitive boolean would collapse missing into false. |
| P7 | `CommunicationRequirement.additionalInstructions · String` | N | No communication-specific instructions. |
| P7 | Provision | N | CommunicationRequirementLevel ACCEPTABLE, PREFERRED, REQUIRED missing from datatypes. |
| P7 | Provision | U | Person/context communication and context preferences mentioned but slots, optionality and scope precedence unspecified, D06. |
| P8 | `HealthcarePreference extends ElementDigestEntry` | X | ElementDigestEntry is final. Additional equality-relevant value components need D01. |
| P8 | `HealthcarePreference.preferenceLevel · PreferenceLevel` | U | PreferenceLevel unbound and distinct from communication level. |
| P8 | `HealthcarePreference.temporalScope · EffectiveDateTime` | U | No accepted EffectiveDateTime alias or validity rule. |
| P8 | Provision | C | Entry sequence, qualifier, structure and value already available as immutable components. No inheritance implied. |
| P9 | Provision | N | First-class cross-domain Consent missing. Security comparator evidence in 04. |
| P9 | Provision | D | Detailed Consent model expressly reserved. Themis remains decision authority. |
| P10 | Provision | D | HealthcareDirective target required but detailed Clinical Services definition deferred. |
| P11 | `PatientDisposition extends ElementDigest` | X | ElementDigest final with private constructor. Derived scope differs from intrinsic digest. |
| P11 | `PatientDisposition.assessedAt · Instant` | N | No digest assessment instant. Aspect time qualifies a single assertion. |
| P11 | Provision | U | Validity, derivation, refresh and persistence of concurrent dimensions unresolved for both summaries, D01. |
| P12 | `R5 identifier` | A | Patient.identifiers lacks allocation to three identity scopes. |
| P12 | `R5 active` | U | Boolean exists. Context lifecycle cannot necessarily reproduce record use. |
| P12 | `R5 name` | A | Move names to evidenced Person with source variants. |
| P12 | `R5 telecom` | A | Split telecom by owner retaining ContactPoint periods. |
| P12 | `R5 gender` | A | Coding gender needs administrative meaning and source occurrence. |
| P12 | `R5 birthDate` | A | FhirDate preserves precision. Person target missing. |
| P12 | `R5 deceased[x]` | N | No grouped boolean/dateTime choice. |
| P12 | `R5 address` | A | Reassign addresses with scope evidence. |
| P12 | `R5 maritalStatus` | N | No marital CodeableConcept slot. |
| P12 | `R5 multipleBirth[x]` | N | No boolean/integer choice. |
| P12 | `R5 photo` | N | No photo Attachment support identified. |
| P12 | `R5 contact` | N | No grouped designation with relationships, organisation and period. |
| P12 | `R5 communication` | N | No preferred flag presence plus required language group. |
| P12 | `R5 generalPractitioner` | A | Preserve GP references. No automatic responsibility assertion. |
| P12 | `R5 managingOrganization` | A | Preserve designation and reconcile custodian link. |
| P12 | `R5 link` | N | No typed directional record link or uncertain correspondence. |
| P13 | Provision | C | No Twin dependency in Element or four Java candidates. Applies also R14 E20 L15–16. |

## PractitionerRole

| Note | Class, field or scope | Code | Implementation evidence and reason |
|---|---|---|---|
| R3 | Provision | N | Practitioner needs independent professional identity. BusinessActor fits but lacks professional facts. |
| R4 | `PractitionerPosition extends DataObject` | N | DataObject is open and fits a reusable static definition. No archetype implementation. |
| R4 | `PractitionerPosition.title · CodeableConcept` | A | Existing role.codes repeats. One designation cannot absorb all codes. |
| R4 | `PractitionerPosition.specialties · List<CodeableConcept>` | A | Existing specialties can supply evidenced archetype requirements only. |
| R4 | `PractitionerPosition.characteristics · ElementDigest` | A | ElementDigest usable. Distinguish archetype characteristics from inherited general digest. |
| R4 | `PractitionerPosition.contact · List<ExtendedContactDetail>` | A | Reuse contacts as templates only where evidenced. |
| R4 | `PractitionerPosition.communication · List<CommunicationRequirement>` | N | No communication definitions. Consider P7 language and method. |
| R4 | `PractitionerPosition.endpoints · List<InternalReference>` | N | No endpoint template links. Concrete addresses belong to role. |
| R5 | `PractitionerRole extends BusinessRole` | X | Current CompositeBusinessElement aggregates roles. Required BusinessRole must persist through vacancy. |
| R5 | `PractitionerRole.practitionerPosition · InternalReference` | N | No independent position target. |
| R5 | `PractitionerRole.manager · InternalReference` | N | No management binding. Affiliation does not imply management. |
| R5 | `PractitionerRole.owner · InternalReference` | A | organization and organizationLink offer evidence subject to ownership verification. |
| R5 | `PractitionerRole.services · List<InternalReference>` | N | No services field in Java despite earlier example. |
| R5 | `PractitionerRole.fulfillerMap · List<Fulfiller>` | X | Single practitioner plus allocations cannot express intrinsic concurrent historical and future fulfilments. |
| R5 | `PractitionerRole.characteristics · ElementDigest` | A | Digest available but role characteristics need separate governed scope. |
| R5 | Provision | I | BusinessRole inherits Element keys and digest even when unfilled. No staffing prerequisite. |
| R5 | Provision | X | Stored active cannot determine effective fulfilment. Any effective entry suffices, none means vacant on complete evidence. |
| R5 | Provision | U | Establishment and retirement separate from information lifecycle and staffing. No rules in current period field, D08. |
| R6 | `Fulfiller` | N | No intrinsic grouped appointment value. Assignment has independent edge semantics. |
| R6 | `Fulfiller.fulfillmentType · Topic` | N | Topic available but no appointment-kind occurrence. |
| R6 | `Fulfiller.fulfillmentPeriod · EffectivePeriod` | A | Period reusable per entry. Single role period cannot qualify concurrent appointments. |
| R6 | `Fulfiller.practitioner · InternalReference` | A | Preserve native practitioner Reference alongside a verified InternalReference per occurrence. |
| R6 | Provision | U | Concurrent fulfilment permitted. Type vocabulary, period boundaries and data completeness open, D04/08. |
| R7 | `PractitionerRoleContext extends Relationship` | A | Relationship extensible. Existing affiliation and location Association need contextual qualification and constraints. |
| R7 | `PractitionerRoleContext.practitionerRole · InternalReference` | R | Inherited final source already holds role endpoint under proposed orientation. |
| R7 | `PractitionerRoleContext.associatedElement · InternalReference` | R | Inherited final target already holds associated endpoint. |
| R7 | `PractitionerRoleContext.contextType · Topic` | U | Topic versus inherited Coding meaning requires lossless governance, D07. |
| R7 | `PractitionerRoleContext.temporalScope · EffectivePeriod` | U | Period effective already exists. Second interval redundant only if EffectivePeriod equivalent. |
| R7 | Provision | I | Relationship supplies both endpoints, roles, meaning and effective interval. Endpoint enforcement missing, D07. |
| R7 | Provision | C | Ordinary unqualified role references possible via InternalReference without new edge. |
| R8 | Provision | C | ElementDigestEntry sequence, qualifier, structure and value support repeated characteristics. |
| R8 | Provision | U | Position requirements, role refinements and practitioner qualifications have no allocation policy. Existing strategy.Capability does not settle this, D08. |
| R9 | Provision | N | Role-specific contact, communication and concrete endpoint bindings absent as a coherent set. contacts alone lacks endpoint identity. |
| R10 | Provision | D | Omilia delivery, Agora collaboration and Themis participation decisions reserved to their owners. |
| R11 | `Roster extends BusinessObject` | D | BusinessObject anchor only. Dedicated survey and design explicitly deferred. |
| R11 | `Roster.owner · InternalReference` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `Roster.manager · InternalReference` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `Roster.temporalScope · EffectivePeriod` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `Roster.entries · List<RosterEntry>` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RosterEntry` | D | Preliminary window only. Outside 3B.1. |
| R11 | `RosterEntry.temporalScope · EffectivePeriod` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RosterEntry.requirements · List<RequiredRosterEntry>` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RosterEntry.availability · List<AvailabilityEntry>` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RosterEntry.allocations · List<AllocatedRosterEntry>` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RequiredRosterEntry` | D | Preliminary demand only. Outside 3B.1. |
| R11 | `RequiredRosterEntry.practitionerPosition · InternalReference` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RequiredRosterEntry.capabilities · List<CodeableConcept>` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RequiredRosterEntry.specialties · List<CodeableConcept>` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RequiredRosterEntry.characteristics · List<CodeableConcept>` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RequiredRosterEntry.context · InternalReference` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RequiredRosterEntry.requiredPeriod · EffectivePeriod` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | `RequiredRosterEntry.requiredQuantity · int` | D | Preliminary only under R11.6. No detailed Roster assessment. |
| R11 | Provision | X | Intrinsic PractitionerRole.availability conflicts with Roster ownership. Preserve source Availability. |
| R11 | Provision | D | AvailabilityEntry and AllocatedRosterEntry distinct, survey and detail deferred. No availability by inference. |
| R12 | `R5 identifier` | A | Repeating Identifier needs manifestation allocation. |
| R12 | `R5 active` | A | Preserve active independently of effective appointments. |
| R12 | `R5 period` | U | Existing period cannot select establishment, context or fulfilment by itself. |
| R12 | `R5 practitioner` | A | practitioner designation singular. Multiple fulfilments need projection identity. |
| R12 | `R5 organization` | A | organization alone cannot prove ownership. |
| R12 | `R5 code` | A | Repeating codes exceed single title. |
| R12 | `R5 specialty` | A | specialties lack position versus role allocation. |
| R12 | `R5 location` | A | locations and locationLinks lack scoped role context proof. |
| R12 | `R5 healthcareService` | N | No service list in Java role. |
| R12 | `R5 contact` | A | contacts grouping reusable with ownership review. |
| R12 | `R5 characteristic` | A | Digest needs reversible CodeableConcept encoding. |
| R12 | `R5 communication` | N | No role language collection. |
| R12 | `R5 availability` | X | Current availability is on role. Roster detail deferred. |
| R12 | `R5 endpoint` | N | No concrete Endpoint designation list. |
| R13 | Provision | U | HealthcareService, CareTeam, Organisation, Location and security target profiles lack verified bindings, D07/08. |

## Encounter

| Note | Class, field or scope | Code | Implementation evidence and reason |
|---|---|---|---|
| E3 | Provision | C | HealthcareContext classification shares P5 BusinessCollaboration. One contract across both notes. |
| E4 | `Encounter extends CompositeBusinessElement` | A | Keep independent keyed composite. Replace event-centred containment with constituent links. |
| E4 | `Encounter.patient · InternalReference` | A | Native subject and subjectLink are evidence. Patient binding and Group handling remain open. |
| E4 | `Encounter.status · EncounterStatus` | A | Coding status slot exists without governed EncounterStatus or mandatory lifecycle checks. |
| E4 | `Encounter.encounterManager · InternalReference` | N | No overall coordinator. Service provider alone is insufficient. |
| E4 | `Encounter.encounterContact · ExtendedContactDetail` | N | No independent contact slot. ExtendedContactDetail is reusable. |
| E4 | `Encounter.encounterPlan · InternalReference` | N | No link to encounter-level intent. See L11 and D13. |
| E4 | `Encounter.healthcareInteractions · List<InternalReference>` | N | BusinessEvent list lacks continuous interactions and context. |
| E4 | `Encounter.encounters · List<InternalReference>` | N | No recursive constituent reference list or cycle check. |
| E4 | `Encounter.episodes · List<InternalReference>` | N | No independent episode links. |
| E4 | `Encounter.currentDisposition · EncounterDisposition` | N | No assessed current aggregate. |
| E4 | `Encounter.intendedDisposition · EncounterDisposition` | N | No aggregate of intended circumstances. |
| E4 | Provision | I | CompositeBusinessElement supplies root inspection, local keys and intrinsic digest. |
| E4 | Provision | N | Acyclic recursive reference validation missing. Containment checks cannot inspect referenced Encounters. |
| E5 | Provision | U | Manager kinds, persistent endpoint and permissible Plan classifications remain open, D06/09/13. |
| E6 | Provision | U | EncounterStatus and HealthcareInteractionStatus vocabularies absent. Completed children do not close parent, D09. |
| E7 | `HealthcareInteraction extends BusinessInteraction` | N | Open BusinessInteraction fits continuous occurrence. BusinessEvent cannot carry these dimensions. |
| E7 | `HealthcareInteraction.healthcareContext · InternalReference` | N | No collaboration binding per occurrence. |
| E7 | `HealthcareInteraction.interactionType · Topic` | N | No governed Topic for what occurs. Encounter classes are broader. |
| E7 | `HealthcareInteraction.priority · Topic` | N | No urgency Topic or scope rule. |
| E7 | `HealthcareInteraction.status · HealthcareInteractionStatus` | N | No lifecycle independent of Encounter status. |
| E7 | `HealthcareInteraction.intendedPeriod · EffectivePeriod` | A | Reuse planned bounds with Period and revision evidence per interaction. |
| E7 | `HealthcareInteraction.actualPeriod · EffectivePeriod` | A | Reuse actualPeriod per occurrence without assuming composite equivalence. |
| E7 | `HealthcareInteraction.sessionDetail · ElementDigest` | N | No dedicated digest for type-specific details. Reuse I3 values. |
| E7 | `HealthcareInteraction.subjectDisposition · ElementDigest` | N | No distinct subject summary. Lifecycle code cannot supply it. |
| E7 | `HealthcareInteraction.interactionRequirements · ElementDigest` | N | No local requirements digest. Patient preferences have wider scope. |
| E7 | `HealthcareInteraction.locations · List<InternalReference>` | A | Stay preserves useful qualifications. Add interaction-level delivery target without implying allocation. |
| E7 | `HealthcareInteraction.deliveryMode · CodeableConcept` | N | No coded channel separate from type. |
| E7 | `HealthcareInteraction.participants · List<InternalReference>` | A | Participation preserves actor group. Add verified interaction targets without pooling all actors. |
| E7 | `HealthcareInteraction.purposes · List<CodeableConcept>` | N | No coded objectives separate from diagnostic evidence. |
| E7 | `HealthcareInteraction.responsibilities · List<InternalReference>` | A | Existing participantAssignments can support separately evidenced duties after scope checks. |
| E7 | `HealthcareInteraction.fundingParties · List<InternalReference>` | N | No payer links. Participation implies no liability. |
| E7 | `HealthcareInteraction.accounts · List<InternalReference>` | N | No account links. Funding identity cannot substitute. |
| E7 | `HealthcareInteraction.appointments · List<InternalReference>` | N | No independently planned appointment links. |
| E7 | `HealthcareInteraction.resources · List<InternalReference>` | N | No resource links independent of reservations or use. |
| E7 | `HealthcareInteraction.basedOn · List<InternalReference>` | N | No initiating references. Existing events are occurrences. |
| E7 | `HealthcareInteraction.clinicalInformation · List<ClinicalInformationReference>` | N | No grouped clinical associations. |
| E8 | Provision | C | Separate Period values permit overlap, coincidence and gaps between interactions. No execution ordering. |
| E8 | Provision | U | Single continuous scope, revised intentions, duration measures and supplied length require explicit rules, D04/09. |
| E9 | Provision | U | Interaction type, delivery mode and priority vocabulary and scope need Calliope definitions, D09. |
| E9 | Provision | C | Existing digest supports virtual, admission and discharge details as values without subclasses. Content governance D14. |
| E10 | Provision | C | Separate Participation, Stay and Assignment evidence permits participation without responsibility. No extra participation edge mandated. |
| E10 | Provision | U | Assignment duties, scoped locations and resource allocation require confirmed pairings and times, D03/10. |
| E11 | Provision | U | Appointment, resource and initiating reference targets absent or unconstrained, D10/13. |
| E12 | Provision | C | Three independent digests can reuse I3 sequence, qualifier, structure and value without automatic aggregation. |
| E13 | `ClinicalInformationReference` | N | No value grouping governed reason or diagnosis kind with an information target. |
| E13 | `ClinicalInformationReference.associationType · Topic` | N | No Topic role per clinical association. |
| E13 | `ClinicalInformationReference.information · InternalReference` | N | InternalReference usable for known targets only. Coded-only evidence needs D11. |
| E13 | Provision | D | Clinical targets, intended and actual outcome detail reserved to clinical and Plan/Task analysis. |
| E14 | Provision | D | Account model deferred to financial domain. No processing follows. |
| E15 | Provision | A | BusinessEvent may evidence admission or discharge. Full interactions needed and stay-wide data must survive separately. |
| E16 | Provision | D | Episode required independently of Encounter hierarchy. Definition deferred. |
| E17 | `EncounterDisposition extends ElementDigest` | X | ElementDigest cannot be subclassed. Distinct scope from P11. |
| E17 | `EncounterDisposition.assessedAt · Instant` | N | No aggregate assessment instant on digest. |
| E17 | Provision | U | Current and intended derivation, refresh and evidence time share P11 concerns, D01. |
| E19 | Provision | U | EncounterHistory association distinct from record revision. No historical resource contract, D09/15. |
| E19 | `R5 identifier` | X | Element has local keys only. Keep Encounter.identifiers evidence. |
| E19 | `R5 status` | A | Coding status optional in Java. Required at R5 scope. |
| E19 | `R5 class` | A | classes repeat. Single interaction Topic insufficient. |
| E19 | `R5 priority` | U | No composite urgency slot. Interaction priority may differ. |
| E19 | `R5 type` | N | No repeated distinct type concepts. |
| E19 | `R5 serviceType` | N | No grouped concept/reference service representation. |
| E19 | `R5 subject` | U | subject supports designation. Patient-only link misses optional Group. |
| E19 | `R5 subjectStatus` | N | No distinct asserted subject state. |
| E19 | `R5 episodeOfCare` | D | Episode target deferred. Preserve external designation. |
| E19 | `R5 basedOn` | N | No initiating designations on Encounter. |
| E19 | `R5 careTeam` | N | No distinct team association. |
| E19 | `R5 partOf` | A | Invert parent reference carefully. No recursive checks. |
| E19 | `R5 serviceProvider` | A | Retain serviceProvider independently of collaboration or duties. |
| E19 | `R5 participant` | A | Preserve Participation type and period groups beyond reference list. |
| E19 | `R5 appointment` | N | No planned appointment designations. |
| E19 | `R5 virtualService` | N | No repeated virtual service detail groups. |
| E19 | `R5 actualPeriod` | A | Preserve source actualPeriod even across gaps. |
| E19 | `R5 plannedStartDate` | A | Preserve optional plannedStartDate independently of revision. |
| E19 | `R5 plannedEndDate` | A | Preserve optional plannedEndDate independently of revision. |
| E19 | `R5 length` | N | No supplied Duration slot. Derived elapsed time insufficient. |
| E19 | `R5 reason` | N | No grouped uses and coded or referenced values. |
| E19 | `R5 diagnosis` | N | No grouped conditions and uses. |
| E19 | `R5 account` | N | No Account designations. |
| E19 | `R5 dietPreference` | N | No diet occurrences with authoritative scope. |
| E19 | `R5 specialArrangement` | N | No scoped arrangement occurrences. |
| E19 | `R5 specialCourtesy` | N | No courtesy occurrences. |
| E19 | `R5 admission` | N | No admission group spanning multiple interactions. |
| E19 | `R5 location` | A | Stay retains status and period but lacks form. |

## Plan

| Note | Class, field or scope | Code | Implementation evidence and reason |
|---|---|---|---|
| L4 | Provision | C | Influence, Realization and Association exist. Semantic illustrations do not authorise endpoint pairs. |
| L4 | `Stakeholder` | C | Identifies parties having interests or concerns associated with the Plan. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `Driver` | C | Identifies circumstances motivating the Plan. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `Assessment` | C | Represents conclusions concerning relevant circumstances. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `Goal` | C | Identifies an intended achievement. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `Outcome` | C | Represents an intended result. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `Principle` | C | Represents governing principles applicable to the Plan. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `Requirement` | C | Represents conditions or needs that must be satisfied. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `Constraint` | C | Represents limitations applicable to realisation. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `Meaning` | C | Represents the interpretation or significance of relevant information. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `Value` | C | Represents the relative worth or benefit associated with intended outcomes. Existing field-free MotivationElement subtype supports this classification. |
| L4 | `WorkPackage` | C | Represents work intended to achieve specified objectives. Existing field-free ImplementationElement subtype supports this classification. |
| L4 | `Deliverable` | C | Represents a defined result expected from work. Existing field-free ImplementationElement subtype supports this classification. |
| L4 | `ImplementationEvent` | C | Represents a significant occurrence associated with implementation. Existing field-free ImplementationElement subtype supports this classification. |
| L4 | `Plateau` | C | Represents a relatively stable intended or existing state. Existing field-free ImplementationElement subtype supports this classification. |
| L4 | `Gap` | C | Represents a difference between relevant states. Existing field-free ImplementationElement subtype supports this classification. |
| L5 | `Plan extends CompositeBusinessElement` | N | CompositeBusinessElement open. Existing CarePlan lacks generic bounded model. |
| L5 | `Plan.planType · Topic` | N | No primary governed Topic. Repeating categories have different semantics. |
| L5 | `Plan.intent · Topic` | A | Coding intent needs governed Topic correspondence retaining source. |
| L5 | `Plan.status · PlanStatus` | A | Coding status needs independent PlanStatus vocabulary. |
| L5 | `Plan.subject · InternalReference` | A | subject and subjectLink need domain-neutral internal binding. |
| L5 | `Plan.custodian · InternalReference` | A | custodian and custodianLink need verified party and role. |
| L5 | `Plan.temporalScope · EffectivePeriod` | A | Period reusable subject to D04. Creation is separate. |
| L5 | `Plan.motivationElements · List<InternalReference>` | A | Goal designations are partial. Need typed Motivation membership. |
| L5 | `Plan.implementationElements · List<InternalReference>` | X | Required activity BusinessProcess is outside ImplementationElement hierarchy. |
| L5 | `Plan.relationships · List<InternalReference>` | X | Final relationships() inspects direct children. Referenced edges require distinct access and closure. |
| L5 | Provision | I | Element provides local identity, aspects, references and digest through CompositeBusinessElement. |
| L5 | Provision | X | Expected inherited name, description, business identifiers, annotations and creation metadata absent. CarePlan supplies only some directly. |
| L6 | Provision | X | Separate CarePlan.java conflicts with governed Plan classification. |
| L6 | Provision | U | Calliope classification rules, membership closure, targets and validation not supplied, D12. |
| L8 | Provision | C | Generic Assessment, Constraint, Requirement, Goal and WorkPackage usable without clinical subclasses. Evidence links need D11. |
| L9 | Provision | A | Whole-to-part Composition exists. Exclusive parent and referenced cycle checks missing. |
| L9 | Provision | R | Duplicate childPlans storage unnecessary where authoritative Composition edges exist. |
| L10 | Provision | U | ActionableTask and FulfillmentTask are documented Topics only here. WorkPackage cannot substitute for either, D13. |
| L11 | Provision | U | encounterPlan and interaction basedOn have plausible Plan targets. Classifications and initiation semantics open, D13. |
| L11 | Provision | C | Goal, Outcome and Plateau can supply intended evidence independently of current assessments. No derivation implied. |
| L12 | Provision | U | PlanStatus, intent, revision and temporal policy absent. No completion inference from Task state, D12/14. |
| L13 | Provision | A | Assignment and Association reusable with role qualification for contributors, CareTeam and duties. Custody grants no rights. |
| L14 | Provision | N | Activity grouping lacks performed concepts and progress despite Activity.work and planned reference. |
| L14 | `R5 identifier` | X | Element lacks external identifiers. CarePlan provides its own. |
| L14 | `R5 instantiatesCanonical` | A | Canonical exists without definition slot. |
| L14 | `R5 instantiatesUri` | A | URI primitive exists without definition slot. |
| L14 | `R5 basedOn` | N | No qualified initiation link. |
| L14 | `R5 replaces` | N | No replacement semantics on goal or activity links. |
| L14 | `R5 partOf` | U | Multiple parent claims may violate exclusive Composition. |
| L14 | `R5 status` | A | Existing status lacks required governed binding. |
| L14 | `R5 intent` | A | Coding needs reversible Topic bridge. |
| L14 | `R5 category` | A | Preserve repeated categories beyond primary planType. |
| L14 | `R5 title` | X | title direct on CarePlan. No inherited name. |
| L14 | `R5 description` | X | No inherited description or existing field. |
| L14 | `R5 subject` | A | subject needs required validated target. |
| L14 | `R5 encounter` | N | No distinct encounter association. |
| L14 | `R5 period` | A | Retain Period as source with effective semantics checked. |
| L14 | `R5 created` | A | created direct FhirDateTime. No inherited metadata. |
| L14 | `R5 custodian` | A | Preserve designation and qualify custody. |
| L14 | `R5 contributor` | N | No contributor group distinct from stakeholder. |
| L14 | `R5 careTeam` | N | No team links distinct from custody. |
| L14 | `R5 addresses` | N | No CodeableReference evidence groups. |
| L14 | `R5 supportingInfo` | N | No distinct supporting information references. |
| L14 | `R5 goal` | A | goals and goalLinks need actual Goal membership evidence. |
| L14 | `R5 activity` | A | Activity lacks progress and performed groups and forces work. |
| L14 | `R5 note` | N | No Annotation group. |
| L18 | Provision | U | Four bidirectional specifications, representation boundary, validation and both round trips outstanding, D15–17. RAW alone insufficient. |
