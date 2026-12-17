# 05 · Accepted baseline impact assessment

**For disposition.** The literal digest inheritance sketches are incompatible with 3A. Most other needs can be investigated as additive specialisations, values or external semantic checks. No accepted change is authorised or presumed necessary if the Architect permits alternatives. See the [source inventory](02-existing-model-inventory.md) and [decision options](06-outstanding-architectural-decisions.md).

## Increment 1

[Closure and continuing obligations](../../review/hcim-increment-1/06-acceptance-closure.md) cover 81 hierarchy types, 80 edges and eleven concrete relationship kinds. Preserve D01–D17 direction and the [structural semantics](../../review/hcim-increment-1/02-contract-verification.md).

| Change under consideration | Impact and required evidence |
|---|---|
| Add domain specialisations of BusinessActor, BusinessRole, BusinessInteraction, BusinessCollaboration, DataObject and CompositeBusinessElement | Additive outside the closed ArchiMate inventory. Keep constructors calling the accepted default or digest path. No new layer or mandatory fields on abstract bases. HierarchyTest enumerates ArchiMate names. ElementDigestIntegrationTest exercises existing construction. Test new domain classes separately. |
| Add PractitionerRoleContext | Technically extensible through protected Relationship constructors. A new relationship kind raises D07 governance even outside archimate. Reusing a qualified Association changes the literal sketch and needs disposition too. Keep source and target final. Final collectReferences precludes appending new typed endpoints there. Check inherited mutable optional role, meaning and period qualifications after changes. |
| Add reference-bearing fields and grouped values | Additive if owners expose each InternalReference through inspection, including nested Fulfiller, clinical and responsibility references. Never list a referenced target as a child for convenience. Test ordering, duplicates, unresolved locals and mixed pins. Changing final relationships() to return referenced edges or Topics breaks its return type and inspection contract. Distinct accessors preserve it. |
| Add graph, duty and target validation | Additive as separate semantic validation. Tightening existing constructors globally or treating unknown evidence as verified changes accepted structural permissiveness. F01 mandates role and meaning checks where required. F02 requires fixed evidence for historical claims. Retain F03 distinct test participants, F04 inspection guidance and F05 portable independent assertions. |
| Promote identity or metadata into Element | Potentially breaking across every subtype and consumer. Local keys are optional and root-scoped, object equality independent. Do not redefine equality/hash on mutable lists or make global IDs compulsory. A separate occurrence association deserves assessment before altering the base. |
| Widen sealed InternalReference, retarget Snapshot, or auto-resolve Current | Breaking semantic or exhaustive-switch risk. Preserve Local, Snapshot and Current and the exact core IU tuple. A native FHIR Reference, canonical version or contained fragment has no automatic IU meaning. A managed child selector or new variant needs explicit review. |

## Increment 2

[Closure](../../review/hcim-increment-2/18-acceptance-closure.md) retains seven corrected findings. The accepted API already migrated Period bounds and Coding shape. Repeating such changes would affect consumers, equality, record patterns, constructors and serialisation assumptions.

* **Additive** use of existing Period, FhirDateTime, FhirInstant and lexical values can preserve open bounds, partial dates, fractional digits, leap seconds and offset spelling. EffectivePeriod and EffectiveDateTime are absent. Determine point versus interval and boundary policy before reuse. Never normalise every source to java.time.Instant or assume a duration from partial dates. Preserve accepted date-only reversal policy and mixed-bound interpretation (+14:00 lower and −12:00 upper). Contextual timezone and actual leap-event checks remain downstream.
* **Additive** supporting immutable values can group existing types without joining DataValue. Java records cannot be subclassed. Adding a permitted DataValue variant affects exhaustive consumers. Changing record components, collapsing primitive occurrence metadata, rejecting all partial Coding values or replacing Reference by an internal pointer would reopen accepted fidelity concerns. Preserve reference membership checks at enclosing resource scope, including bare # only from contained resources.
* Re-run corrective coverage for I2-01 partial Coding, 02 repeated contact names, 03 contained references, 04 extension-only primitives and indexes, 05 quantity/Range precision, 06 temporal comparison and 07 lexical forms. Include structural interoperability with the accepted R5 snapshot evidence. Datatype metadata alone cannot discharge resource, backbone or modifier obligations.

## Increment 3A

[DR-1–5](../../candidate-composite-revision/08-decisions.md) and [closure](../../review/hcim-increment-3a/04-acceptance-closure.md) govern the following differences.

| Proposal | Technical consequence |
|---|---|
| P8 extends ElementDigestEntry | Final class. Removing final permits mutable or overriding behaviour. Its instanceof equality covers only sequence, qualifier, structure and value. Adding preference level and validity in a subclass could ignore differences or break symmetry and hash collections. |
| P11/E17 extend ElementDigest | Final class and private collection constructor. Relaxing both exposes normalisation and immutable ordering guarantees to extension. Base equality ignores assessedAt. Static empty/of return the base type. Element.digest() is final and the owner cannot swap digests. |
| Advisory alternative D01 | Compose an immutable entry with preference level and validity, or digest with assessment evidence. Explicitly define equality including additional components, sequence uniqueness per collection, null/empty distinction, and reconstruction. Wrappers are not substitutable as entries or digests. The Architect must approve the difference. |
| R4/5 and E12 additional named digests | Additive if separately scoped. No implicit aggregation, duplicate authoritative copies or mutation of intrinsic digest. Clarify successor policy for refreshed named values. Changing the intrinsic digest requires a successor Element even if the local key is retained. |

Preserve nonnegative unique explicit sequence numbers, gaps, repeated values at different numbers, same-entry mask matching and exact Strings. Java equality can equate entries with different Topic versions because Topic compares paths. Verify complete versioned entries and version absence explicitly. Preserve Q2 payload redaction and zero-PHI logging obligations, including metadata and length exposure.

O1 requires governed qualification, structure, version and encoding before semantic use. O2 requires executable JSON and XML reconstruction including reordering at Increment 4. O3 requires authorised projection, disclosure and provenance at Increment 5, including IU Digest promotion. O4 requires external subclass compatibility with final digest() at integration. L18 separately requires both semantic round trips within 3B. Neither Java reconstruction nor later transport gates discharge L18.

## Unaccepted 3B and regression exposure

Changing PractitionerRole's superclass removes composite assignability. Replacing CarePlan breaks named consumers and nested Activity use. Moving Patient.person from contained actor to reference changes traversal, local resolution and setter signatures. Moving Encounter dates, participant groups and stays can lose information. These affect the 19 candidate tests, fixture and prospective consumers even though outside accepted 518. Retain useful assertions for immutable collection views, pins, digest ownership, nulls and duplicate keys. Inventory any intentionally replaced assertions before future implementation. Do not silently drop coverage to restore a count.

A future authorised change should verify the 518 accepted identities independently, protect the core binary/API baseline and constructor coverage, then assess the 19 candidate cases and add semantic negative tests. Current verification in [01](01-consolidated-reconciliation-report.md) establishes the existing suite only.
