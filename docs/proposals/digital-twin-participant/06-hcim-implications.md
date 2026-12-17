# F · Preliminary implications for HCIM

[Review guide](README.md) · [Decisions](05-decisions.md) · [Original investigation](../hcim-participant/01-participant-concept-assessment.md)

**Keep HCIM independently useful when no Twin exists or runs.** A source can describe a patient, an allocation, a care plan, a vacated bed or an earlier undertaking. The representation can be complex and can concern activity. Its existence entails no responsibility for making that activity happen.

## What the correction changes

| Keep in canonical information where evidenced | Leave with the operational model and existing capabilities |
| --- | --- |
| Subject, record and assertion identities, native designations, qualified relationships and independently justified contextual identities | Selecting the Twin and its remit, activation, availability to process, suspension, recovery and retirement |
| A BusinessActor or BusinessRole representation, a real Assignment occurrence, membership terms, an entitlement statement and the authority that issued it | Choosing an eligible actor now, checking effective privileges, allocating responsibility, accepting an undertaking and managing substitution |
| Service offers and provisions, supported characteristics, stated intentions, plan activities and expectations | Offering an executable route, advertising Actions, applying exclusions, checking predecessors and evaluating a particular proposal |
| Conditions, observations, relationships to other resources, forecasts, assessed state, attributed status and reported results | Combining live operational views, acquiring contested capacity, coordinating work, deadlines, retries, escalation, exceptional disposition and release |
| An authorised record of an occurrence, its claimed participants, outputs and qualifications, with exact evidence where needed | Running Behaviour, keeping pending work recoverable, resolving Tasks, selecting contributing undertakings, interpreting Praxis and managing Journey |
| Information about authority, verification, independent findings, authorship, chronology, custody and provenance | Themis decisions and provider enforcement, independent evaluation through Dokimasia, provenance management, authoritative audit, persistence and distribution |

These are boundaries of responsibility. A recorded mandate can be a proper HCIM fact even if it constrains an Action. An HCIM information consumer can read “occupied” or “completed” without being able to reserve the place or resolve the Task. No HCIM type needs a Participant property, Digital Twin subtype, action methods, live work collection, management flag or runtime callback.

## Simple and Composite Elements

Retain both. Use the simplest Element that expresses the claim. A [CompositeBusinessElement][jcomp] can preserve a meaningful whole, typed constituents, their own relationships and the groups to which they belong. No uniform clock or common business lifetime follows. An Encounter's planned interval, actual interval, a particular participation and a location stay may all differ. A later correction to a stay need not alter the Encounter's identity. Validate the domain relationship and expose a discrepancy when material.

For example, a Condition concerning a Person may begin before the first patient registration, be asserted under that registration, corrected after transfer and remain relevant during a second registration. Retain the condition's subject, onset, source, correction and evidence of availability. Closing the first registration, relinquishing a professional role or ending a Twin remit supplies no evidence of abatement. A historical question about what was known at transfer still needs the original evidence and current authority to read it.

Keep ordinary typed fields for the claims they can express. Use [qualified relationships][relationships] where the link matters and [aspects][jaspect] for appropriate coded assertions. Preserve independently governed roots, native References and RAW content where applicable. Containment, IU management and business composition have different criteria. Do not introduce a Junction, automatic cross-root navigation, a universal state field or a version clock on every Element. Apply the [reference rules](02-participant-model.md#reference-and-release-rules) to any downstream use.

## What survives from the previous investigation

| Historical evidence | Treatment under the corrected brief |
| --- | --- |
| [01 · Participant concept](../hcim-participant/01-participant-concept-assessment.md), [04 · Amendment](../hcim-participant/04-proposed-architectural-amendment.md) and [05 · Decisions](../hcim-participant/05-open-decisions.md) | Preserve the analysis of Person, Role, assignment occurrence, context, authority and exact historical targets. The earlier proposal required an HCIM composite with one defining Assignment and a participation identity. This design places the operational actor outside HCIM and uses the logical Twin identity. |
| [02 · Composite reassessment](../hcim-participant/02-increment-3b-composite-reassessment.md) and [03 · Field matrix](../hcim-participant/03-attribute-disposition-matrix.md) | Preserve the field inventory, fixture limitations, source correspondence, repeated groups, temporal scope and questions about which fact a link identifies. Re-evaluate placement separately after the Architect's decision. |
| [06 · Independent challenge](../hcim-participant/06-independent-architectural-challenge.md) | Retain its tests for identity before allocation, multiple capacities, mistaken association, delegation, replacement and historical attribution. A bare allocation cannot supply a continuing Twin binding. |
| [07 · Taxonomy reassessment](../hcim-participant/07-participant-taxonomy-reassessment.md) | This supplement withdrew the objection to a universal Twin foundation under the then clarified premise. It still proposed an HCIM abstraction for active parties. Its team test survives. The new brief makes the **operational** Participant common to Twins, including a Bed with a passive referent. Neither earlier paper is amended. |

## Questions to preserve for later composite review

The [3B examples][i3b] remain implementation candidates. These are scope markers for later review, with no proposed field changes.

| Candidate | Information question that remains | Operational inference to avoid |
| --- | --- | --- |
| [Patient][jpatient] | Which person, contextual identity, registration, administrative record and time does each designation concern? | An active record or registration cannot establish active Twin management, consent or current clinical participation. |
| [PractitionerRole][jpr] | Does the source describe an arrangement, an unfilled capacity or a particular incumbent with qualified terms? | A directory entry cannot establish current availability, privilege, authority, acceptance or the performer of a particular act. |
| [Encounter][jenc] | Which subject, participant occurrence, actor, capacity, stay and interval are actually attested? | A role code or reference to an arrangement cannot identify the performer without the relevant occurrence evidence. |
| [CarePlan][jplan] | What is intended, who maintains the record, which objectives and contributions are evidenced, and which external requests are referenced? | A planned activity cannot dispatch work. Custody of the plan does not make the custodian accountable for every contribution or prove an outcome. |

[Increment 1][i1] semantic and historical checks, [Increment 2][i2] temporal, datatype and contained-reference qualifications, and [3A][i3] Digest and disclosure obligations remain in force. [D06][directions] leaves a canonical Responsibility DataObject at proposal standing. The operational duty reading in B settles no such static design. No acceptance, closure, HCIM reassessment, schema, test, migration or implementation change follows from this package.

[jcomp]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/CompositeBusinessElement.java
[relationships]: ../../candidate-composite-revision/06-relationships.md
[jaspect]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/DataConceptAspect.java
[i3b]: ../../hcim-increment-3b-implementation.md
[jpatient]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/Patient.java
[jpr]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/PractitionerRole.java
[jenc]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/Encounter.java
[jplan]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/CarePlan.java
[i1]: ../../review/hcim-increment-1/06-acceptance-closure.md
[i2]: ../../review/hcim-increment-2/18-acceptance-closure.md
[i3]: ../../review/hcim-increment-3a/04-acceptance-closure.md
[directions]: ../../candidate-composite-revision/08-decisions.md
