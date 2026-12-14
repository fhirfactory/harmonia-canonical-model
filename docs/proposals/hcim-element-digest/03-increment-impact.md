# Increment impact and sequencing

**DR-5 accepted by the Solution Architect.** ElementDigest and ElementDigestEntry together form the first foundation activity in HCIM Increment 3, before new composite construction. Increment 2 must complete its existing corrective implementation, independent review and formal acceptance, in that order. Its scope and historical findings remain unchanged. The [amendment](02-proposed-amendment.md) received [formal acceptance](../../candidate-composite-revision/08-decisions.md#elementdigest-architectural-acceptance). This placement grants no implementation authority.

## Why keep Increment 2 separate

The [implementation report](../../hcim-increment-2-implementation.md), [independent findings](../../review/hcim-increment-2/04-findings.md) and [recommendation](../../review/hcim-increment-2/05-acceptance-recommendation.md) concern preservation in the datatype subset. The independent recommendation is REJECT. It is not an architect's disposition.

I2-04 concerns primitive existence, extension identity, supported choice alternatives and aligned occurrences. At the time of the original investigation, [Extension](../../../src/main/java/net/fhirfactory/harmonia/model/cim/datatypes/Extension.java) carries url, value and nested extensions without its own id. DataValue excludes Availability and ExtendedContactDetail. ElementMetadata maps primitive occurrences by key, while some scalar checks overlook extension-only presence. These values do not inherit cim.Element. Even a perfect Element Digest cannot repair a lost primitive slot or supply an absent Extension.id.

Rechecked [R5 5.0.0 profiles-types.json](https://hl7.org/fhir/R5/profiles-types.json) against the [verified digest](../../review/hcim-increment-2/02-standards-correspondence.md). Extension.id is 0..1, url 1..1, extension 0..* and value[x] 0..1 with both named alternatives. BackboneElement.modifierExtension is separately marked as modifying. A semantic projection cannot establish these native distinctions, even when the String can hold an entire JSON object.

| Options considered before DR-5 | Impact |
|---|---|
| Amend Increment 2 now | Mixes native datatype corrections with a cross-hierarchy construction change and a new semantic contract. Adds regression scope without closing I2-04. |
| Begin Increment 3 with the foundation | Allows native preservation to be verified independently. Establishes constructor conventions once before additional composites and relationship work. Selected under DR-5. |
| Wait until portable representation | Delays constructor and semantic decisions until more subclasses and construction sites exist. Increases retrofit work. |

I2-01 through I2-03 and I2-05 through I2-07 remain independent. A serialised value cannot legalise a rejected coding, recover a missing contact name or repair temporal, reference, quantity and primitive errors. I2-10 still concerns governed Aspect qualifications. No automatic resolution of any earlier finding is proposed.

## Structural cost and compatibility

[Increment 1 closure](../../review/hcim-increment-1/06-acceptance-closure.md) covers 81 hierarchy types and 80 inheritance edges. The inspected hierarchy has 79 archimate classes plus [Element](../../../src/main/java/net/fhirfactory/harmonia/model/cim/Element.java) and CompositeBusinessElement. Of 71 concrete types, 60 currently rely on implicit no-argument construction and 11 are relationship specialisations. Java constructors are not inherited. A final field at the root alone would leave most callers able to create only empty Digests.

* Retain the existing public no-argument descriptors, including those generated for public abstract bases. Forward a nonempty Digest through intermediate abstract classes and expose it on concrete types. Check downstream subclasses for a conflicting digest() method before adopting a final accessor. No such CIM method was found here.
* Preserve Relationship source and target requirements, all existing endpoint constructors and Association's directed overload. Carry a supplied Digest alongside those arguments. Keep CompositeBusinessElement field-free and its BusinessElement parent intact.
* Preserve inspection order and full-root validation. ElementDigest and its entry sit outside the enumerated ArchiMate package and outside the containment tree. No core-to-CIM dependency, new service, general builder hierarchy or representation wrapper is needed.

## Dependencies and later evidence

Under the [existing sequence](../../candidate-composite-revision/09-readiness.md), these are proposed review checks contingent on separate authorisation.

| Stage | Evidence for review |
|---|---|
| Increment 1 baseline | Retain parent classes, abstract flags, public constructor compatibility, existing local, Snapshot and Current behaviour and core API parity. F01 and F02 remain mandatory semantic gates. F03 and F04 inform distinct-child and inspection tests. No change to F05 disposition. |
| Increment 2 | Complete corrective implementation, independent review and formal acceptance under the existing preservation contract. No ElementDigest prerequisite. |
| Increment 3 foundation | Verify empty and supplied Digests across the hierarchy, defensive copies, successor construction, redaction, composite and child independence, edge construction and unchanged reference counts. |
| Increment 3 ordering and equality | Supply entries out of order. Retain repeated content with distinct sequences. Accept gaps and reject repeated sequence numbers within one Digest. Verify that independent Digests can reuse the same numbers. Check equality and hashes across permutations, sequence changes, String differences and version-only Topic changes. Verify that changing only a Topic version preserves equality and hash codes while the successor retains the changed version. Compare versioned canonical forms separately to detect loss. |
| Increment 3 selection and terminology | Match qualifier and structure on one occurrence. Exclude cross-entry matches. Exercise release constraints independently of path equality, payloads exceeding 256 code points and unchanged IU masks. Verify canonical identifiers remain stable across Java class renames. |
| Increment 3 semantic slices | Distinguish direct classifications from evidenced Aspects. Reject stale projections and attempts to use Digest data as missing relationship roles or historical proof. |
| Increment 4 portability | Round-trip explicit sequence, both Topics with exact versions including version absence, exact String text, empty Digests and repeated content. Permute the outer JSON entry properties and XML entry order while keeping the payload String unchanged. Missing required sequence cannot be inferred from position. Define how readers recognise pre-Digest content without rewriting historical IUs. |
| Increment 5 transformations | Verify source-to-entry traceability, extension grouping, modifier refusal, successor provenance and no implicit promotion. Test explicit promotion with repeated keys, ambiguity and withheld disclosure. |
| Increment 6 integration | Only under separate Harmonia approval, verify actual custody, authorisation, routing and subscription outcomes. |

[Investigation evidence](01-architecture-investigation.md) covers existing contracts. The [five decisions](04-open-decisions.md) resolve architectural direction. The evidence above for future increments is prospective.
