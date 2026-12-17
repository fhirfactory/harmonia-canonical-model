# A · Participant concept assessment

**Architectural investigation · 14 December 2026 · For Solution Architect disposition**

**Yes.** HCIM can represent Patient and Practitioner as specialisations of one reusable Participant composite. The existing Assignment already has the two references needed to identify the participating Actor and Role. Give that particular edge its own addressable identity. Give the composite a separate contextual identity. Share the Person by reference. This requires a domain contract above the accepted foundation and a place for typed Person information.

The most consequential limitation concerns **which instance a link identifies**. A local key can identify an Assignment inside a Patient. A snapshot of that Patient identifies the managed root. It cannot directly address a nested Assignment. Choose the subject of each claim before deciding how to bind it.

| Read next | Purpose |
| --- | --- |
| [B · Increment 3B composite reassessment](02-increment-3b-composite-reassessment.md) | Candidate evidence, counterexamples, JavaDoc findings and R5 limits |
| [C · Attribute disposition matrix](03-attribute-disposition-matrix.md) | Every declared field, grouped component and inherited field |
| [D · Proposed architectural amendment](04-proposed-architectural-amendment.md) | Minimum changes, alternatives and examples for later verification |
| [E · Open decisions](05-open-decisions.md) | Choices, recommendations and consequences awaiting authority |

## Authority and scope

The Solution Architect's direction replaces **Persona** with **Participant**. Patient, Practitioner, User and RelatedPerson each express participation. BusinessActor, BusinessRole and Assignment remain independently identifiable. Assurance, Tasking and Concept belong to the Participant Twin. Active and Passive describe Harmonia's management responsibility. These are premises of the investigation. The placement rules, proposed cardinalities, edge choices and implementation options below await disposition.

This assessment uses the working tree on `feature/hcim-candidate-model` at `aea3517de827462a23f689a0795f071d0b49ac78`. The four candidate classes, their fixtures and tests, and the [3B report](../../hcim-increment-3b-implementation.md) were untracked. HEAD alone cannot reproduce them. Increment 3B remains unaccepted. This investigation neither conducts its acceptance review nor authorises implementation.

The [Increment 1](../../review/hcim-increment-1/06-acceptance-closure.md), [Increment 2](../../review/hcim-increment-2/18-acceptance-closure.md) and [Increment 3A](../../review/hcim-increment-3a/04-acceptance-closure.md) closures govern the foundation. Earlier [composite examples](../../candidate-composite-revision/03-examples.md) and [FHIR dispositions](../../candidate-composite-revision/05-correspondence.md) explain design intent. Where the new direction changes a reading, [D](04-proposed-architectural-amendment.md) records the proposed delta without revising those records.

## Four identities in one context

Consider a person who receives care at two practices and also works as a clinician. Each practice can end its own registration. Neither action should alter the person's date of birth, professional standing or participation at the other practice.

| Question | HCIM representation | What stays distinct |
| --- | --- | --- |
| Who participates? | Person, a human `BusinessActor` | Personal facts and their evidence survive any one participation. An organisation may also be a BusinessActor. A human interpretation requires evidence. |
| In what capacity? | `BusinessRole`, for example the capacity to receive care | Role meaning can be reused. It confers no particular appointment, security role or entitlement. |
| Which assignment? | Identifiable `Assignment` from that Actor to that Role | One occurrence with its own mandate, scope, validity and evidence. Even equal endpoints and overlapping dates can describe distinct assignments. |
| Which contextual identity? | Participant, a `CompositeBusinessElement`, specialised here as Patient or Practitioner | The coherent subject of contextual designations, relationships and a possible Twin binding. The composite contributes no fourth constituent. |

**Proposed completeness rule.** Each established Participant identifies exactly one defining Assignment, with exactly one Actor source and one Role target. Conceptual membership does not require three contained children. Take the endpoints from the Assignment. Any direct Actor or Role access must agree with those endpoints. Additional allocations for a shift, site or visit have their own purposes. They cannot silently become alternative defining edges.

Illustrative labels below denote distinct identities. These are examples of business occurrences, independent of Java object addresses and IU allocation.

| Participant | Defining Assignment | Context |
| --- | --- | --- |
| Patient P1 | X1 from Person A to Role R-care | Clinic North registration |
| Patient P2 | X2 from Person A to Role R-care | Concurrent Clinic South registration |
| Practitioner P3 | X3 from Person A to Role R-professional | Professional participation with evidenced credentials |
| User P4 | X4 from Person A to Role R-user | Use of a particular system under an agreement |
| RelatedPerson P5 | X5 from Person A to Role R-support | Relationship to another Patient, separately qualified for that patient and period |

X1 and X2 demonstrate why the endpoint pair cannot be the key. All five can cite the same Person revision. A credential, user account, kinship or contact entry alone establishes neither a verified assignment nor authority to act for another. Preserve independent evidence for the relative's relationship to the patient. For R5 RelatedPerson the required `patient` Reference identifies the related Patient. It cannot identify the relative's own Person or confer proxy authority. Keep user authentication and authorisation with existing owners.

An unmatched source registration can carry valuable names, codes, identifiers and references. Preserve those statements under their source scope. Leave the Actor binding and defining assignment unasserted until justified. Distinguish incomplete information from an established Passive Participant. Do not merge by name, duplicate a Person per source, fabricate a role occupant or discard the record. [Decision P03](05-open-decisions.md) covers the form of incomplete representations.

## What the accepted structure can express

| Mechanism | Assessment and boundary |
| --- | --- |
| [CompositeBusinessElement](../../../src/main/java/net/fhirfactory/harmonia/model/cim/CompositeBusinessElement.java) and [Element](../../../src/main/java/net/fhirfactory/harmonia/model/cim/Element.java) | The empty business base permits a new domain composite. A single contained occurrence has one parent in the validated root. Asserted relationships can cross ownership boundaries. Inspection follows containment only. Separate roots cannot detect one another's duplicate claims. |
| [BusinessActor](../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/business/BusinessActor.java) and [BusinessRole](../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/business/BusinessRole.java) | Both are concrete Elements. Neither declares typed demographic fields. A focused Person specialisation or an independently identified record about the Actor can provide them. No new generic Actor or Role framework is needed. |
| [Assignment](../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Assignment.java) and [Relationship](../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Relationship.java) | An edge is an Element. Its non-null endpoints are fixed on construction. Endpoint roles, meaning and effective period can be supplied. Require distinct keys for the defining edge and composite. The base supplies no automatic key, issuer-scoped Assignment identifier field or assurance of endpoint kind. |
| [DataConceptAspect](../../../src/main/java/net/fhirfactory/harmonia/model/cim/DataConceptAspect.java) | A coded assertion about its bearer can cite one context, one evidence reference, effective period, assertion time and assessment time. Repeated assertions coexist. Use a cited domain record for richer provenance. A code cannot replace an endpoint, a typed demographic value, a duty or the Twin's Concept. |
| [ElementDigest](../../../src/main/java/net/fhirfactory/harmonia/model/cim/ElementDigest.java) | Every Element, including each edge, retains an immutable, non-null digest, empty by default. Preserve sequence, gaps, repeated content and exact Topics. Changes require a successor Element. No inheritance of entries, inferred identity, automatic IU Digest projection or storage of missing domain fields in a digest. |

### Addressability and custody

* **Inside one root**, give each addressable occurrence a unique `LocalIdentifier(scope, qualifier, value)`. Use `Local` to reach a keyed Actor, Role or Assignment owned once anywhere within the complete root. Validate at that root. A local key carries no global identity or guarantee of continuity across revisions.
* **Across roots**, prefer `Snapshot` for an established independent Actor or Role. It carries an [InformationUnitReference](../../../src/main/java/net/fhirfactory/harmonia/model/core/operations/entity/datatypes/InformationUnitReference.java) with complete Topic, UUID and exact positive Managed Revision. The host establishes authority, identity and compatibility. `Current` requests a separately authorised read and cannot prove history. An unavailable revision leaves the dependent claim unresolved.
* **For a contained X1**, P1 may own X1 and a local R-care, with X1 from `Snapshot(A)` to `Local(R-care)`. An edge in P1 can cite `Local(X1)`. An Encounter elsewhere can cite `Snapshot(P1)` for its patient subject. An authorised reader of that revision can inspect its defining edge. This does not encode an Encounter endpoint at X1.
* **For an independent X1**, if other roots must directly cite X1, consider separately governed custody and `Snapshot(X1)` in P1 and other claimants. X1's endpoints must then be meaningful in its own root, e.g. independent Actor and Role snapshots. A `Local` back into P1 would fail. Avoid circular prerequisites for pins. Separate custody requires its own justification under the [one-root contract](../../candidate-composite-revision/07-transformations.md). No implicit extra IU follows from identity.
* **For external designations**, retain [Identifier](../../../src/main/java/net/fhirfactory/harmonia/model/cim/datatypes/Identifier.java) with issuer, lexical value, use and validity, native resource identity with base, type, id and version, and [Reference](../../../src/main/java/net/fhirfactory/harmonia/model/cim/datatypes/Reference.java) as received. A source reference may remain unresolved. None substitutes for a local key, authoritative identity match or IU pin.

## Which subject should a relationship name?

Ask what would change if P1 ended but A, P2 and the role definition persisted. A statement about A remains on A. A statement about that specific allocation follows X1. A statement about the recipient of care in a particular interaction identifies P1. A statement about the interaction itself follows the Encounter, plan or referral. A change to a role definition must not put every incumbent at the same location.

The following are **candidate readings only**. The Architect's two-way connectivity allows navigation in either direction. It establishes no ownership or required inverse edge. For the human cases, X1 already connects A to R-care within P1. No redundant Person-to-Patient association is necessary solely for navigation.

| Connection via P1 | Candidate direction and existing mechanism | When X1 matters |
| --- | --- | --- |
| HealthcareService | A `BusinessService` may serve P1 via `Serving` if provision of functionality to that consumer and the endpoint pair are supported. Otherwise preserve the specific offer, referral or enrolment claim separately. | X1 → service via qualified `Association` for enrolment restricted to this registration. Neither enrolment nor an offer proves delivery. |
| Location | P1 → independent Location via qualified `Association` for an agreed delivery site. An actual stay belongs to an Encounter with its own period. | X1 → Location when only this allocation is valid at that site. A residential address cannot establish that scope. |
| Episode | Episode → P1 via qualified `Association` for responsibility concerning the patient across a period. | Cite X1 for a specific coverage basis if evidenced. A change of registration need not end the episode. An R5 EpisodeOfCare reading requires support for the `EpisodeOfCare.patient` Reference. |
| Encounter | Encounter → P1 via qualified `Association` for subject. Staff involvement and physical attendance are distinct claims. | Cite X1 only for a visit under a particular registration or mandate. A patient subject alone proves neither that basis nor attendance. |
| Referral | Referral → P1 via qualified `Association` for the intended beneficiary. Identify requester, intended service and recipient independently. | Cite X1 when referral eligibility or routing genuinely depends on that registration. A request does not prove acceptance or performance. Where an R5 ServiceRequest represents the referral, preserve its actual `subject` and requested service. |

An Assignment can be a local target because Relationship extends Element. An [Association](../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Association.java) is undirected by default. Explicitly indicate direction for asymmetric claims. Where the additional information merely qualifies an allocation, an aspect on X1 with relevant context may suffice. Where the claim has its own endpoints, validity or accountability, prefer a distinct qualified relationship. Avoid inventing a link when only a designation is known.

**Worked example.** Suppose X1 covers a year but permits service at site L for June only. Within P1 a keyed, directed Association can run from `Local(X1)` to `Snapshot(L)`. Give it the endpoint roles of scoped registration and authorised site, a meaning expressing site applicability, and its own June effective period. An aspect on that edge can cite the exact terms as evidence. These descriptions are illustrative, pending vocabulary approval. Keeping June on the edge avoids shortening the registration or restricting every patient who shares R-care. This fact supplies no evidence of an actual visit in June.

This example establishes HCIM structural feasibility. The [relationship contract](../../candidate-composite-revision/06-relationships.md) requires semantic support, including endpoint roles, meaning, permitted kinds, cardinality, time and evidence. Formal ArchiMate exchange needs separate permitted-pair verification, particularly for relationships involving other relationships or HCIM composites. Reserve Composition for evidenced integral parts. No new edge class, Junction or automatic edge per FHIR Reference is justified.

## Condition across two registrations

| Time | Independent fact | Consequence |
| --- | --- | --- |
| 2022 | Condition C begins for Person A. | C carries the supported onset. A later diagnosis or registration cannot supply this date by default. |
| 2024 | X1 begins. During Encounter E about P1 a clinician records C. | Keep C → A as the evidenced affected-person relationship. Separately retain E → P1 and, if supported, E → C for diagnosis or reason. Record assertion time, evidence and clinical context separately. |
| 2025 | X1 ends while C persists. | End the applicable allocation and affected scope only. No deletion, abatement, transfer or change to A follows. |
| 2026 | P2 receives care relating to C. | Cite C from the new care context if authorised and reconciled. Preserve the original statement, its patient designation and revision. A later abatement requires clinical evidence of its own. |

An independently identifiable clinical assertion can use the existing BusinessObject approach. Use qualified Associations for distinct subject and care-context claims where supported. An Observation has its own subject, effective time and evidence. Neither the condition nor observation becomes a Patient child by virtue of use in care. Keep occurrence, recording, effective relationship, assessment and IU revision times separate. No blanket temporal overlap rule fits all predicates.

FHIR R5 [Condition.subject](https://hl7.org/fhir/R5/condition-definitions.html#Condition.subject) requires one Patient or Group. Retain the reported subject even when Person resolution fails. Preserve `onset[x]` and `abatement[x]` with their original choices and precision. `recordedDate` concerns record creation. `Condition.encounter` concerns the record's creation context and may differ from the visit that first identified the problem. A Person-only clinical history cannot supply a Patient target without an evidenced correspondence. Withhold the unsupported projection. Never manufacture a registration at onset or substitute a newer registration to reconstruct history.

## Management and Twin context

| Category supplied by the Architect | Operational reading | Information consequence |
| --- | --- | --- |
| Active Participant | Harmonia manages this participation context. | A governed Twin binding can support lifecycle, Behaviour, Assurance and Tasking for this context. Management alone grants no permission or proof of performance. |
| Passive Participant | Harmonia represents the participation and has no management responsibility for it. | An external specialist can actively deliver care and be cited by a local plan. Infer no Harmonia-managed Behaviour, local task acceptance or managed Twin from representation. |

Propose a time-qualified management assertion on the Participant under a named managing authority, potentially a governed `DataConceptAspect` with context and fixed evidence. Keep the authoritative decision with the existing management owner. If that owner alone holds the classification, cite its decision without maintaining a second mutable flag. Resolve at the relevant time and scope. Missing or conflicting evidence leaves management undetermined and supplies no basis for managed action. No third operational category follows from uncertainty. Preserve prior decisions through a change of responsibility. No Active/Passive subclasses, Person-wide flags or interpretation of FHIR `active` are needed.

**Assurance, Tasking and Concept belong to the Participant Twin.** A Twin has its own identity and governed referent binding. Carry the particular Participant context, relevant assignment scope, intent and evidence across clinical processing, Behaviour and Omilia collaboration. Reference related plans, tasks and conversations under their own custody. Avoid copying them into the composite or promoting them to attributes of its constituents.

For example, a clinician who is also a patient may discuss someone else's plan in a professional Omilia context. A response after a roster change must remain attributable to the original professional context and evidence. A person match or room membership cannot redirect it to that clinician's Patient Twin, disclose their patient record or delegate work. Existing Behaviour and Praxis owners coordinate execution, Tasking retains work semantics, Themis decides authority and disclosure, and Omilia retains collaboration responsibilities. HCIM records context and evidence without performing those functions. This preserves the [referent and collaboration distinctions](../../hcim-initial-analysis.md) while leaving binding multiplicity and management transitions for [disposition](05-open-decisions.md).
