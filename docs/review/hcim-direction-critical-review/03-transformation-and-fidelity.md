# Transformation and Fidelity Challenge

[Review report](README.md) · Findings F1 and F2 · [Scenario A](../../hcim-scenarios.md)

## F1 · A successful replay can conceal a wrong interpretation

**Conditional contradiction.** The proposed mapping boundary is sound. The failure arises if an inverse or access to the original is accepted as evidence of forward correctness. A decoder could output the same empty record for every result and replay each original perfectly. More dangerously, dropping the comparator from a [FHIR Quantity](https://hl7.org/fhir/R5/datatypes.html#Quantity) makes “below 5” look like a measured 5. An internal rule asking whether the result establishes a value below 5 changes answer. AX-14 applies before egress. Require a separate forward test for each supported use, including what a consumer must decline to infer.

Use four independent checks. In each case declare the object boundary, applicable release, profile, interaction, purpose and evidence horizon.

- **Forward interpretation** compares expected domain assertions, qualifications and prohibited conclusions against actual meaning available to internal consumers.
- **Original replay** compares bytes at the named boundary, including detached parts if in scope. Preserve original bytes or prove a reversible encoding or authorised immutable retrieval. Replaying a transaction as evidence gives no permission to resubmit it.
- **Equivalent reconstruction** compares the unchanged source and decoded output under explicit, independently defined observations. Include references, precision, order where meaningful, modifier effects and attestation if required. A self-consistent encoder and decoder can share a defect.
- **New issuance** checks target constraints, intended changes, authority, prohibited disclosures and accepted loss. A valid resource may still assert the wrong fact. For a different contract evaluate its own obligations even without edits.

## F2 · Correspondence alone cannot determine an update

**Acceptance risk.** Suppose two reports contribute the same address. Correcting the combined address does not say which register may change. Even a perfect contribution history leaves two possible writes and the possibility of a local override. The smallest correction is to require explicit edit intent, target authority and a checked baseline for write-back. Permit read-only combinations. No universal inverse follows from decomposition.

The following are review counterexamples and expected outcomes, not executed FHIR interactions. “Retain” includes permitted external retrieval of the exact required state. Equivalent means equivalent for the stated purpose only.

| Case and failure | Original replay | Equivalent reconstruction | Valid new issuance or refusal |
|---|---|---|---|
| One panel splits into patient, specimen and repeated results. Two identical results have different comments. | Recover complete envelope and occurrence order. | Preserve multiplicity, specimen links and comment pairing. Value equality cannot locate an occurrence. | Cite selected group and versions. Reject a missing mandatory member or ambiguous edit. Never pull each latest independently. |
| Many to one. C reports 13.20 g/dL, L reports 130 g/L with uncertain method. | Recover C and L independently. | Restore each method qualification and scale. 132.0 g/L compares numerically with C after conversion. It cannot stand for L. | Issue two attributed results if permitted. A summary requires an authorised rule. No implied source correction. |
| Partial update clears a phone while a second number is withheld. | Replay pre-edit state from its baseline. | Omission in a patch, deletion and redaction need distinct interpretations. | Apply only authorised removal to the identified occurrence. Refuse destructive full replacement from an incomplete view. |
| Two registries disagree on birth date. | Each original survives separately. | Preserve dissent and issuer per claim. Latest receipt proves no precedence. | Select under a target-specific authority rule or withhold single-date output. A local adjudication has its own authority. |
| Observation/o8 v4 edited after server advances to v5. | Fetch v4 or fail, even if v5 looks similar. | Keep the v4 context and history references. | Use a supported concurrency precondition such as If-Match on update. On conflict re-evaluate. Never manufacture the server's next version. |
| C and H each expose Patient/23. A logical identifier disagrees with the literal. | Recover original reference and base context. | Preserve target scope, ambiguity and pinned versus floating meaning. A display alone cannot establish a join. | Translate only with validated correspondence. Reject conflict for a required resolved subject. |
| Unknown ordinary extension on a primitive with no primitive value. | Preserve accompanying underscore metadata and array alignment in JSON. | Keep URL, location, nested content and absent value. A narrower use may ignore it under declared rules. | Check applicability after edits. If target forbids it, report permitted loss or refuse. |
| Unsupported modifier on a repeated backbone item or unknown implicit rules. | Opaque retention may permit replay. | No claim of understood affected meaning. Suspend dependent aggregates too. | Block dependent issuance until interpreted. Permit unrelated portions only with demonstrated independence. |
| Two parents each contain #p. | Restore both parent graphs unchanged. | Keep each fragment in its own containing resource scope and preserve back-links. | Rebase all affected references consistently if permitted. A contained resource has no implied independent server identity. |
| Transaction Bundle with urn:uuid links and conditional create. | Recover entries, fullUrls, requests and conditions. | Preserve alias resolution and conditional intent. Matching resource bodies alone misses side effects. | Check target interaction support and conditions afresh. A list of resources cannot recover transaction atomicity. |
| Signed document Bundle or detached signature over a PDF. | Require actual covered material, signature and associated parts. Verify separately under original rules and trust context. | Clinical equivalence can survive formatting changes. Signature validity depends on the specified canonicalisation and signed scope. | Changed covered content needs a new authorised attestation if required. Never transfer the old signature as proof of the edit. |
| Unknown property in a later vendor JSON dialect. | Retain raw input where lawful even if parser rejects it. | No full equivalence claim until semantics known. Distinguish a permitted extension from invalid FHIR. | Validate target independently. No blind reinsertion of an obsolete dose field. |
| External-only image, expiring URL, revoked permission. | Exact version and authorised availability required. Digest can check recovered bytes but cannot recreate them. | A reference-only contract may preserve the locator. Image-content equivalence remains unproved. | Emit an authorised reference if sufficient. Otherwise fail. A guaranteed future byte return is impossible under unrestricted withdrawal. |
| Cross-contract export of two HCIM keys to one FHIR Reference.identifier. | Replay of either source remains a separate question. | Prove one key preserves the required target identity. It cannot preserve both identifier occurrences by itself. | Pick an allowed identifier and compatible literal if available. Refuse if both logical keys are mandatory and no sanctioned alternative exists. |

## Minimum obligations by owner

1. **HCIM** must express every distinction that changes a supported answer, including subject and assertion scope, value choice, comparator, precision, units, effective time, authority, uncertainty and unresolved meaning where relevant. Preserve repeated occurrences and association targets when independently editable. A projection can explicitly exclude a use. A generic consumer must be able to detect that exclusion without parsing the source.
2. **Transform-Model** defines source and target contracts, group membership and completeness, source paths and occurrence correspondence, allowed changes, dependency invalidation, conflict policy and loss thresholds per operation. Stable occurrence identity may come from an immutable group snapshot and scoped selector. Array index alone fails across reordered versions. Keep lexical residues and reassembly instructions outside universal domain types.
3. **Runtime and custody owners** make the exact inputs, selected canonical states, mapping and terminology versions available under authority for the promised period. Verify completeness and target currency at use. Withhold on unavailable mandatory evidence. A durable derivative needs governed custody. A source access requirement cannot override retention restrictions.
4. **Assurance** records which checks passed, failed or remained unassessable. Provenance can identify a parser, version and source hash even if the parser discarded a comparator. Only the forward check detects that defect. A digest match addresses a different question.

### Small reproducible counterexamples

These four Python assertions passed during review. They test mathematical collisions and conversion only. The JSON fragments illustrate encoding and are not complete resources.

```python
from decimal import Decimal
import json
a,b = b'{"value":13.20}',b'{ "value":13.20 }'
assert a!=b and json.loads(a)==json.loads(b)
x,y = ('<',Decimal('5')),('=',Decimal('5'))
assert x[1]==y[1] and (x[0]=='<') != (y[0]=='<')
assert Decimal('13.20')*10==Decimal('132.0')
sources=[(130,132),(129,132)]
assert len({max(s) for s in sources})==1
```

For the last case an inverse given only 132 must choose the same answer for both histories. It will be wrong for at least one. Source retention fixes that replay problem. It still cannot tell which input an edit to 133 should change.

**Standards anchors** · HL7 R5 [JSON primitives](https://hl7.org/fhir/R5/json.html), [references](https://hl7.org/fhir/R5/references.html), [extensions](https://hl7.org/fhir/R5/extensibility.html), [contained resources](https://hl7.org/fhir/R5/domainresource.html#contained), [Bundle resolution](https://hl7.org/fhir/R5/bundle.html), [HTTP interactions](https://hl7.org/fhir/R5/http.html), [documents](https://hl7.org/fhir/R5/documents.html) and [signatures](https://hl7.org/fhir/R5/datatypes.html#Signature). The matrix proposes assurance criteria beyond base FHIR.
