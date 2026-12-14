# HCIM Increment 3A · Independent acceptance review

**Codex · 14 December 2026 · ACCEPT WITH QUALIFICATION recommended**

Reviewed Junie's working tree on `feature/hcim-candidate-model` in `harmonia-canonical-model`. The [verification record](02-test-assessment.md) identifies the exact source snapshot. The [recommendation](03-acceptance-recommendation.md) reserves disposition to the Solution Architect.

## Authority and scope

Applied the [decision register](../../candidate-composite-revision/08-decisions.md), [readiness sequence](../../candidate-composite-revision/09-readiness.md), [investigation](../../proposals/hcim-element-digest/01-architecture-investigation.md), [accepted amendment](../../proposals/hcim-element-digest/02-proposed-amendment.md), [impact assessment](../../proposals/hcim-element-digest/03-increment-impact.md) and [closed decisions](../../proposals/hcim-element-digest/04-open-decisions.md). The accepted two Topics and String supersede historical three-Topic and version-sensitive equality proposals. Checked the [implementation report](../../hcim-increment-3a-implementation.md) against source and independent execution.

DR-5 is satisfied for sequencing. [Increment 2 closure](../hcim-increment-2/18-acceptance-closure.md) records corrective work, independent review and formal acceptance. Its source and POM hashes match the pre-change baseline. ElementDigest is the first Increment 3 activity in this delta. [Increment 1 qualifications](../hcim-increment-1/06-acceptance-closure.md) F01–F05 and Increment 2 temporal, contained-reference and migration obligations carry forward unchanged.

## Value contracts

* **DR-1** · [ElementDigest](../../../src/main/java/net/fhirfactory/harmonia/model/cim/ElementDigest.java) copies the input, sorts solely by numeric sequence, rejects adjacent ties with `DUPLICATE_DIGEST_SEQUENCE` and freezes the result with `List.copyOf`. No position-derived number, secondary key, compaction or content deduplication occurs. Lookup uses sequence. Selection retains the ordered occurrences. Both factories reject null inputs and null members. Independent Digests can reuse numbers. See Q1 for the lower bound.
* **DR-3** · [ElementDigestEntry](../../../src/main/java/net/fhirfactory/harmonia/model/cim/ElementDigestEntry.java) is final with exactly four private final fields of the accepted types. It retains immutable Topics and the original String directly. All three references are required. There is no parsing, trimming, Unicode conversion or Naming size limit on the payload. Construction alone establishes no datatype conformance. Default entry and Digest rendering omit payload text. See Q2 for visible metadata.
* **Equality** · Entry equality and hashing use sequence, both ordinary Topic paths and exact String content. Digest equality and hashing use the entire ordered list. A version-only replacement can be equal and still require different interpretation. The successor probe verified both version changes directly. Consumers must compare full Topic entries or versioned forms when release fidelity matters.
* **Selection** · Both masks are required and evaluated as a conjunction on one entry via existing Calliope `TopicMask.matches`. Neither the String nor a child participates. The independent cross-occurrence case and positive control are recorded in [02](02-test-assessment.md).
* **DR-4** · Both identifier slots use existing Calliope Topics including optional per-segment versions. No reflection, package-derived identifiers, class-name convention or parallel registry appears. The API can carry stable canonical paths across Java renames. Any syntactically valid Topic can be supplied. Governance of a concrete path, definition and encoding cannot be inferred from its Java type. Only illustrative bindings appear in tests.

## DR-2 · Complete tracked delta

Inspected the added and removed lines across all 83 tracked paths, grouping repeated constructor changes by signature and forwarding body. Checked the compiled hierarchy independently against the accepted build.

| Files | Count | Effect |
|---|---:|---|
| Element | 1 | Sole owner, private final field, final getter, public empty default, protected non-null injection. No setter. |
| CompositeBusinessElement and seven ArchiMate layer bases | 8 | Retain public no-argument construction and forward through protected overloads. Composite remains field-free. |
| Concrete non-relationships including Grouping and Location | 60 | Replace implicit public defaults with explicit defaults and add public Digest constructors. |
| Relationship and eleven specialisations | 12 | Preserve required endpoints and old descriptors. Forward supplied Digest. Association preserves default undirected and explicit direction paths. |
| ElementValidationException | 1 | Append collision reason without reordering existing reasons. |
| HierarchyTest | 1 | Two package-local accessors expose existing fixture metadata. Existing assertions remain intact. |

The seven additional implementation inputs were two production values, four test classes and Junie's report. No unrelated change was found. All 81 types, 80 parent edges, abstract flags and 82 existing public/protected constructor signatures survive. All 71 concrete classes support default and explicit ownership. Existing external subclasses with their own `digest()` need compatibility review before adoption.

Changing ownership requires a successor. Sharing an immutable Digest assigns no Element identity. The existing identifier, Local, Snapshot, Current, aspect, containment and validation paths are untouched. The composite probe found exactly the two endpoint references and one edge, with separate parent, child and edge Digests. No automatic aggregation, independent version mechanism, extension mapping or IU promotion path appears. The integration fixture's empty IU assertion alone cannot establish isolation. The source boundary and byte-identical core support that conclusion for this repository.
