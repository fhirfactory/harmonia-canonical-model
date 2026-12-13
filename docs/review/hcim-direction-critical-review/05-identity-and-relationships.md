# Identity and Relationship Assessment

[Review report](README.md) · F8 and F9 · [Scenarios B and C](../../hcim-scenarios.md) · [Relationship experiment](../../hcim-relationships.md)

## F8 · Distinct uses do not require eight class hierarchies

**Risk.** A syntactically valid key becomes unsafe when copied across scopes. Equally, assigning one exclusive category to each string fails when a native identifier also serves as a business identifier. Classify its use and the evidence supporting that use. The same lexical value can occur in every row below.

| Meaning | Pump example | Safe reuse and limit |
|---|---|---|
| Business identifier | Manufacturer M serial 901 for a defined product family | Qualified value with scheme, applicable scope, validity and reuse rules. Confirm uniqueness with M. |
| Application identifier | Asset application A, tenant North, row 901 | Same value structure with application instance, tenant and record type. The application itself has a separate identity. |
| Native external identifier | Server C Device/901/_history/7 | Preserve native form, base, resource type and version selector. The unversioned record and version 7 answer different questions. |
| Local HCIM identifier | Node 901 in panel snapshot G4 | Scope to graph and lifetime. Copy into G5 needs explicit correspondence. No global UUID requirement. |
| Domain reference | Maintenance mandate targets pump 71, supported by serial M/901 | Require intended target kind, scope and applicable selection rule. It can remain unresolved. |
| Internal processing reference | Work correlation W2 or local traversal handle 901 | Reuse applicable operational reference contract. A handle may expire without the pump disappearing. |
| Relationship | A supplies maintenance data to application B for site North | Predicate, endpoints, direction, mandate and time where material. An interface address or pair of keys cannot assert this. |
| IU identity and Managed Revision | Versioned concept, U8 UUID, revision 3 | Use the exact existing InformationUnitReference for managed state. Neither native version 7 nor a digest substitutes. |

A qualified value is sufficient where equality, normalisation and lifetime rules are explicit. Preserve leading zeros unless the scheme says otherwise. Require distinct typed parameters or validated roles at dangerous substitutions such as “authorise revision” versus “find device”. Matching evidence is separate from representation equality. No universal identifier service follows.

**Challenge to D07.** The candidate requires 1..* identifiers for the same intended target. If a scanner reports M/901 and a stale asset label resolves to pump 72, putting both into that list asserts the co-reference still under investigation. Keep conflicting observations separate. A native display-only [FHIR Reference](https://hl7.org/fhir/R5/references.html) may still convey a reported participant. Preserve that qualified uncertainty if internally material. Admit a verified multi-key target only with evidence. A permitted tombstone may support a historical link but cannot prove present eligibility. Neither an unreachable directory nor a denied lookup proves nonexistence. An ApplicationInterface is a possible access route, never evidence of target identity.

## F9 · The candidate duty profile conflates the duty holder and the accountable party

**Material semantic gap.** The proposed profile names one accountable role or organisation per duty. Consider two arrangements with the same pump, accountable hospital, maintenance code, period and service. In one engineering performs the work. In the other an accredited vendor is obliged to perform it. Both can use the same booking desk. Without the obligation bearer or an explicit linked mandate the answers are identical even though the party in breach for failing to attend differs. Replacing hospital with vendor instead loses retained accountability. The following is a hypothetical contract variation, not a claim about legal liability.

| Approach | What it can answer | What the comparison exposes |
|---|---|---|
| ArchiMate Assignment | A role is allocated maintenance behaviour. It can express responsibility for performance. | Generic assignment alone cannot select the applicable pump, contractual scope and retained accountability. Per-pump behaviour with explicit terms could, at substantial duplication. |
| Serving | Maintenance service provides functionality to a consuming process. | A service outage does not end the mandate. Availability needs independent operational evidence. |
| Association | Relates otherwise unconnected concepts. | An unqualified edge cannot distinguish monitors from maintainers. A mandatory, queryable profile can express a binary duty with scope and basis. |
| Specialisation | Defines a more specific kind of an existing concept or relationship within its rules. | “Calibration duty” can narrow a duty definition. “J covers K today” is a temporal fact, not a subtype. Specialisation alone adds no mandate evidence. |
| New Responsibility predicate | Can make mandatory scope and validation visible across APIs. | A new name with one undifferentiated party still fails the comparison. No demonstrated need for a new standard relationship. |
| Linked role, obligation and mandate facts | Separates the performer obligation from accountability and allows several appointments under one basis. | Justified when delegation, exceptions or separate histories must cite the same undertaking. Avoid independent lifecycle for every simple edge. |

**Smallest defensible choice.** Require an attributed duty with explicit capacity, holder, target, duty scope, authority or mandate, effective interval and evidence of when known. Use separately qualified facts for “must perform” and “remains accountable” when these differ. Link them to the same undertaking when correlation matters. A typed Association can carry this if the qualifiers survive validation, query and exchange. If a delegation must identify one of two otherwise identical mandates, require an addressable mandate or assertion. A new Java superclass or ArchiMate relationship is unnecessary to prove that distinction. Confirm allowable endpoint pairs and any specialisation against C226 before claiming formal export.

### Pump 71 acceptance example

Assume these UTC facts for a variation of scenario C. The evidence owners below are illustrative. A mandate may impose different rules.

| Distinction | Evidence and scope | Inference to reject |
|---|---|---|
| Ownership | Asset register records hospital H as owner throughout June. | H must personally perform repairs. |
| Operation | Ward roster authorises an appointed operator for a shift and device class. | Patient association PA2 or proximity identifies the operator. |
| Monitoring | Telemetry desk covers alarms continuously. | Alarm receipt grants repair authority. |
| Maintenance | Engineering holds D4 for repairs. Vendor V covers calibration only during June under a separate mandate. | Overlap alone is contradictory. |
| Accountability | H's safety lead retains oversight under the mandate even when V acts. | The last technician accepting work becomes accountable for the programme. |
| Delegation | J receives W2 at 08:16. Confirmed transfer to K at 09:00 under D4 limits fulfilment authority. | Delegation rewrites D4 or changes Twin T7's referent. |
| Escalation | Duty manager covers unresolved faults under escalation definition v5. | The relationship starts a timer, pages someone or proves acceptance. |

At 08:30 J is the designated fulfiller. At 09:30 K is, if transfer was confirmed. If J's 08:55 report arrives at 09:40, it contributes to later knowledge of earlier work. It cannot appear in an as-known-at-09:30 answer or automatically displace K. A timeout alone leaves acceptance uncertain. Workflow reconciles outcomes and determines dispatch. Return to service requires its own decision. T7 and a telemetry Twin may share pump 71 without sharing a work context.

Allow concurrent repair and calibration. Two asserted exclusive repair mandates for the same interval require the governing precedence or conflict rule. Preserve both pending adjudication. Unknown end, explicit open end and confirmed expiry are different. Use half-open intervals for this example only. Preserve native inclusive Period precision.

**Historical control.** In scenario B, ask who held escalation at 13:00 on 10 June. With A's evidence available on 11 June the answer is ward lead. With the 12 June correction available by 13 June it is site manager from noon. The individual still needs roster evidence. A's change has no effect on B. If the correction was entered on 12 June but reached a separate hospital on 14 June, the hospital cannot claim it knew on 13 June. Name the observer, retain correction scope and evaluate present disclosure separately. These conclusions use AX-06, AX-15 and the accepted Twin capabilities identified in the report.
