# HCIM Increment 3B — Representative Healthcare Composites

**Status: Implementation and verification complete; independent review and Solution Architect acceptance remain outstanding.**

## 1. Implemented composites

Four concrete concepts extend the accepted, field-free `CompositeBusinessElement` foundation in `model.cim`. They use existing `Element` specialisations, relationships, foundational datatypes and `DataConceptAspect`; no FHIR resource class hierarchy or general composition framework was added.

| Composite | Representative contents |
|---|---|
| `Patient` | Typed external identifiers, names, contact points, gender, birth date and addresses; contained person, patient role and demographic-record `BusinessObject`; an `Assignment` for registration; optional managing-organisation designation and `Association`. |
| `PractitionerRole` | External practitioner and organisation designations; contained professional `BusinessRole`; practitioner-to-role `Assignment`; practitioner-to-organisation affiliation; local role-to-organisation and role-to-location associations; codes, specialties, locations, availability and contact details. An unfilled role remains valid. |
| `Encounter` | Encounter identifiers, status, classes, subject and service-provider designations; planned start/end and actual `Period`; contained local participant roles, participant assignments and business events; `Participation` and `Stay` records preserve the external actor/location designations and internal bindings. |
| `CarePlan` | Identifiers, status, intent, categories, title, period, creation time, subject and custodian designations; independent goal references; keyed contained planned `BusinessProcess` activities; explicit plan-to-activity `Composition` and activity-to-goal support `Association` relationships. It represents intended care, not executable workflow. |

Each constructor requires the composite's own `LocalIdentifier`. The default constructor overload supplies `ElementDigest.empty()`; the digest overload accepts a supplied immutable digest. Collection accessors return immutable snapshots, and list mutators follow the existing Element and relationship style.

## 2. Structural composition and relationship semantics

Containment determines ownership and traversal. Each composite adds only owned `Element` values to its `collectChildren` hook; independently existing entities are not placed in the child tree. Local endpoints resolve within the composite, while independently existing endpoints use `Snapshot` references. FHIR `Reference` values are retained as source designations; where a structural edge is represented, the relationship carries the corresponding HCIM endpoint semantics.

| Composite relationship | Direction and endpoint form |
|---|---|
| Patient registration | `Assignment`: `Local(person)` to `Local(patientRole)` when the person is represented as a contained element. An independent person can instead be the `Snapshot` source; the role remains local. |
| Patient managing organisation | Directed `Association`: `Local(patient)` to `Snapshot(organisation)`. The organisation is not owned by the patient. |
| Practitioner allocation | `Assignment`: `Snapshot(practitioner)` to `Local(professionalRole)`. |
| Practitioner affiliation | Directed `Association`: `Snapshot(practitioner)` to `Snapshot(organisation)`. The separate organisation and location links run from `Local(practitionerRole)` to their respective `Snapshot` targets. |
| Encounter subject and service provider | Directed `Association` from `Local(encounter)` to `Snapshot(patient)` or `Snapshot(organisation)`. |
| Encounter participation | A contained `Assignment` binds `Snapshot(practitionerRole)` to a local encounter participant role. `Participation.actor` preserves the source actor designation; its optional role binding is collected for local resolution. |
| Encounter locations | Each `Stay` preserves a source `Reference` and an `InternalReference` binding, normally `Snapshot(location)`. Locations remain outside the encounter's containment tree. |
| CarePlan subject, custodian and goals | Directed `Association` from `Local(carePlan)` to the corresponding `Snapshot` target. Goals remain independently existing elements. |
| CarePlan activities and goal support | `Composition` from `Local(carePlan)` to `Local(work)`; goal support is a directed `Association` from `Local(work)` to `Snapshot(goal)`. The work element is contained and keyed. |

Relationships retain the accepted direction and qualification API. Root validation covers local identity uniqueness, duplicate containment, and local-reference resolution; it does not assert target kinds, endpoint-role contracts, cardinality, or clinical meaning.

## 3. ElementDigest integration

All four composites inherit their own immutable digest from `Element`. Contained child elements retain their own digests, and independently referenced elements retain their existing digest ownership. No digest is copied, propagated, or automatically aggregated. Sequence numbers remain explicit; gaps and ordering are preserved. Tests use nonconsecutive sequences on outer and constituent digests and verify that adding ordinary data does not alter digest contents.

Identity, FHIR identifiers and version evidence remain distinct: the HCIM `LocalIdentifier` identifies an Element; `Identifier` values represent external-system identifiers; `Snapshot` retains an exact `InformationUnitReference` and managed revision for a pinned target. No new structural version field, Element successor mechanism or `InformationUnitDigest` projection is introduced. Test fixture digest Topics and values are illustrative only; governed production vocabulary bindings have not been established.

## 4. Representative fixtures and tests

`HealthcareCompositeFixtures` constructs a shared patient, practitioner role, practitioner, organisation, two existing ArchiMate locations, a goal, an encounter and a care plan. Composites reuse exact pinned `InformationUnitReference` instances for shared external entities without containing those entities. The examples include:

- Multiple patient identifiers, names and contact points; demographic data and individual element digests.
- A practitioner affiliated with an organisation and allocated to a professional role, two location associations, availability and contact information.
- An encounter with distinct practitioner-role and practitioner participants, temporal context, two independently pinned locations, status and classifications.
- A care plan with an independent goal, two planned activities and responsible-role evidence on each activity.
- Optional/unfilled construction, a patient registration with no contained person, local navigation, duplicate identity failures, repeated-child containment failure, relationship direction and digest independence.

The test-scope R5 correspondence matrix is in `CompositeFhirCorrespondenceTest`; it distinguishes `SUPPORTED`, `QUALIFIED`, `DEFERRED` and `UNSUPPORTED`. Selected clinically meaningful values are asserted at their native HCIM fields. These tests establish representative Java correspondence, not FHIR parsing, transformation or round-trip fidelity.

## 5. FHIR R5 correspondence

| FHIR R5 resource and elements | HCIM representation | Disposition |
|---|---|---|
| `Patient.id` | Composite `LocalIdentifier`; any external FHIR id projection requires an explicit mapping policy. | Qualified |
| `Patient.identifier`, `active`, `name`, `telecom`, `birthDate`, `address` | `Identifier`, Boolean, `HumanName`, `ContactPoint`, `FhirDate` and `Address` occurrences. | Supported representative values |
| `Patient.gender` | `Coding`, with the patient-role assertion available as a `DataConceptAspect`. | Qualified |
| `Patient.generalPractitioner`, `managingOrganization` | Source `Reference` designations; managing organisation additionally has a `Snapshot` association. | Qualified |
| `PractitionerRole.identifier`, `active`, `period`, `code`, `specialty`, `availability`, `contact` | `Identifier`, Boolean, `Period`, `CodeableConcept`, `Availability` and `ExtendedContactDetail`. | Supported representative values |
| `PractitionerRole.practitioner`, `organization`, `location` | Source references plus role allocation, affiliation and directed location/organisation links with local or pinned endpoints. | Qualified |
| `Encounter.identifier`, `status`, `class`, `plannedStartDate`, `plannedEndDate`, `actualPeriod` | `Identifier`, `Coding`, `CodeableConcept`, `FhirDateTime` and `Period`. | Supported representative values |
| `Encounter.subject`, `serviceProvider`, `participant`, `location` | Source references plus directed associations, participant assignments/groups, and location stay bindings. | Qualified |
| `CarePlan.identifier`, `status`, `intent`, `category`, `title`, `period`, `created` | Foundational identifier, coding, concept, period and date-time values. | Supported representative values |
| `CarePlan.subject`, `custodian`, `goal`, `activity` | Source references plus associations, a contained planned `BusinessProcess`, and local composition. | Qualified |

Deferred mappings are explicit: `Patient.contact`, `Patient.link`, `Patient.communication`, and `Patient.meta.versionId`; `Encounter.reason` and `Encounter.diagnosis`; `CarePlan.activity.performedActivity`, `CarePlan.activity.progress`, `CarePlan.careTeam`, and `CarePlan.addresses`. `Patient.multipleBirth[x]` is marked unsupported in this slice. These omissions are not silently inferred from unrelated fields or aspects.

## 6. Known limitations

- The composites are representative slices, not complete FHIR resource models. There is no general FHIR transformer, server behavior, terminology resolution, serialization adapter, or bidirectional fidelity claim.
- `Reference` preserves a designation but does not resolve it. `Snapshot` preserves a pinned IU reference; it does not retrieve the IU or prove that the referenced entity has the expected clinical type.
- Care-plan responsibility is aspect-qualified evidence on planned work; a `careTeam` group is deferred. Activities are intended care only and are not executed or orchestrated.
- The fixture's codes and Digest Topics are not governed production terminology or Calliope canonical bindings. The examples do not assert clinical suitability or complete FHIR conformance.
- Patient contact-person/link/communication structures, encounter reasons/diagnoses, and the listed CarePlan activity progress/performed-activity and addressing structures are not represented.

## 7. Downstream obligations

The following accepted qualifications remain open and are not claimed as resolved by this increment:

- **Relationship semantics (Increment 1 F01):** apply governing endpoint roles, explicit meaning, direction, cardinality, temporal and evidence rules before relying on a relationship semantically. In particular, validate that a location binding targets a location, and that role, patient, organisation and goal links have the expected target kinds.
- **Historical reference binding (Increment 1 F02):** require exact `Snapshot` evidence appropriate to each historical/reproducible claim; do not treat a current-state reference as historical evidence. Runtime authority must establish the pinned IU revision.
- **Vocabulary binding (Increment 3A O1):** assign governed FHIR, HCIM and JSON Topic identifiers/version conventions before semantic use. The fixture's test Topics are illustrative.
- **Representation and projection (Increment 3A O2/O3):** verify JSON/XML round trips for explicit digest sequences, Topic identities and versions and exact values; separately govern disclosure, provenance, projection and any authority to promote Element information into an IU Digest.
- **Subclass compatibility (Increment 3A O4):** assess external subclasses and consumers against the accepted final `digest()` accessor at integration.
- Existing datatype and extension qualification rules remain with their corresponding validators. This implementation adds no generic relationship validator or clinical terminology owner.

## 8. Verification evidence

- Environment: OpenJDK `21.0.13.1`, Apache Maven `3.9.12`; no dependency or `pom.xml` changes.
- `mvn -o -Dtest='*Composite*Test' test`: 19 tests, 0 failures, 0 errors, 0 skipped.
- `mvn -o test`: 537 tests, 0 failures, 0 errors, 0 skipped. The prior 518-test suite and all 19 new composite tests pass.
- The 135 compiled `model.core` class files had aggregate SHA-256 `3a182575369d2e7c2503d4de3e7f5ef66cdaf3a9da391c28b94a0115e787183e` both immediately before and after the full-suite run. No `model.core` source was changed.
- No accepted historical review or closure record was modified. No commit, push, merge or tag was performed.

## 9. Review disposition

This document records Increment 3B implementation and verification evidence only. Increment 3B is **not declared accepted**. Independent Codex review and Solution Architect acceptance are required before any later increment.