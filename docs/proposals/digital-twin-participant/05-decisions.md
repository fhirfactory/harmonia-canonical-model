# E · Decisions for the Solution Architect

[Review guide](README.md) · [Scenario validation](04-scenario-validation.md) · [HCIM implications](06-hcim-implications.md)

I recommend the four-field [Participant](02-participant-model.md) as the candidate common actor description, together with the [ActionDefinition profile and evidence-based views](03-actions-and-state.md). Keep organisational and clinical power with the authorities responsible for it. This is one design for review. Nothing in this paper records acceptance.

## Foundation decisions

Three decisions suffice to settle the foundation. The corrected placement and inheritance in the brief are inputs to these decisions.

| Decision requested | Recommended disposition | Why it matters |
| --- | --- | --- |
| 1 · What does the actor identify? | Use **one logical Twin identity** for its Participant. Require one attested referent in an explicit remit. Permit different governed contexts for the same subject. Treat `BusinessActor` as the operational model parent without a blanket native Actor classification. | Equipment replacement can preserve a Bed service. Roster replacement can preserve a team. Neither operation transfers historical performances. A second independent identity for the Participant adds no supported distinction. |
| 2 · What is the unit of operational knowledge? | Adopt a **released Participant catalogue of profiled work definitions**. Bind typed inputs, local criteria and fulfilment terms to each definition. Use the established ActionableTask, FulfillmentTask and TaskOutcome semantics for actual work. | Designers can request preparation while the Bed determines the necessary contributions. One long obligation can outlive many bounded executions. A new execution family would require reconciliation with existing work and governance at every change. |
| 3 · What may clients infer? | Use **purpose-specific readings** of evidenced role allocations, responsibility, concept state, work and request admissibility. Require fresh verification at effect, explicit accountability and independent assurance where applicable. | An available worker may have accepted nothing. A positive assessment may be stale, and a previously accepted obligation may remain during suspension. Authority and evidence must survive those distinctions. |

The proposed scope of an organisation performing a professional duty needs a separate **type-specific** disposition before that profile can be verified. It need not delay the three foundation decisions.

## Reuse and naming

| Preliminary proposal | Recommended expression | Reason for the change or retention |
| --- | --- | --- |
| `role` and `entity` | `entity` plus `remit` and evidenced `roleAssignments` | A required single Role would invent one for a Bed and lose concurrent capacities. A moving entity reference would erase the basis of a past decision. |
| Five `Assignment` fields | `Responsibility` as a view of a duty, its holder and basis | Use Assignment for genuine allocations. Preserve contracts, independent evaluation, scoped delegation and work acceptance in their own meanings. |
| `ParticipantState` | `ParticipantView` with `ConceptView` values | One state enum cannot express a vacant, clean Bed awaiting inspection. An editable mirror would introduce another disputed source of truth. |
| `DigitalTwinAction extends BusinessFunction` | `ActionDefinition`, a profile of the existing archetype | Reuse Function, Interaction, Service and Praxis for their own purposes. A definition can survive a change in the implementation or division of work. |
| `ActionName` and `ActionCatalogue` | `Topic` and `catalogue` of exact releases | Lookup follows governed naming. One derived index suffices. No second registry or identifier class. |
| `ActionEnvelope` | `ActionAssessment` per concrete proposal | Parameters, purpose and intervals change the answer. A reusable list could imply permission and lose the grounds for refusal. |
| `ActionExclusions` and `ActionDependencies` | `Exclusion` and `Predecessor` | Resolve actual overlapping scope. Require a particular earlier performance only when the process itself matters. |
| `StateCondition` | `Condition` used in `preconditions` and `postconditions` | Use existing concepts and named tests. A general predicate language would duplicate the governed interpretation in Behaviour and Praxis. |
| `ExecutingAction`, `ActionOccurrence` and `activeActions` | `WorkRef` to an existing Task or undertaking, with `openWork` and `activeUndertakings` | A single execution field would obscure outstanding work without a runner and multiple undertakings with different results. No new occurrence identity, status machine or audit store. |

Only the Participant specialises an HCIM class in the common contract. Its profile-specific subclasses may be empty. The remaining shapes are a definition profile, small values and projections. There is no mandate to persist each, to introduce another application component or to allocate a central owner for every domain rule.

## Fit across the intended realisations

These are profile boundaries and candidate uses. They establish neither a compulsory Twin per record nor eleven new concrete classes. Select the one referent and purpose first. Create a separate remit only for independently governed coordination.

| Intended realisation | Identity anchor and example purpose | Boundary to preserve |
| --- | --- | --- |
| Person / Patient | [Person][person] in a [Patient context][patient]. Coordinate communication or a transfer requirement. | A subject can exist without the [active Patient Role][patientrole]. Keep registrations, consent, episodes and professional capacities distinct. |
| Person / Practitioner | [Practitioner][practitioner] as an individual across posts. Coordinate availability or an operational contribution. | Professional identity can predate registration verification. Check qualification, appointment, [privilege][priv] and accepted work independently. |
| PractitionerRole | One [specific professional binding][role]. Coordinate its schedule and substitutions. | A vacant post or unfilled offer lacks an evidenced incumbent. Keep a continuing position distinct from each personal appointment. Changing person cannot silently continue that person's binding. |
| CareTeam | A constituted team with a continuing remit. Preserve milestones and contributions. | Membership changes, temporary vacancy and intake allocations can coexist with older obligations. Dissolution requires disposition. |
| HealthcareFacility / Campus | An identified [site][location] with a mandate for coordinated readiness. | A location, its operator and its services have independent identities and authorities. |
| Ward | A particular ward with a capacity remit. Establish whether it is the [organisational unit][2c884cdd] or the place. | Link the other explicitly. Bed counts alone cannot settle capacity. |
| Room / ConsultationSpace | One space or named provision in a room. Coordinate sessions or preparation. | A room can support several uses. Competing remits still need common resource arbitration. |
| Bed | The specific HealthcareService position in D. Prepare and hold a place. | Preserve the care place, location, installed equipment, occupancy and patient-specific applicability separately. |
| Device | The identified [asset][device]. Coordinate serviceability, movement and maintenance. | Device history follows the asset across installations. Being modelled by a Twin implies no autonomous business participation. |
| Organisation acting as PractitionerRole | Keep the [Organisation][org] as the accountable party under its particular duty, e.g. coverage at a site. Bind the qualified individual separately when required. | The current [Practitioner Role][practitionerrole] and PractitionerRole Topic concern individuals. Recommend an organisation's scoped obligation under an evidenced collective or provider capacity. A literal organisational incumbent in that Topic needs explicit semantic resolution. |
| Organisation acting as HealthcareService | Organisation in a specific [Service Provider][provider] capacity under the relevant [ServiceProvision][provision]. Coordinate service availability. | The offer, providing organisation, provision, [actual delivery][delivery] and Bed-level position can differ. Reuse the same remit where the controlled work really is the same. |

Keep **Group** and **RelatedPerson** as passive information here. An Actor category or a relationship to someone else supplies no independent operating purpose. Keep **ServiceRequest** (including Referral and DiagnosticRequest) and **ServiceResponse** (including Report, DiagnosticReport and Observation) unconfirmed. First establish an independently continuing remit and obligations beyond those of existing Participants. A [request][be3915ed], a [response][6bc0e6df], a resulting report and the originating work can have different owners and lifetimes.

## Later dispositions

| Needed before operational reliance | Deferrable implementation choices |
| --- | --- |
| Designate competent issuers of Twin binding, continuity, duty and definition evidence. Agree type-specific scope, including the organisation case above, and verified succession on replacement. | Package publication, class count, immutable builders, storage layouts, indexes and projection formats. |
| Bind the offer to actual Praxis, Behaviour, parameter and terminology releases. Specify criterion owners, proof, conflicts, expiry, output rules, review and exception authority by domain. | Presentation labels, schema technology, generated developer tooling and discovery API shape. |
| Establish correspondence among actual Task, undertaking, Pragma, Pragmatosis, attempts, Journey and evidence. Resolve the [existing outcome and routing qualifications](01-architectural-assessment.md#conflicts-that-affect-the-design) before depending on a particular mapping. | Adapter layout and implementation of correlation, retry and retrieval. |
| Demonstrate authoritative resource contention handling, durable acceptance, restart and correction, disclosure controls, applicable delegation and independent assurance. Confirm the release boundary before assigning any clinical functions. | Queue technology, concurrency primitives, refresh strategy, performance tuning and packaging. |

The most discriminating review cases are a device swap during a contested hold, replacement of the team's own allocation during an accepted obligation, and a late contradictory report after an apparent success. In each, retain exactly who owed what, what had happened, what could be known then and which conclusion is safe to use now.

[person]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/1163ffac87814f319578ef5cb95dcd4d.md
[patient]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/e92ea15616ea43c9a1d698e34ed1376b.md
[patientrole]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/0d4ad18a7472447ebcd30619b37dce39.md
[practitioner]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/4e8f2bd581a5418889813cf7ee414750.md
[priv]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/75e194f6168945588ed30cc6c78d04cc.md
[role]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/cb7ac98f62aa4599ba57263338cb8b3c.md
[location]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/9ee4df4d76864bb1ac90fe1077c56c6f.md
[2c884cdd]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/2c884cdd6a4b41a184818e3a7e540897.md
[device]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/25c1b751956446cea17065b6254419d5.md
[org]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/dd3ba70128874caeb2d5da419d006c49.md
[practitionerrole]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/0b5544e3d9d741b39607a5e61d79049f.md
[provider]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/7e85b6b2c65a4e038e11711a4c7f7c60.md
[provision]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/8d41e9fb6a164deb93afb5fc4c671e10.md
[delivery]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/4627ee33845744f2ae2e10c84e313755.md
[be3915ed]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-interaction/be3915edc56d4020969b7e1f4837f112.md
[6bc0e6df]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-interaction/6bc0e6df5ba3405a9037e34f9810aefc.md
