# Findings and corrective outcomes

## Subsequent Solution Architect dispositions

**Increment 1 closed with qualification.** The original findings and severities follow this register. The [formal decision](06-acceptance-closure.md) governs subsequent work. All five obligations remain open. None has been corrected and independently verified.

| Finding | Accepted disposition | Continuing obligation |
|---|---|---|
| F01 · Relationship qualification | Structural relationship capability accepted. Mandatory downstream acceptance condition. | Before verified canonical use, enforce mandatory endpoint roles and explicit meaning wherever the governing semantic relationship contract requires them. |
| F02 · Historical reference binding | Reference mechanics accepted. Mandatory downstream acceptance condition. | Before operational reliance on historical or reproducible assertions, require appropriately fixed evidence, including exact IU revision references where necessary. Current-state references must never silently substantiate historical claims. |
| F03 · Distinct-participant testing | Continuing improvement obligation | Strengthen permanent tests with distinct actors, roles and relationship participants. Check that references resolve to the intended objects even when aliases exist. |
| F04 · Subclass inspection contracts | Continuing improvement obligation | Clarify subclass extension requirements and how inspection hooks expose fields. |
| F05 · Datatype and test portability | Continuing improvement obligation | Strengthen independent datatype assertions and improve verification test portability. |

## Original independent findings

No BLOCKER identified for the standalone structural scope. Three QUALIFICATION findings and two IMPROVEMENT findings follow. Probe identifiers refer to the [test assessment](03-test-assessment.md).

## F01 · QUALIFICATION — Required relationship semantics can be omitted

[§06 line 20](../../candidate-composite-revision/06-relationships.md#L20) requires two ends, their roles, a concrete subtype and explicit meaning. [Relationship.java](../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Relationship.java#L19) requires only the endpoints. Both role setters and the meaning setter accept null. P4 showed that an unqualified Assignment passes validate(). The implementation note explicitly calls these fields optional. Presence is a separate issue from checking vocabulary or permitted pairs.

[§09](../../candidate-composite-revision/09-readiness.md) requires foundational support for roles and schedules remaining qualified relationship rules for Increment 3. It does not specify when an incomplete edge must fail. All required values can be represented today. No API declares a verified edge. This supports a bounded structural disposition.

**Decision requested.** Does mandatory presence apply at Increment 1 root validation or at the later gate for asserting a qualified relationship? I recommend the latter with explicit documentation that an incomplete edge is construction data only. Require rejection of each missing role and meaning at the chosen gate. If presence is required now, withhold sign-off until that check and its negative tests exist. No endpoint-kind matrix is needed to check presence.

## F02 · QUALIFICATION — Current is admissible in evidence and endpoint slots

[§04](../../candidate-composite-revision/04-aspects.md) excludes a current lookup as proof of past work. §06 illustrates Local or Snapshot endpoints. DataConceptAspect.setEvidence and the Relationship constructor both take InternalReference. P4 confirms that Current survives validation in either position. The record remains visibly Current. No Snapshot silently changes, and no method asserts historical truth. The examples alone do not specify a closed endpoint union.

**Outcome.** Treat Current only as a request anchor. Exclude it as proof of historical fulfilment under the first vocabulary rules and specify admissible endpoint bindings before verified relationship use. Test that historical and pinned uses cannot succeed from a current request alone. Preserve Current for separately authorised comparisons.

## F03 · QUALIFICATION — Permanent fixtures collapse distinct participants

[ElementInspectionTest](../../../src/test/java/net/fhirfactory/harmonia/model/cim/ElementInspectionTest.java) substitutes a second actor for the role. DataConceptAspectTest and RelationshipTest use several aliases on one object for conceptually distinct targets. The tests establish occurrence order but cannot detect resolution to the wrong participant in those examples. P2 and P3 directly demonstrate the missing behaviour for the reviewed revision.

**Outcome.** Retain a small typed fixture in future regression work. Assert exact identities, distinct roles, repeated meaning with different contexts, one named edge occurrence and rejection of a missing reference contributed through a value. No production healthcare class is needed.

## F04 · IMPROVEMENT — Make the inspection extension contract explicit

Element:47–53,79–86,143–148 relies on subclasses appending every field once. An omitted hook contribution is invisible to validation. Relationship:66 makes its reference hook final, protecting the endpoints but preventing a future subtype from contributing extra named reference fields by that route. No current subtype needs that extension.

**Outcome.** Document the hook order and full-root validation precondition with a small example. Test each new field against direct access. Revisit a protected extension point only if additional relationship fields require it. Keep a single authoritative field per edge. No registration mechanism is warranted.

## F05 · IMPROVEMENT — Strengthen independent assertions and test portability

DatatypesTest uses identical constructions for valid Period expectations. HierarchyTest uses URL.getPath() as a filesystem path and walks an exploded classes directory. Encoded spaces in checkout paths can break that assumption.

**Outcome.** Compare individual bounds to supplied inputs. For directory-based Maven tests convert the code source URL via URI and state the directory assumption. Keep the exact package and parent checks.
