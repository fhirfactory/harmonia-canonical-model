# 6 · Information-preservation contract

[Boundary](05-boundary.md) · [Critical review F1–F2 and fixture catalogue](../review/hcim-direction-critical-review/03-transformation-and-fidelity.md)

A Transform-Model must be lossless for its declared contract. Evaluate the **whole result set with its relationships**. Each required distinction must have a named location and a deterministic test. Exact replay from RAW cannot satisfy a requirement for independent canonical interpretation.

## What a release must declare

| Section | Required evidence |
|---|---|
| Identity and purpose | Owner, source and target standard, exact releases, profile versions, operation, direction, intended recipient and supported questions. Include transform, HCIM, terminology, validator, policy/test context and configuration versions. |
| Preservation | For each path and occurrence record source meaning, conditions, required distinctions, output paths and links, grouping, permitted normalization, inverse if promised, comparison rule and negative fixture. Enumerate exclusions and unsupported inputs before testing. |
| Custody | Byte scope including envelopes and detached parts, source version, authorised retrieval, retention window, availability assumptions and failure response. Specify what must work with RAW unavailable. |
| Completion | Expected roots and matching criteria, exact source lineage, required independent snapshots, authorised evidence of complete groups, permitted partial interpretations and refusal outcomes. No silent truncation. |
| Change | Identify editable fields, target authority, exact baseline and correspondence, omission versus clear versus withheld, concurrency preconditions, signature handling and permitted issuance. Reject ambiguous or stale write-back. |

### Independent claims

| Claim | Deterministic oracle |
|---|---|
| Correct interpretation | Ask the agreed questions of the authorised canonical results. Compare against independently reviewed expected facts, qualifications, relationships and prohibited inferences. Vary each material distinction. |
| Original reconstruction | Recover the specified version and covered bytes, compare byte for byte with the fixture, verify signatures under the original rules where required. Record availability separately. A digest alone cannot reconstruct. |
| Semantic equivalence | Reparse reconstructed output under the pinned contract. Compare the defined meaning including order where meaningful, identity scope, precision, choice, modifiers and graph structure. Permit only named equivalences. |
| Valid new issuance | Validate the new profile, terminology, business-required fields, references, interaction, consent, target authority and freshness. Check intended changes and new signature obligations. No claim of original identity or replay. |

State required, excluded or conditional per claim and operation. Require correct interpretation for every asserted meaning. Opaque custody may support replay alone. A failed mandatory property fails that use. Do not lower the contract after observing loss.

## Worked contract and adversarial tests

For a hypothetical R5 5.0.0 laboratory feed, LaboratoryReport and independently returned Observation are the two roots. Require result interpretation without RAW, equivalent reconstruction of the declared result fields and exact authorised replay of the retained message for 30 days. Exclude clinical issuance. These are example limits, not retention policy.

| Fixture or mutation | Assertion |
|---|---|
| Quantity comparator below, decimal 5.00, UCUM mg/L versus exactly 5.00 | Both result and report slot preserve comparator presence, scale, unit and code system. Slot pins the independent revision. Equality must not satisfy the below predicate. Unchanged RAW replay can pass while a dropped comparator fails interpretation. |
| Status final versus amended, value absent with reason versus zero | Preserve status code and reason distinctly. Reject invalid value plus reason. Exercise primitive extension without scalar and aligned arrays. |
| Two identical results with different comments, reordered on edit | Distinguish by source occurrence and recorded correspondence. Refuse ambiguous edit or missing group member. No join on value or fresh array index alone. |
| Clinic 13.20 g/dL and lab 130 g/L, uncertain methods | Preserve both sources, methods, precision and contributions. Never infer agreement or expose L to a C-only user. |
| Same Patient/23 at two bases, conflicting logical key, repeated #p in two containers | Retain each base and containment graph. No inferred alias or fabricated endpoint. |
| Unknown nested modifier, implicit rules or unsupported Basic profile | Block affected interpretation. Preserve permitted original. Do not count opaque replay as semantic success. |
| Transaction Bundle with conditional create and URN links | Preserve request conditions and alias graph. Reconstruct without executing. Reject operation-incompatible Parameters. |
| Signed file or external-only image after access revocation | Verify covered bytes when permitted. Distinguish preserved URL from unavailable original. Fail required replay if inaccessible. |
| Baseline v4, target now v5, conflicting registries | Reject blind write-back. Require authorised target and reconciled baseline. Test explicit clear versus omitted patch. |
| Partial persistence, duplicate delivery or stale snapshot | Verify each declared output once for the completed logical transformation, exact provenance and pinned versions. Withhold completeness until reconciled. |

## Future Pylai test harness

Use controlled synthetic or appropriately authorised fixtures. Freeze fixture bytes and expected results, vocabulary expansions, clocks, seeds, resolver responses and validator dependencies. Run forward assertions and each promised reconstruction or issuance check independently. Include negative controls that deliberately lose meaning. A comparator-removal mutation surviving the tests is a suite defect.

Retain protected input and output digests, retrievable governed fixtures, manifest, mapping and assertion IDs, per-occurrence differences, expected refusals, observed outcomes, replay instructions, reviewer and disposition. Re-run from the same baseline with an independent reviewer. Release requires every mandatory assertion to pass, expected failures to fail for the specified reason, reproducible evidence and accountable approval. Record limitations by operation.

AI may enumerate distinctions, propose adversarial fixtures, inspect permitted outputs for losses and suggest deterministic checks. Record model/version, prompts, inputs, responses and human disposition under applicable controls. Review generated expectations against source definitions and domain expertise. Freeze accepted tests independently of generation. Neither a model score nor agreement between models can approve a mapping. No harness is implemented here.
