# 4 · Relationships and operational responsibility

[Hierarchy](01-hierarchy.md) · [Historical scenarios B and C](../hcim-scenarios.md) · [Review F8–F9](../review/hcim-direction-critical-review/05-identity-and-relationships.md)

## First-class relationships

A relationship can be embedded, cited, corrected or returned as a root. Use two required domain endpoints with ordered roles, expected type and scoped Reference or a typed domain key. Keep actual historical target version when it matters. Attach a source-scoped statement identifier or versioned path, scope, asserting party, effective period and assertion time where known, basis and correction target. Preserve uncertainty explicitly. IU provenance and access history stay outside the edge. Keep a source's reported association distinct from an independently verified link.

| Subclass | Direction and validation |
|---|---|
| Composition | Whole to integral part. Reject cycles and conflicting exclusive composition in scope. |
| Aggregation | Whole to member. Sharing permitted. |
| Assignment | Actor to role or role to behaviour. Allocation alone cannot prove performance. |
| Realization | Concrete to more abstract, such as function to service it realises. |
| Serving | Provider to consumer of functionality. Check availability separately. |
| Access | Behaviour or active structure to passive structure. Record read, write, read/write or unspecified independent of arrow drawing. No authorisation implication. |
| Influence | Influencer to motivation element with applicable sign and strength. |
| Association | Unspecified connection where more specific semantics do not apply. Preserve directed or undirected form. |
| Triggering | Temporal or causal precedence between behaviours. No dispatch. |
| Flow | Transfer from source to recipient. Preserve what flows. |
| Specialization | Specific to general of compatible kind. Reject cycles. |
| AndJunction, OrJunction | Connector with incident edges of one relationship type and valid direction. All versus one or more paths. Validate complete branches together. |

Validate endpoints, direction, cardinality and permitted pairs under the released model before claiming a verified edge. Missing or disputed ends stay as source evidence. Require the ArchiMate 3.2 C226 relationship tables and connector checks before claiming exchange conformance. A domain claim need not have a lossless diagram equivalent.

## One addressable undertaking

Assignment expresses who performs maintenance, Serving identifies the consuming process and Contract records the terms. The same assignments and booking service can support two mandates with different equipment, exclusions and retained accountability. A delegation must identify which mandate applies. Use **Responsibility extends DataObject** for one scoped duty under one mandate. No new fundamental relationship or second Obligation class. A simple allocation still needs only Assignment.

~~~java
class MedicalDevice extends Equipment {}
class BusinessRole extends BusinessElement {}
class BusinessFunction extends BusinessElement {}
class BusinessService extends BusinessElement {}
class Assignment extends Relationship {}
class Responsibility extends DataObject {
    Identifier dutyId;
    Reference<Contract> mandate;
    Reference<BusinessRole> holder;
    Reference<Element> subject;
    DutyCapacity capacity;
    Reference<BusinessFunction> function;
    Reference<BusinessService> service;
    CodeableConcept scope;
    Period effective;
    Reference<Responsibility> delegatedFrom;
}
class MaintenanceReport extends DataObject {}
~~~

Reference<T> denotes a domain target constraint. Use FHIR Reference only where a FHIR target is legal. Require dutyId, mandate, holder, subject, capacity, scope and effective period once each, and at least one of function or service (each 0..1). Use Contract for the terms of the mandate. Where only an informal instruction exists, preserve the report without inventing a contract. For pump maintenance constrain subject to MedicalDevice. Preserve site, covered tasks and exclusions in the governed scope definition. Bind appointments of actors to roles separately. Distinguish performance, accountability, monitoring, maintenance and escalation capacities. Delegation adds one parent duty, grantor, acceptance evidence and bounded authority. Require compatible scope, no cycles and a period within the parent mandate. A mere report of proposed cover cannot establish acceptance. A work assignment can cite the duty without creating a new enduring one.

### Pump 71, June, UTC

| Evidence | What it establishes |
|---|---|
| Register A links asset 71 to serial M/901 and Device/39 v7 | Hospital H owns the pump under an attributed ownership Association. Separate PA2 reports patient use. A bay scan establishes neither. |
| Contract C, D4, Engineering role, pump 71, repair function v4, June, excluding calibration | Engineering owes repair. Assignment links the role to the function. The function realises the maintenance service serving ward operations. |
| C, D5, H safety lead, same subject and service | Retained accountability. In an alternative version C2 of C, change only D4's performer to vendor V. The query “who owes attendance?” must change while D5 and the booking desk stay fixed. |
| Separate mandates | V calibrates, telemetry desk monitors, duty manager covers escalation under v5. An operator requires its own roster. Concurrent distinct scopes are valid. |
| W1 at 08:16 cites D4 and exact input U8 revision 3 | W2 delegated to J. Confirmed transfer to K at 09:00 starts W3. At 08:30 J covers the job, at 09:30 K. A timeout leaves transfer uncertain. D4 persists. |
| J reports at 08:55, received 09:40 | Exclude from knowledge at 09:30. Retain against W2 without replacing W3. K's 10:00 report cannot itself authorise return to service. |

Use half-open work shifts only for this example, preserving original Period inclusivity. Distinguish unknown end, expressly open cover and expiry. Keep competing exclusive claims until the responsible process resolves them. Ergon, Ponos and Praxis coordinate activity. HCIM neither starts escalation timers nor resolves work outcomes.

Twin T7 refers to 71 in a maintenance context. A telemetry Twin may share that referent. Keep separate context, binding authority and history. Replacement equipment needs a distinct binding. No rebinding from proximity, late reports or transfer.

**Historical acceptance case.** For 13:00 on 10 June, A's evidence by 11 June names the ward lead. A correction recorded 12 June changes escalation from noon to the site manager. A knows this by 13 June. Hospital B first receives it on 14 June and cannot claim that knowledge on 13 June. Retain observer availability evidence, correction scope, mandate and exact source state. Check today's disclosure separately. A correction does not change B's own rota. Missing history yields uncertainty.
