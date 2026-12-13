# 6 · Qualified relationships

**Direction.** Exclude Junction entirely from canonical elements, including abstract, concrete and disguised intermediary nodes. Represent each business claim as an explicit Relationship. A list preserves occurrences without implying a logical operator.

## Candidate contract

Store each edge once, for example in PractitionerRole.affiliation or its allocations list. The inherited relationships() method returns a read-only view of those local edges. For a separately managed edge, inspect its Snapshot through internalReferences(). A domain accessor may select an existing reference by its established role. It must never fetch the edge or maintain a parallel collection.

```java
abstract class Relationship extends Element {
    private InternalReference source;
    private Coding sourceRole;
    private InternalReference target;
    private Coding targetRole;
    private Coding meaning;
    private Period effective;
}
```

This example uses Local or Snapshot endpoints. A relationship defined over scoped domain designations can instead use typed domain references with issuer or namespace and version where material. Preserve corresponding native references. Require two ends, their roles, one concrete subtype, explicit meaning and all relevant qualifications. The subtype determines the relationship type. Preserve orientation including undirected Association. Retain context, claimant, statement occurrence, assertion time, evidence, correction target and effective time where applicable, directly or through the cited domain record. Validate compatible endpoint kinds, direction, cardinality, scope, temporal overlap and evidence before asserting verified relationships. For absent or disputed endpoints retain the reported evidence and uncertainty. Never manufacture a verified edge. A returned edge cannot refer back by Local to another root.

| Type | Interpretation and check |
|---|---|
| Association | Qualified connection such as practitioner affiliated with organisation where no stronger predicate applies. |
| Assignment | Actor allocated to role, or role to behaviour. Preserve planned versus effective scope. |
| Serving / Realization | Functionality serves a consumer. A function realises a service. Distinguish both from the site's hosting claim. |
| Composition / Aggregation | Whole to integral part or shared member respectively. Reject cycles and competing exclusive wholes for composition in the same scope. |
| Access | Active structure or behaviour accesses passive information with read/write mode. No permission follows. |
| Triggering / Flow | Precedence between behaviours versus transfer of a specified thing from sender to receiver. |
| Influence / Specialization | Qualify effect on motivation, including strength when known. Specialise compatible kinds toward a general kind without cycles. |

Formal ArchiMate export additionally requires release-specific permitted-pair checks against the relationship tables. Withhold unsupported exchanges. Business Composition requires explicit domain evidence even when an object owns a field. An IU DERIVED_FROM link describes management lineage independently of all these types.

## Multi-party case

Clinic O engages A to provide S at L on Tuesday. The source attests the following separately under arrangement K.

| Key | Endpoints and type | Qualification |
|---|---|---|
| e1 | A → O Association | professional affiliation for December |
| e2 | A → R Assignment | rostered sonographer on Tuesday morning under K |
| e3 | R → scanning function Assignment | scoped to K and clinic O |
| e4 | scanning function → S Realization | imaging service specification v2 |
| e5 | S → L Association | hosted Tuesday mornings |
| e6 | S → L2 Association | hosted Friday under a separate schedule |

K is a real business arrangement cited as context. No intermediate graph object is needed. e6 does not roster A at L2. A separate clinic can operate a different service at L. Preserve an unfilled role without e1 or e2. For contractual duties retain [the pump case](../candidate-revision/04-relationships.md) with classified Equipment replacing a mandatory device subclass. A mandate, performer, accountable party and delegation are independently citable.

## Logical scope

When required, attach a typed condition **value** to the relevant rule or qualification. It has no identity or endpoints and cannot appear as a node. Example for a proposed booking dependency, with leaves referring to explicit, scoped evidence predicates over cited edges.

```text
IF requiresImaging
THEN ALL(valid(e1), valid(e2), ANY(hostAt(e5,L), hostAt(e6,L2)))
ELSE TRUE
```

Evaluate at a specified instant and knowledge cutoff in a common arrangement, checking location, performer and period compatibility. For a fixed requested site constrain each branch to that site. On Friday e6 alone cannot satisfy the Tuesday allocation. This example describes a dependency, never an authority grant.

Proposed grammar requires nonempty, finite, acyclic operands with typed references. ALL is false on any false and true only on all true. ANY is inclusive, true on any true and false only on all false. EXACTLY_ONE is false for two known true or all false, true for one true and all others false. Remaining cases yield unknown. IF selects the corresponding branch for a known guard and yields unknown otherwise. Missing evidence is unknown. Reject malformed or out-of-scope expressions. Never treat uncertainty as satisfaction.

For external ArchiMate Junctions, pin the dialect, retain the original topology in RAW and validate incident relationship types, directions, grouping and split/join meaning. Translate only equivalent dependencies into qualified edges and explicit conditions with traceable branch correspondence. Compare branch outcomes including simultaneous alternatives. A synchronising join requiring event history cannot be reduced to a Boolean test of edge existence. Preserve only under an allowed opaque contract or reject affected transformation where timing, multiplicity or logic cannot be represented.
