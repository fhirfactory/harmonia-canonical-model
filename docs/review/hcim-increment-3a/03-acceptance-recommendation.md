# HCIM Increment 3A · Acceptance recommendation

**ACCEPT WITH QUALIFICATION · Codex · 14 December 2026 · For Solution Architect disposition**

No acceptance blocker was demonstrated for the standalone ElementDigest foundation. The [architecture review](01-review-report.md) and [independent verification](02-test-assessment.md) support immutable ownership, explicit ordering, exact in-memory preservation and same-occurrence selection. The recommendation applies only to the identified source snapshot.

## Acceptable qualifications

**Q1 · Sequence domain.** [ElementDigestEntry lines 13–16](../../../src/main/java/net/fhirfactory/harmonia/model/cim/ElementDigestEntry.java#L13-L16) reject negative numbers. The review probe observed `IllegalArgumentException` for −1 and −2147483648. The regression suite also expects −1 to fail. DR-1 specifies an explicit int, uniqueness, gaps and no fixed starting number. It gives no explicit lower bound or required negative example. The implementation permits arbitrary non-negative starts and refuses unsupported inputs before publication. It neither renumbers nor loses an admitted occurrence. I therefore treat the narrower domain as an implementation choice requiring confirmation. **Solution Architect** to confirm this range at disposition. If full signed int support is intended, return the guard and regression expectation to the implementation owner for correction and retest minimum, −1, zero and maximum together, including negative ties.

**Q2 · Diagnostic exposure.** Entry and Digest default rendering exclude the String payload. They expose sequence, both versioned canonical Topics and UTF-16 payload length. Calliope explicitly warns that Topic rendering can contain sensitive text. The amendment prohibits incidental payload disclosure and proposes redacted diagnostics. No payload leak or automatic logging path was found. **Consumer and logging owners** should keep these renderings out of unrestricted logs and use approved summaries where metadata is sensitive.

## Downstream obligations and proposed owners

| ID | Owner and timing | Required evidence |
|---|---|---|
| O1 · Governed bindings | Calliope terminology steward and HCIM mapping owner during Increment 3 planning, before the first dependent semantic use | Approve canonical qualification and allowed structure paths, versions, definition releases, encodings, interpretation context and conformance checks for supported FHIR, HCIM and JSON values. Keep datatype identity independent of Java names and distinct from JSON encoding. Withhold unknown interpretations. |
| O2 · Portable exchange | Increment 4 representation owner before interchange acceptance | Define the governed representation and distinguish legacy content from a missing sequence. Refuse missing or duplicate numbers. Demonstrate empty and repeated entries, gaps, exact versions including absence on both Topics, exact text and deterministic reconstruction under reordered JSON properties and XML entries for supported formats. Compare versioned fields directly. |
| O3 · Transformation | Increment 5 mapping owner before projection or publication | Preserve native extension grouping, modifiers and source evidence. Recheck derived claims against authoritative data. Require explicit IU promotion rules for disclosure, collisions and provenance. Apply successor IU rules when changing published representation. |
| O4 · Adoption | Integrating consumer owners before use | Check external subclasses for conflicts with final `digest()` and retain the Increment 1 and 2 closure obligations. Runtime adoption remains separately governed. |

DR-4 governs actual meanings. The foundation supplies the two Calliope slots and asserts no production meaning. The [decision record](../../proposals/hcim-element-digest/04-open-decisions.md) places initial bindings in Increment 3 planning. O1 can remain open for 3A only while semantic use is withheld. No canonical identifiers have been assigned in this review.

The [impact assessment](../../proposals/hcim-element-digest/03-increment-impact.md) assigns portable evidence to Increment 4. The current API exposes every required field and requires an explicit int. A decoder must detect omission before a primitive default can turn it into zero. No applicable ElementDigest codec or concrete wire schema was found. Existing Naming codecs and IU contracts cover different values. Java-to-JSON-to-Java and XML fidelity remain unverified.

## Requested disposition

Confirm Q1, acknowledge Q2 and assign the downstream owners and gates above. Formal acceptance remains with the Solution Architect. This review stops pending that decision and grants no Increment 3B or release authority.
