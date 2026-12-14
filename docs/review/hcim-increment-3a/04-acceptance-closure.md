# HCIM Increment 3A — ElementDigest Foundation · Acceptance and closure

**Closed · ACCEPT WITH QUALIFICATION · Solution Architect · 14 December 2026**

## Formal Solution Architect decision

The Solution Architect accepts HCIM Increment 3A with qualification. No acceptance blockers remain. Q1 is resolved. Q2 and the mandatory downstream gates below remain binding.

The [accepted architectural decisions](../../candidate-composite-revision/08-decisions.md#elementdigest-architectural-acceptance), [ElementDigest amendment](../../proposals/hcim-element-digest/02-proposed-amendment.md) and [DR-1 through DR-5](../../proposals/hcim-element-digest/04-open-decisions.md) retain their historical standing. The [Increment 1](../hcim-increment-1/06-acceptance-closure.md) and [Increment 2](../hcim-increment-2/18-acceptance-closure.md) closures and continuing obligations remain unchanged.

## Accepted implementation baseline

The accepted baseline is the reviewed working-tree snapshot of `harmonia-canonical-model` on `feature/hcim-candidate-model`, including untracked implementation and test files. HEAD `7a12016a1295c9e9d23d6137a4ec44e0c560d9c8` identifies the underlying commit only. Increment 3A was uncommitted at closure.

| Input | SHA-256 verified at closure |
|---|---|
| Complete `src/` tree using the [record 02 procedure](02-test-assessment.md#reproduction-from-the-reviewed-working-tree) | `b9b6d0dc48f8948072fde349b7c2ec4925102ab731f4db20c8ab5abf4391e73d` |
| `pom.xml` | `23b9188a66d6b753229f06e9286b000a3f7bf84c6742667d0b579e86e66dd488` |

Both hashes match the independent review. Subsequent implementation changes fall outside this acceptance.

## Accepted independent evidence

The [implementation report](../../hcim-increment-3a-implementation.md), [independent review](01-review-report.md), [test assessment](02-test-assessment.md) and [recommendation](03-acceptance-recommendation.md) retain their original findings and status at the time of writing.

* OpenJDK 21.0.13.1 and Maven 3.9.12 verification passed 518 tests with zero failures, errors or skips. All 500 accepted baseline test identities were retained and the 18 new tests also passed independently.
* The [independent probes](Review.java) verified all 120 sequencing permutations, repeated content, exact Topic versions and same-occurrence matching. This demonstrates Java reconstruction. JSON and XML round trips remain unverified.
* All 81 hierarchy types, 80 inheritance relationships and 82 existing constructor signatures were preserved. All 71 concrete Element types were verified with both default and supplied Digests.
* The [baseline comparison](compare.py) confirmed 135/135 compiled `model.core` classes were byte-identical. No dependencies changed.

## Qualification dispositions

### Q1 · Sequence domain — Accepted and closed

Sequence numbers must be non-negative integers (`sequence >= 0`) and unique within each ElementDigest. Gaps are permitted. Duplicate content is permitted at distinct sequence numbers. Sequence alone determines semantic order, independently of collection or transport order. Reconstruction and interchange must preserve each explicit number. No implementation correction is required.

### Q2 · Diagnostic disclosure — Accepted with qualification

String payloads must remain redacted. Canonical Topic identifiers and payload lengths may still disclose information. ElementDigest diagnostic output must comply with Harmonia's governed logging and information-disclosure requirements. Downstream logging owners must enforce the accepted zero-PHI requirements before admitting diagnostic output to logs. This obligation uses existing Harmonia controls and introduces no HCIM diagnostic framework.

## Mandatory downstream gates

All four gates remain open. Each owner must demonstrate compliance by the stated point. Increment 3A closure discharges none of these obligations.

| Gate | Owner | Required by |
|---|---|---|
| O1 · Governed FHIR, HCIM and JSON vocabulary bindings for qualification, structure, version and encoding | Calliope terminology steward / HCIM mapping owner | Before semantic use |
| O2 · Executable JSON and XML round-trip verification preserving explicit sequences, repeated content, both Topic identities and exact versions including absence, and exact String payloads under reordered input | Increment 4 representation owner | Increment 4 acceptance |
| O3 · Governed projection, disclosure and provenance rules, including explicit authority for IU Digest promotion | Increment 5 mapping owner | Increment 5 acceptance |
| O4 · External subclass compatibility, including conflicts with the final `digest()` accessor | Integrating consumer owners | Relevant integration acceptance |

## Increment 3B readiness

**HCIM Increment 3A is complete and accepted with qualification.** Formal acceptance satisfies the prerequisite for Increment 3B — Composite Healthcare Elements. Implementation requires separate Solution Architect authorisation. This closure authorises no implementation or Git release operations.
