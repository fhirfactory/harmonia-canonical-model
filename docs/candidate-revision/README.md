# HCIM revised candidate architecture

**For Solution Architect review · 13 December 2026 · Design only**

A transform author should be able to say exactly what survived a mapping. An Ergon should be able to read a measurement without knowing the sending application. A developer, clinician or AI agent should be able to find its meaning, constraints and limits using familiar FHIR and ArchiMate names. These are the three tests for including anything in HCIM.

For example, an Observation of **below 5 mg/L** must expose the comparator, number and unit together. An independent laboratory report may include that result as a snapshot. Its reader can tell which result was reported even after a correction. Whether the result justifies treatment is a separate, purpose-specific decision.

## Reading guide

| Design question | Proposal |
|---|---|
| Where does an object belong? | [1 · EIS hierarchy and every R5 resource](01-hierarchy.md) |
| How can I find its parts? | [2 · Element and reference contracts](02-element.md) |
| Which values survive? | [3 · Datatypes and terminology](03-datatypes.md) |
| Who owes work on pump 71? | [4 · Relationships and responsibility](04-relationships.md) |
| What is managed and published? | [5 · IU and transformation boundary](05-boundary.md) |
| What would prove fidelity? | [6 · Transformation assurance](06-assurance.md) |
| Which decisions changed? | [7 · D01–D12](07-decisions.md) |
| What must keep working? | [8 · Compatibility](08-compatibility.md) |
| What can be authorised next? | [9 · Readiness and acceptance](09-readiness.md) |

## Scope and authority

* **Accepted within scope.** Harmonia a8a4436a, RAD 1.1.42. Use the [Continuum paths and standing](../continuum-sources.md) with [investigation §§2,5](../hcim-initial-analysis.md) for completed dispositions. AX-02/03 and CST-EXT-003 govern the native boundary, including native HAPI models where applicable. AX-06/14/15 preserve authority, distinctions and uncertainty. I (HCRL 1.1.22 and 1.1.25) governs singular representation, P (1.1.23–24) persistence, N (1.1.28) Naming and T (1.1.29) scoped security. Use RelationshipEndpointsVerified, RelationshipChangeGoverned, HistoricalAssociationInterpretability and TransformationProvenanceLinked for required outcomes. Capability acceptance establishes no runtime verification. Historical INT-004 and the reclassified R5 principle supply no mandate.
* **Solution Architect direction for this revision.** Keep the standalone Java 21 Maven JAR. Preserve net.fhirfactory.harmonia.model.core for Calliope foundations. Add semantics under net.fhirfactory.harmonia.model.cim. Use EIS inheritance, one IU per returned root and the processing responsibilities in [5](05-boundary.md). This direction does not amend the Continuum.
* **Observed implementation.** At 7fb8b94 see [Calliope declarations](../calliope-inventory.md) and [consumer evidence](../harmonia-consumers.md). Software reviews S010–014 have bounded standing. Existing types constrain integration. They do not define every canonical concept.
* **Proposal.** All new class names, fields, examples, assurance gates and mappings here are candidates. They revise the [original](../hcim-candidate-architecture.md) in light of [F1–F9](../review/hcim-direction-critical-review/README.md). Illustrations omit constructors and validation. Nothing here approves source changes, formal ArchiMate exchange, a FHIR implementation guide or production support.

## Allocation

HCIM represents information. A versioned Transform-Model interprets the source under a declared contract. IU management preserves context and custody. Themis controls access. Processes, functions and Ergons assess applicability and act. A technician's report may be sufficient to request inspection and insufficient to certify safety. Preserve both its contents and its qualifications. HCIM supplies no truth ranking, workflow engine, persistence service or alternative wire standard.

Publish each supported mapping with its source definition and release, intended question, cardinalities, example, counterexample and executable acceptance criteria. Keep native input intact. Introduce a specialisation only where it changes what a consumer can safely express or check.
