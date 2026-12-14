# HCIM Increment 2 — Acceptance and closure

**Closed · ACCEPT WITH QUALIFICATION · Solution Architect · 14 December 2026**

## Formal Solution Architect decision

> The Solution Architect accepts HCIM Increment 2 following the second independent corrective review. All seven original findings, I2-01 through I2-07, are technically resolved and closed. No acceptance blockers remain.

The [original findings](04-findings.md) and all seventeen review records retain their historical outcomes.

| Review | Disposition at that review |
|---|---|
| [Original review](01-review-report.md) · records 01–05 | [REJECT](05-acceptance-recommendation.md) |
| [First corrective review](06-corrective-review-report.md) · records 06–11 | [REJECT](11-corrective-recommendation.md) with [I2-05 and I2-06 open](07-findings-closure.md) |
| [Second corrective review](12-second-corrective-review-report.md) · records 12–17 | [ACCEPT WITH QUALIFICATION recommended](17-second-corrective-recommendation.md) |

The Architect adopts the [second corrective findings disposition](13-second-corrective-findings.md). Closure covers I2-01 partial Coding, I2-02 contact names, I2-03 contained designations, I2-04 primitive occurrences and extensions, I2-05 quantities and Range precision, I2-06 temporal fidelity and I2-07 primitive lexical fidelity.

## Accepted implementation baseline

The accepted implementation is the reviewed working-tree snapshot of `harmonia-canonical-model` on `feature/hcim-candidate-model`, including untracked implementation and test files. HEAD `4b69ecd8d3a7db0de6fa20c7a52918c139d10b9f` identifies the underlying commit only. Increment 2 was uncommitted at closure.

| Input | SHA-256 verified at closure |
|---|---|
| Complete `src/` tree using the [record 09 digest procedure](09-corrective-test-assessment.md#reproduction), matching [record 15](15-second-corrective-tests.md) | `353d15b7dcb3053e3f4368faf2f47d308c965e7fa17e77178d4a6dd541773be8` |
| `pom.xml`, unchanged from the [accepted Increment 1 baseline](../hcim-increment-1/06-acceptance-closure.md) | `23b9188a66d6b753229f06e9286b000a3f7bf84c6742667d0b579e86e66dd488` |

Subsequent working-tree changes fall outside this acceptance.

## Accepted independent evidence

* [Java 21 Maven verification](15-second-corrective-tests.md) passed 500 tests with zero failures, errors or skips. All 454/454 baseline test identities were retained and 135/135 compiled `model.core` classes were byte-identical.
* All 781,456 independent Range cases matched the expected outcomes for the tested signed decimal grid and scales 0–3. The [leap-second probes](13-second-corrective-findings.md) retained the 2016-12-31 UTC overlap from `23:59:60.550Z` through `23:59:60.5Z`, rejected the same start through `23:59:59.999999999Z` and preserved ordering through midnight.
* [Published FHIR R5 5.0.0 comparison](14-second-corrective-standards.md) matched 81/81 selected snapshot extract rows against the pinned HL7 definitions.

This evidence covers the reviewed Java representation, selected constraints and tested compatibility boundaries. It establishes neither complete FHIR conformance nor clinical suitability.

## Accepted qualifications and continuing obligations

| Qualification | Disposition and owner |
|---|---|
| Partial `per-1` | The Architect accepts the date-only calendar reversal policy and mixed-bound interpretation (+14:00 lower, −12:00 upper). Intake and profile validators must apply contextual temporal rules using source timezone information where available. |
| Leap-second calendar validity | Deferred to the temporal validation owner, who must check actual UTC leap events before relying on civil-time validity or elapsed time. |
| `ref-1` membership | Deferred to the enclosing-resource validator, which must verify named contained targets against the root and permit bare `#` only from a contained resource. |
| Experimental CIM API migration | Accepted. Affected consumers must migrate the changed `Period` accessors and account for the extended `Coding` record before their next accepted integration baseline. No compatibility wrappers are required solely to preserve the experimental API. |

Preserve the accepted `FhirDateTime` representation of `Period` bounds, including partial precision, fractional digits, leap seconds and supplied offset spelling. The [qualification assessment](16-second-corrective-qualifications.md) records the supporting rationale and downstream context.

## Increment 3 readiness

**Formal Increment 2 acceptance satisfies the architectural prerequisite for Increment 3.** Under the [accepted decisions DR-1 through DR-5](../../candidate-composite-revision/08-decisions.md#elementdigest-architectural-acceptance) and [increment sequence](../../candidate-composite-revision/09-readiness.md), the first foundation activity is `ElementDigest`, `ElementDigestEntry` and immutable `Element.digest` ownership.

Each Element owns a non-null immutable digest from construction, empty by default. Changes require a successor Element. Unique explicit sequence numbers determine semantic order independently of collection or serialisation order. Gaps and repeated content at distinct sequence numbers are permitted. Preserve exact Topic versions and use governed Calliope canonical identifiers and version conventions for qualification and structure. Structure identifies the FHIR datatype, HCIM datatype or JSON representation independently of Java class names.

**HCIM Increment 2 is complete and accepted with qualification.** Increment 3 implementation requires separate authorisation. This closure authorises no Git release operations.
