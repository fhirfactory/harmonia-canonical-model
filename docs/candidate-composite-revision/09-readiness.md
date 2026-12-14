# 9 · Implementation readiness

The [ElementDigest acceptance](08-decisions.md#elementdigest-architectural-acceptance) establishes the first activity and entry condition for Increment 3. Other proposals in this revision of the [six increments](../candidate-revision/09-readiness.md) retain their existing governance status. Architecture acceptance and separate implementation authorisation precede any coding. No runtime dependency gates standalone model completion.

| Order | Proposed increment and dependency | Exit evidence for later work |
|---|---|---|
| 1 | After approval, establish the EIS-derived ArchiMate hierarchy, CompositeBusinessElement, Element inspection, lightweight aspects and unit tests. | Parent and package checks, pure traversal, reference validation, coexisting aspects and unchanged core. |
| 2 | On 1, add the typed values needed for place, registration, directory roles and observation. Bind a first aspect vocabulary. | Preserve partial dates, primitive extensions, repeated Coding, choices, Availability, units and comparator. Verify evidence and context requirements across four simultaneous claims. |
| 3 | **Only after formal acceptance of Increment 2**, following its corrective implementation and independent review, begin with [ElementDigest and ElementDigestEntry](../proposals/hcim-element-digest/03-increment-impact.md) as the first foundation activity. Then address the remaining qualified relationship rules, duties and five named composite slices. | Verify immutable ownership, unique sequence numbers with gaps, repeated content and preservation of exact Topic versions. Demonstrate unfilled role, multi-site service, uncertain person, planned versus actual encounter and partial plan fulfilment. Check endpoint types, logical alternatives, corrections and independent references. |
| 4 | On 3, specify portable representation and mixed-result correspondence using standalone fixtures and supplied core reference values. | Round-trip local keys, native choices and pinned links. Verify zero, one and multiple output plans, unavailable revisions and cyclic binding refusal without a live IU service. |
| 5 | On 4, qualify bounded ingress and independently scoped egress examples offline against pinned definitions and expected results. | Apply the [preservation tests](../candidate-revision/06-assurance.md) including changed evidence, withheld fields and missing RAW. Document supported scope and unsupported profiles. Standalone acceptance can end here. |
| 6 | Only under separate Harmonia approval, evaluate runtime adapters and consumer adoption. | Resolve applicable D03 matters, demonstrate real revision assignment, authorised persistence, partial-write recovery, subscription and Themis behaviour, then meet [compatibility and rollback gates](../candidate-revision/08-compatibility.md). |

## Increment 1 · Ready for authorisation review

After explicit approval, establish the [hierarchy](02-hierarchy.md) including the retained concrete ArchiMate branches, abstract Relationship and empty CompositeBusinessElement. Limit healthcare examples to a small test fixture. Defer specialised information records, production composites, complete FHIR datatypes, vocabulary releases and transformation infrastructure. Include only the typed values needed for foundational inspection, endpoint roles and [optional aspect qualifications](04-aspects.md).

Proposed unit tests for the independent Java JAR follow. No Harmonia services or persistence are required.

| Exercise | Acceptance evidence |
|---|---|
| Construct a fixture with an actor and role using ordinary Java fields. | Direct typed access works. Parent classes, abstract flags, packages and connector exclusion match the hierarchy. |
| Give the role a local key and point an Assignment at it. | findLocal returns the exact child. Duplicate keys, dangling local targets and containment cycles fail validation. Links may cycle without recursive traversal. |
| Inspect a named relationship and a supplied core IU reference. | One edge appears once in the derived view. Snapshot retains the exact revision. Current exposes its anchor without a read. No copied IU management state. |
| Construct a meaning-only aspect, a contextual one and a time-qualified assertion with evidence. | Unused qualifiers may be absent. All four illustrative fulfilment assertions coexist, with repeated codes and distinct contexts preserved. |
| Repeat inspection of detached values in different roots. | Same declared traversal and occurrence order, no parent mutation, remote lookup, persistence or runtime dependency. |
| Run the existing Calliope suite unchanged alongside the new tests. | Existing tests pass and public APIs remain unchanged. |

Vocabulary ownership, first mapping profile and live revision allocation can be settled in their dependent increments. They do not block this foundation. Authorisation remains with the Solution Architect.

## Documentation review evidence

Compared 76 retained direct subclass declarations and abstract flags against the local EIS ArchiMate sources, with ElementBase renamed to Element. Checked the excluded connector family is absent from the hierarchy, the five example parents agree with the tree and the new business base has no management fields. The matrix matches all 158 unique concrete names in the [prior snapshot inventory](../hcim-fhir-r5.md) in order. Selected datatype examples were cross-checked against local org.hl7.fhir.r5 6.1.2.2 model sources. This comparison does not certify every field or profile.

Reviewed coexistence of four assertions, separate semantic and managed links, and result counts of 2, 1 and 2 against the three ingress lists. These are document checks only. Runtime behaviour remains untested.
