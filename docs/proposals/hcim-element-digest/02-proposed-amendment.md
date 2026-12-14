# Accepted HCIM amendment · Element Digest

**ACCEPTED · Solution Architect · 13 December 2026.** The [formal acceptance](../../candidate-composite-revision/08-decisions.md#elementdigest-architectural-acceptance) covers [DR-1 through DR-5](04-open-decisions.md) and the sequence integrity rule. Architectural review is closed. Implementation planning remains separate.

Companion to the [hierarchy](../../candidate-composite-revision/02-hierarchy.md), [aspects](../../candidate-composite-revision/04-aspects.md), [datatype decisions](../../candidate-revision/03-datatypes.md) and [transformations](../../candidate-composite-revision/07-transformations.md).

## Accepted entry model

Every HCIM Element owns a non-null immutable ElementDigest containing zero or more immutable ElementDigestEntry occurrences. The following declaration shows the accepted fields only.

```java
public final class ElementDigestEntry {
    private final int sequence;
    private final Topic qualifier;
    private final Topic structure;
    private final String value;
}
```

| Field | Meaning |
|---|---|
| sequence | Explicit occurrence order within the owning Digest |
| qualifier | Governed canonical identifier for the semantic qualification |
| structure | Governed canonical identifier for a recognised FHIR datatype, HCIM datatype or JSON representation |
| value | Serialised information conforming to the identified structure |

The [original three-Topic proposal](01-architecture-investigation.md) is superseded. ElementDigest and InformationUnitDigest describe different subjects. Neither Digest nor entry type inherits from its IU counterpart. Existing IU selection, indexing, subscription and routing remain unchanged.

## DR-1 · Ordering, duplicates and equality

Sequence is information carried by each occurrence. Order entries by ascending numeric sequence. Preserve the supplied numbers through copies and interchange. Never infer order from a Java collection, JSON property order or XML position. Any collection traversal order exposed to callers is derived from sequence.

**Accepted integrity rule.** Sequence numbers must be unique within each Digest. Gaps are permitted. A tie cannot establish a total order without an extra rule. Reject a collision explicitly at construction or decoding, including a repeated sequence with identical content. Never overwrite, deduplicate, break ties by input position or silently renumber. Preserve the original input for correction under its custody contract. Sequence can recur in another Digest. Uniqueness requires neither a fixed starting number nor contiguous numbering.

For example, occurrences 30 and 10 can carry identical qualifier, structure and value. Both survive and are read as 10 then 30. A second occurrence numbered 10 conflicts even if its qualifier differs. The rule applies to occurrence numbers only.

Entry equality compares sequence numerically, qualifier and structure with existing `Topic.equals`, and value with exact `String.equals`. Hash the same fields. Digest equality and hashing use the complete sequence-ordered entries, including multiplicity and the sequence numbers themselves. Reordering input leaves equality unchanged. Renumbering an entry changes equality. Serialised JSON strings with different spelling can compare unequal even if they decode to equivalent objects.

Topic path equality ignores optional versions. Two entries differing only by a Topic version therefore compare equal when all other fields match. Retain every supplied version on copy and interchange. Check exact release bindings separately via complete Topic entries, versioned canonical forms or explicit version constraints. Equality alone cannot justify substituting definitions or dropping a version-only change.

| Change to an otherwise identical Digest | Equality under DR-1 | Preservation obligation |
|---|---|---|
| Supply the entries in reverse order with their original sequence numbers | Equal | Read in numeric sequence order. |
| Add another occurrence of the same content with a fresh sequence | Unequal | Retain both occurrences. |
| Change only the structure Topic version on the same path | Equal | Carry the new version into the successor and check the binding before interpretation. |
| Change the serialised decimal from `5.00` to `5.0` | Unequal | Preserve the supplied spelling and precision. |

## DR-2 · Construction, ownership and versioning

Every Element receives its Digest at construction. Default to an empty immutable Digest, which asserts nothing. No in-place edits or reassignment are permitted. Changing the Digest requires a successor Element.

**Proposed Java integration.** Place both final value types beside Element in `net.fhirfactory.harmonia.model.cim`. Declare one private final field on Element with a final `digest()` accessor. Preserve existing constructors and forward a supplied Digest through each inheritance path. A small `empty()` factory and a defensive, sequence-sorted immutable list exposed by `entries()` suffice. Validate required inputs and sequence uniqueness before publishing the list. Redact diagnostic output. No wrapper, additional owner or ordering service is needed.

Keep the EIS-derived hierarchy intact. The Digest contributes no children, relationships, local keys or internal references to Element inspection. Navigation links remain explicit under the existing root validation contract.

Identity concerns which Element the information describes. Identifiers designate it in a given scope. Versions distinguish states or releases. An occurrence sequence serves none of these purposes. A qualified entry may assert Element-level version information when governed by its binding. Such an assertion neither creates a versioning framework nor assigns an IU managed revision. A datatype definition version identifies the interpretation of a value independently of the Element's version.

| Event | Lifecycle implications |
|---|---|
| Construct | Supply the complete immutable Digest when constructing the Element. The existing mutable assembly of children, references and aspects remains separate. No live recalculation. |
| Copy | An unchanged, authorised copy may share the immutable Digest. Reassess meaning, scope and disclosure before carrying it to a changed subject. Sharing does not share Element identity. |
| Compose | Each child, relationship and composite holds its own Digest. A parent's Digest neither inherits nor aggregates its children's entries. No extra IU results arise. |
| Transform | Establish new qualifications for the resulting subject under the mapping. Retain or derive entries only where justified. A changed Digest requires a successor Element. Revalidate the completed root and check derived values against their authoritative fields before publication. |
| Publish a successor | Treat an encoded Element Digest as representation content. Changing it in a published representation requires a successor IU with a new UUID and provenance to the exact input. Never mutate the old representation or infer a managed revision. |
| Manage IU metadata | IU Digest-only revisions follow existing core rules. deriveSuccessorAsClone preserves representation and IU Digest. deriveSuccessorWithMinimumMetadata takes a supplied representation and defaults its own IU Digest to empty. Neither inspects Elements. |

Constructing a successor Element alone creates no IU. The successor IU rule applies when a transformation changes the governed information representation.

## DR-3 · Serialised payload and selection

The String holds serialised FHIR or HCIM datatype information, or JSON for other structured information. A recognised datatype retains its structure identifier even if its serialisation uses JSON. Naming field limits and Topic escaping apply only to the two Topic identifiers. The String requires no Topic conversion, payload wrapper or new serialisation framework. The selected datatype encoding and actual transport may impose their own constraints. Preserve the supplied text without silent truncation or normalisation. Withhold interpretation if conformance cannot be established.

TopicMask can select qualifier and structure on **the same entry** using `q.matches(e.qualifier()) && s.matches(e.structure())`. Return selected occurrences in sequence order. Any payload comparison requires explicit rules for the intended use. No implicit TopicMask, JSON query or clinical equivalence applies to value.

## DR-4 · Governed identifiers and projection

Use existing Calliope terminology infrastructure for both canonical identifiers. Bind structure to the governed datatype or JSON definition independently of Java class names, package names and refactors. Use existing Topic version conventions to identify versioned definitions. Each binding specifies permitted structures, definition release, encoding and interpretation context. No new terminology registry is required.

| Sequence | Illustrative qualifier meaning | Illustrative structure meaning | String content |
|---|---|---|---|
| 10 | Directory review month | FHIR date, release 5.0.0, lexical encoding | `2026-12` |
| 20 | Local classification detail | Governed JSON object encoding | `{"group":"A","rank":2}` |

The labels illustrate meaning only. Exchange requires the actual governed Topics. An unknown binding cannot authorise a semantic claim.

Only an explicit governed transformation may project Element information into an IU Digest. The mapping must define how to derive the target Topic pair from the source qualification and serialised information. An incompatible or oversized String cannot silently become an IU Topic. An explicit promotion rule must identify the source occurrence and subject, permitted structure and version, target IU qualifier/value semantics, disclosure authority, collision policy and transformation evidence. For example, two equal qualifiers on different children cannot silently become one last-write-wins IU key. Omit unauthorised promotion and refuse required ambiguous promotion. Never expose serialised payloads through default logging or incidental subscription criteria.

## Semantic authority

A lightweight classification such as a directory category can live in the Digest when its binding assigns it there. A claim that a practitioner fulfilled a role during a shift belongs in a DataConceptAspect with governed Coding, context, effective period and fixed evidence where required. Keep assertion and assessment times distinct. A Topic cannot replace Snapshot proof. A structured field such as a measurement retains its comparator and unit in its typed value.

Assign one authoritative representation per meaning and purpose. A derived search hint must be reproducible from that source and cannot override it. If a mutable aspect or field changes after construction, recheck any dependent qualification before use. On conflict with the source, withhold the affected interpretation and construct a successor Element or refuse the projection. Do not resolve by entry order.

## FHIR extension correspondence

The [R5 Extension definition](https://hl7.org/fhir/R5/extensibility.html) governs native occurrences. HCIM Element differs from the FHIR Element base. A primitive or datatype occurrence may have no separate HCIM Element. Preserve source paths, parent grouping, position, ids, exact URL, release/profile, ordinary or modifier placement, choice tag, primitive metadata and value precision at the native occurrence. Keep source-to-projection correspondence in governed mapping evidence. An ElementDigestEntry alone has no general inverse.

| Source case | Preservation and projection |
|---|---|
| Known simple extension | A governed mapping may derive a qualifier from the URL and context, structure from value[x] and value from the complete permitted encoding. Keep the exact source URL even when the qualifier is a local alias. |
| Complex or nested extension | Preserve the tree and each child URL, including relative child names. Enforce ext-1 at each node, nested extensions xor value[x]. Never flatten siblings into unrelated claims. A summary requires a specific mapping. |
| Repeats | Retain distinct occurrences, including identical ones, in source order. Track the owning field and index separately. Digest sequence orders projections within a Digest and cannot reconstruct native grouping or position. |
| Primitive without scalar | Retain its id, extensions and array alignment. Do not manufacture false, empty text, JSON null or an ordinary assertion for an absent value. |
| Unknown ordinary extension | Retain the original occurrence under the preservation contract. No inferred qualification. If preservation is impossible, refuse a required lossless result. |
| Known modifier | Preserve placement and apply its governed effect to the affected interpretation before deriving any qualification. A loose flag cannot substitute for that effect. |
| Unknown modifier | Preserve as modifier evidence. Block affected claims, derived entries and IU promotion until understood. Refuse an output requiring that interpretation. |

For example, two grouped contact extensions can each have a child named `role`. Projecting two role values loses which contact each qualified unless the native groups and correspondence remain available. JSON carriage alone cannot restore that association.

## DR-5 · Placement

ElementDigest and ElementDigestEntry together form the first foundation activity in HCIM Increment 3. Increment 2 must first complete its current corrective implementation, independent review and formal acceptance. The [impact assessment](03-increment-impact.md) keeps those obligations separate from the new work.
