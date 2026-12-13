# Relationship model

[Candidate architecture](hcim-candidate-architecture.md) · Extends the [ArchiMate assessment](hcim-archimate.md) · R2, R6–9, AX-06/14/15/18

## Assertion contract

A Relationship is an Assertion and thus an Element. Example proposition “Engineering has maintenance duty for pump 71 on behalf of hospital A”. Separate who says so, who has the duty and who performs today's repair.

| Part | Candidate rule |
|---|---|
| Definition | Exactly one released predicate defining direction, allowed ordered type pairs, endpoint roles, context, cardinality, symmetry and temporal rules. A named domain association may have no lossless ArchiMate projection. |
| Identity | Addressable arrangement key scoped by governing authority when continuity matters. Each attributable statement has its own source-scoped assertion key or immutable source path. Parallel claims can share endpoints. Retain native versions and explicit corrects, replaces or retracts links. |
| Ends | Exactly two Endpoint values with Reference, role, applicable type constraint and selector (subject, as of domain time, exact native version). A symmetric pair has no directional inference. A required but missing end fails the binary shape. Keep incomplete native evidence separately. |
| Context | Named scope such as organisation, role appointment, service, site, shift or agreement. Use a separately identifiable participation or allocation for genuinely multi-party facts. Link each participant with its role, without implying all pairwise combinations. |
| Time | Effective period plus assertion time, recorded evidence and correction history. Require a known effective basis for current-duty claims. Preserve precision, offset, source inclusivity and unknown bounds. |
| Attribution | Asserting authority, author/agent where known, evidence references, source version and qualifications. Distinguish delegated mandate, direct attestation, derived match and sensor inference. Preserve each contributor. |
| Historical binding | Retain the identifiers and their scopes as used then, selected version and resolution evidence. For binary content record logical version and corresponding binary version or standing (VersionAssociationTraceable). Cite exact IU references separately where managed. |

## Predicate matrix

Representative permitted **HCIM** profiles below intentionally restrict usage. A broader pair needs a governed definition. Verify an actual ArchiMate export separately under chapter 5 and Appendix B. No automatic transitive inference, reverse assertion or deletion.

| Kind | Direction and permitted example | Meaning and limit |
|---|---|---|
| Composition | Whole → integral part, equipment → dedicated assembly | Strong part-of. Check exclusivity in scope and reject cycles. Retain historical parts independently. |
| Aggregation | Whole → member, team → participating actor | Weak grouping permits sharing. Duty and ownership require separate evidence. |
| Assignment | Actor → role, role → performed behavior | Allocation of capacity or performance. A planned assignment cannot prove execution. |
| Realization | Implementer → more abstract result, application function → application service | Require explicit contribution. Implementation does not confer semantic equality. |
| Serving | Provider behavior → consumer, application service → business process | Functionality offered for use. Separate availability, actual call and duty. |
| Access | Active structure or behavior → passive object, process → report | Qualify read, write, both or unspecified. Keep semantic endpoints independent of read arrow notation. No permission granted. |
| Influence | Influencer → motivation element, assessment → goal | Preserve stated sign, strength and basis. No proof of causation. |
| Association | Related concepts, directed or undirected by definition, person → organisation for membership | Require role labels for domain use. Preserve direction or symmetry. Allow a claim about a relationship via its scoped key. |
| Triggering | Behavior/event → behavior/event, fault event → assessment process | Temporal or causal dependency as declared. No workflow dispatch. |
| Flow | Producer → receiver, application process → application process | Qualify transferred item and direction. Delivery evidence separate. |
| Specialization | Specific → general compatible concept of same family | Definition-level refinement. Reject cycles. No instance-of, Java inheritance or reference substitution inferred. |
| AND Junction | One incoming and multiple outgoing legs or converse | All grouped legs apply together. Preserve grouping. No invented ordering or synchronisation engine. |
| OR Junction | Same split/join form | One or more alternatives. Never assume XOR or silently choose a branch. |

Junction is a graph-local connector with local key and mode. Legs share relationship kind and compatible orientation. Check each expanded source/target possibility, reject mixed predicates and retain the expression even if flattened for search. For example an AND split from release to notify and archive differs from two independent hints. Do not issue a business identifier for a diagram point. A connector cannot satisfy a required practitioner endpoint.

## Validation and change

1. Validate shape, released predicate, qualifications, direction and interval consistency. A known contradiction such as a location in a practitioner-only role is **INVALID**, even if the other end is offline.
2. Under authorised resolution check identifier scopes, type, applicable version, authority, cardinalities and historical evidence. Missing rules, inaccessible evidence, ambiguous matching, unknown time needed for the query or an unavailable target give **UNRESOLVED** absent a proven violation. Keep internal reasons including denial separate and limit disclosure. A confirmed prohibited target is **INVALID**. Absence from a local cache proves nothing.
3. **VALID** requires affirmative satisfaction for the stated profile, evidence horizon and purpose. A governed endpoint must resolve to an existing identity or permitted explicit tombstone (RelationshipEndpointsVerified). A tombstone can attest past identity without permitting current use. External assertions can remain unverified evidence. Never advertise them as verified governed links. Re-evaluate when information changes. Validation neither adjudicates conflicting truth nor authorises use.

Use half-open intervals for new duty schedules with explicit time zone. Preserve native inclusive periods without subtracting arbitrary ticks. At effective time t and knowledge cutoff k select authorised statements available by k, apply only attributable corrections known by k to their specified scope, then evaluate t using applicable identifier and definition versions. Keep conflicting branches and mark uncertainty. Never use the latest directory entry to rewrite history. A corrected typo can retain arrangement identity. Reassignment to a different accountable role ends the old arrangement and starts a linked successor. A change of on-call individual within a role changes its roster link only. Retain evidence of who authorised change and when (RelationshipChangeGoverned, HistoricalAssociationInterpretability).

## Responsibility experiment — unapproved

Assignment of Role to MaintenanceFunction plus Serving from MaintenanceService to a process explains capacity and availability. Neither singles out which pump, duty interval or escalation scope is covered. A bare Association loses queryable duty meaning. Recommend a **typed directed Association profile** with mandatory duty code, accountable role or organisation, asset, mandate, scope and time. Allow optional service and versioned workflow definition references. Promote to a distinct HCIM predicate family only if shared constraints such as mandatory cover, delegation chains and conflict adjudication cannot be enforced by profiles. Never export a new ArchiMate standard type.

| Duty on pump 71 | Responsible role | Available service and definition reference |
|---|---|---|
| Operation | Ward operator | Device operation support, setup v2 |
| Monitoring | Telemetry desk | Alert review, surveillance v3 |
| Maintenance | Biomedical engineer | Repair booking, maintenance v4 |
| Fault response | On-call technician | Incident intake, triage v2 |
| Reporting | Safety officer | Event reporting, report v1 |
| Escalation | Duty manager | Escalation desk, escalation v5 |

Each row needs its own mandate even if the same incumbent fills several roles. An organisation assigns a practitioner to a role through an effective appointment and roster. Catalogue facts describe service exposure through interfaces. Workflow selects an eligible fulfiller, handles delegation, checks acceptance and records outcomes outside these links. Lack of service availability does not cancel the duty. No ownership, physical containment or privilege follows.
