# 1 · HCIM composite candidate architecture

**For Solution Architect review · 13 December 2026 · Documentation only**

A ward address describes a place. A cost centre can identify the team funded to operate there. A clinic can offer a service there and elsewhere. One FHIR Location may convey evidence for any combination. HCIM should let a reader ask who operates, what is offered and where, without confusing the identity of any two answers.

The [previous candidate](../candidate-revision/README.md), [independent review](../review/hcim-direction-critical-review/README.md) and [authority and source dispositions](../continuum-sources.md) remain evidence. The Solution Architect accepted the hierarchy, composition strategy, correspondence approach and aspect semantics in principle. This refinement simplifies their Java representation. The [register](08-decisions.md) separates architect directions from design proposals. No implementation or integration approval follows.

## From contract to canonical meaning

1. Pin the source release, profile, operation and preservation obligations. Interpret the actual evidence, including negation, missing data, temporal scope and who asserted what. Preserve the external record's distinctions even where there is insufficient basis for a business assertion.
2. Choose [inheritance](02-hierarchy.md) for what the object **is**. Prefer a classified existing element for one meaning. Use a named composite when several distinct semantics form a useful healthcare concept. Nested values alone do not require a composite. The [158 dispositions](05-correspondence.md) are design hypotheses, independent of output counts.
3. Expose recognisable typed fields and grouped occurrences, as in the [five examples](03-examples.md). Let a caller read an Encounter participant with its period directly. Use [aspects](04-aspects.md) to qualify claims and [relationships](06-relationships.md) to state which parties or things are connected and how. Use ordinary Java fields. Derive navigation from those fields and keep one copy of each relationship.
4. Choose custody separately. A composite may contain local parts, independent references or both. A directly mapped object may also be managed. Keep one IU per top-level result under the [ingress contract](07-transformations.md). Retain RAW under the applicable custody agreement.

## Responsibility boundary

| Owner | Responsibility |
|---|---|
| model.core | Existing Naming and Topic, IU identity and revisions, InformationRepresentation, information quality, managed relationships, provenance and lifecycle facilities. Preserve existing APIs. |
| model.cim | EIS-derived semantic elements, domain datatypes, classifications, qualified assertions, containment, references and pure inspection. No persistence, security decisions, native parsing, network resolution or dispatch. |
| Pylai and governed Transform-Models | Ingress validation and RAW capture, subscribed mappings and separately qualified outbound construction. Keep native representations, including HAPI where applicable, at the external boundary. |
| Mneme / Mnemosyne and Petasos | Durable custody under applicable policy, and subscription delivery, retry and replay respectively. |
| Themis | Authorise access, derivation, disclosure and action for the relevant context. Protect even inferred membership and counts. |
| Ponos, Praxis and Ergons | Operational execution in their existing roles. Ergons interpret evidence for purpose, adjudicate disagreements and apply business rules. Identity reconciliation stays with authorised business/application processes. |

Use the [existing datatype decisions](../candidate-revision/03-datatypes.md) and [assurance contract](../candidate-revision/06-assurance.md) subject to this revision. Preserve repeated codings, original text, system and version even when a Topic is available. Keep native identifiers, versions and Reference choices independent of local navigation and IU revisions. Validate modifiers before affected use. Reject unsupported downgrade, such as silently reducing two R5 Encounter classes to one. A governed external mapping can preserve additional context through an exact retained source binding only where its contract allows this dependency.

The [readiness sequence](09-readiness.md) separates standalone model acceptance from future runtime work.
