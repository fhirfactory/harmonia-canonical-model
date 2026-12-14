# ElementDigest architectural decision record

**ACCEPTED · Solution Architect · 13 December 2026 · Closed.** The [formal acceptance](../../candidate-composite-revision/08-decisions.md#elementdigest-architectural-acceptance) covers the [amendment](02-proposed-amendment.md), all five decisions and the additional sequence constraint. The historical filename is retained for link continuity. No implementation is authorised here.

## Accepted dispositions

| Decision | Disposition | Rationale |
|---|---|---|
| DR-1 · Ordering, duplicates and equality | **Accepted.** Explicit int sequence orders occurrences within one Digest. Preserve repeated content. Compare sequence, qualifier, structure and exact String value. Use existing Topic equality and compare the complete ordered Digest. | Explicit numbers survive changes in storage and transport order. Ordinary Topic path equality remains stable. Exact release checks remain separate. |
| DR-2 · Construction, immutability and versioning | **Accepted.** Every Element owns a non-null immutable Digest from construction, empty by default. Changes require a successor Element. Composites do not aggregate child Digests automatically. Qualified entries may express Element version information. | Stable ownership keeps Element identity, identifiers and versions distinct. IU lifecycle remains independent. |
| DR-3 · Payload | **Accepted with revised type.** Use String for serialised FHIR or HCIM values and JSON for other structured information. Preserve Topic for qualifier and structure. Apply TopicMask only to those identifiers. | The [investigation](01-architecture-investigation.md) demonstrated that the former payload Topic rejected valid JSON spellings and values over 256 code points per segment. String removes that Naming constraint without changing Calliope. |
| DR-4 · Vocabulary governance | **Accepted.** Use governed canonical identifiers from existing Calliope terminology infrastructure, including Topic conventions for versioned definitions. | Interpretation can survive Java class renames and release changes without a new registry. |
| DR-5 · Increment placement | **Accepted.** ElementDigest and ElementDigestEntry together form the first foundation activity in HCIM Increment 3, after Increment 2 corrective implementation, independent review and formal acceptance. | [Separating the increments](03-increment-impact.md) preserves the existing corrective scope and establishes the construction contract before further composite work. |

## DR-1 · Accepted sequence and interchange constraints

The Solution Architect accepted the uniqueness recommendation. Each sequence number occurs at most once per Digest. Gaps are permitted. Preserve duplicate content under distinct sequence numbers. Only sequence determines semantic order, independently of collection position, JSON property order or XML element position. Reject ties because they leave the relative order undefined.

Preserve exact versions on both Topics during interchange, including the distinction between a supplied version and an absent one. Verify versioned fields directly because Topic equality alone cannot detect version loss.

## Increment 3 planning and later interchange

All architectural decisions are closed. Increment 3 planning covers constructor compatibility, validation diagnostics and the first governed bindings. Portable exchange details carry forward to Increment 4.

* **Construction.** Which constructor overloads preserve all existing descriptors and what validation error reports a conflicting sequence? Keep the existing endpoint and directed Association signatures.
* **Interchange.** Which concrete governed Topic paths, versions and serialisation rules apply to the first supported values? How will a reader distinguish a pre-Digest representation from a malformed entry missing sequence? The explicit sequence rule precludes deriving a missing number from position.

## Historical evidence · superseded proposal

The original entry signature was `ElementDigestEntry(Topic qualifier, Topic structure, Topic value)`. It relied on list order, compared all versioned Topic entries and applied three masks on one occurrence. The one-segment payload proposal would have declined values outside Naming limits. DR-1 and DR-3 supersede those details. The following table preserves the earlier recommendations for traceability only. Its requests for decisions are historical.

| Decision | Recommended disposition | Reason and timing |
|---|---|---|
| D1 · Occurrences and equality | Approve an empty default and ordered immutable list with duplicates. Compare all three Topics including every entry version and include occurrence order in Digest equality. | Repeated qualifications and release differences would disappear under IU map semantics or default Topic equality. Decide before the Java API. |
| D2 · Construction and change | Approve construction-time binding to a final Element field. Retain original constructor forms and add forwarding paths for supplied Digests. Require replacement of an Element for changed qualifications. | An immutable value alone would still permit reassignment on today's mutable Elements. This choice affects every construction path and how derived entries stay consistent. Decide with D1. |
| D3 · Value encoding boundary | Approve one complete payload segment for the first binding, subject to existing Naming limits. Confirm whether any mandatory use case requires larger or otherwise inadmissible serialised values. | A 257-code-point object fails. If such carriage is mandatory, resolve that concrete requirement before promising support. Otherwise preserve source separately and decline unsupported projections as described in the [amendment](02-proposed-amendment.md). No Naming change is proposed. |
| D4 · Interpretation authority | Approve versioned mapping definitions specifying qualifier meaning, recognised structure Topics, serialisation, authoritative field or Aspect and permitted projections. Identify the governing vocabulary release for the first exchanged entries. | Three Topics supply no intrinsic decoding convention. Set the rule before semantic use and pin actual bindings before portable exchange. |
| D5 · Placement | Reserve a separately authorised foundation step at the start of Increment 3 after Increment 2 acceptance. | The [impact assessment](03-increment-impact.md) separates constructor work from outstanding datatype corrections. This proposal grants no implementation authority. |

No IU promotion mapping is proposed. Any future promotion needs an explicit decision for that use case. No shared Digest superclass, new selector type or general JSON transport is required for the bounded proposal.
