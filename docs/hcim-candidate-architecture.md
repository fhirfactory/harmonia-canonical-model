# HCIM candidate architecture

**For Solution Architect review · 13 December 2026 · No approval or implementation implied**

Adopt a small vocabulary of domain entities, attributable assertions and relationships alongside the existing Calliope foundations in the standalone Java 21 Maven JAR. Keep native records available in their own semantics. A hospital can accept a clinic's observation without adopting the clinic's patient index, operational model or authority over hospital decisions.

## Review map

| Question | Evidence and proposal |
|---|---|
| What has identity and what is asserted? | [Class model and prototype comparison](hcim-class-model.md) |
| What can the architecture vocabulary express? | [ArchiMate 3.2 coverage](hcim-archimate.md) |
| Who is responsible at a particular time? | [Relationships and validation](hcim-relationships.md) |
| How do names, codes and references travel? | [Datatypes and terminology](hcim-datatypes.md) |
| Which external types correspond? | [FHIR R5 matrix](hcim-fhir-r5.md) |
| What is managed independently? | [IU boundary](hcim-iu-boundary.md) |
| What would users see and what remains uncertain? | [Three worked scenarios](hcim-scenarios.md) |
| What could break? | [Compatibility and migration](hcim-compatibility.md) |
| What needs authority? | [Decision register](hcim-decisions.md) |

## Standing and evidence

Throughout these documents, unqualified design choices, cardinalities and examples are **candidate**. The assignment fixes the JAR, preservation of Calliope and separation of responsibilities for this investigation. Only the Harmonia Architecture Continuum and applicable completed dispositions confer architectural standing. The [source register](continuum-sources.md) gives exact paths and qualifications at Harmonia a8a4436, RAD 1.1.42. Citations A, I, P, N, G, S, T and R1–R11 resolve through [initial analysis §§2,5](hcim-initial-analysis.md). Use the accepted contributions within their scope, including software review limits. Historical INT-004, the reclassified R5 principle, superseded Relationship Validity Tracking and Twin drafts supply no mandate.

Implementation observations refer to [99 declarations](calliope-inventory.md) and [consumer files](harmonia-consumers.md) at extraction analysis baseline 7fb8b94. The recorded 433 tests are baseline evidence only. Historical evidence below extends the earlier search using additional paths. External specifications govern applicable exchanges. Matrix coverage counts names and decisions, without certifying conformance.

## Architecture in use

```mermaid
flowchart LR
  E[External authority] -->|native contract| B[Pylai boundary]
  B --> N[Native information]
  N -->|consumer applies released mapping| H[HCIM assertions]
  H -->|authorised selection| V[Contextual view]
  H -->|outbound mapping and validation| B
  N -. when managed .-> I[Source IU]
  H -. governed transformation .-> J[Result IU]
  J -->|managed provenance| I
  X[Independent directory or Twin] -->|qualified references| H
```

* **Exchange** (AX-01–04, CST-EXT-003, R1, R11). Identify contract, release, profile, interaction and source envelope before interpretation. Preserve native models where practicable, including native HAPI where applicable under AX-03. Mapping belongs to governed consumers. Keep HL7 v2, DICOM, local device events and documents native where appropriate. A boundary validates payload, transport context, supported operations, search and errors. HCIM supplies no EMR, message transport or universal intermediate wire format.
* **Meaning** (AX-06/14/18, R2, R4–8). A versioned semantic definition specifies required properties, identifier scopes, allowed endpoint pairs, time conventions, terminology releases, mappings and incompatible changes. Local specialisations cite their definition and base, retain unknown content with its source and block interpretation where an unknown qualification could change meaning. No free-form property overrides. Conflicting authorities coexist. A view states whose interpretation was used and why.
* **Governance** (AX-05/07–13/15–16, I, P, T). Authorise each retrieval, transformation and disclosure including relationship existence. Preserve unknowns across outages. Managed source and governed derivative have separate custody and traceable evidence. Externally held information may stay external under NFR-154. A transient display does not automatically create managed information. Hosts enforce policy and coordinate work.

## Incremental adoption test

A clinic can exchange native content and use issuer-scoped references alone. A rural hospital can add a local asset register and duty assertions even when the remote directory is intermittently unavailable. Display the last evidenced duty with its time and uncertainty where permitted, defer actions requiring current verification. A network can publish compatible semantic releases and independently assert cross-directory matches without centralising identifiers or custody. Shared interpretations require an agreed mapping, authority, time basis and disclosure scope at each boundary. Unsupported inputs remain native or receive an explicit incompatibility outcome. No organisation has to instantiate the whole architecture catalogue or convert its history to participate.
