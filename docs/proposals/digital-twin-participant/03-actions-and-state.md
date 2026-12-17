# C · Actions and operational state

[Review guide](README.md) · [Participant and responsibility](02-participant-model.md) · [Scenario validation](04-scenario-validation.md)

A **supported Action** is one kind of work a Participant offers to coordinate. **Admissibility** concerns a particular proposal now. **Execution** concerns a particular undertaking. For the same Bed, one proposed reservation can qualify, a second can conflict with an existing hold, and an earlier inspection can still be underway. Keep the three answers independently demonstrable.

## ConceptView

Use **ConceptView** for the operational reading of one concern for one subject within one scope. This is the proposed meaning of a dimension of `ParticipantState`. Several dimensions can coexist in the same [ParticipantView](02-participant-model.md#from-roles-to-accountable-work). They can disagree, change at different rates and concern different supporting entities. A change in one can invalidate conclusions in another.

```java
record ConceptView(Topic concept, Snapshot subject, Optional<Snapshot> scope,
                   List<Snapshot> intended, List<Snapshot> observed,
                   List<Snapshot> assessed, List<WorkRef> work,
                   List<Snapshot> assurance) {}
```

| Member | Type and count | What to read |
| --- | --- | --- |
| `concept` | `Topic` 1 | Named meaning of this dimension, mapped to the governed Information Concept and the relevant element, relationship, fields or assertions. Examples include occupancy of a care place and serviceability of an installed device. |
| `subject` | `Snapshot` 1 | The identifiable subject as represented in the selected information, often the root carrying the relevant BusinessElement. Verify the connection to the Participant's referent. The service, slot and installed Device can be different subjects. |
| `scope` | `Snapshot` 0..1 | Additional context qualifying the entire reading, e.g. this installation, stay or patient requirement set. Absence means the remit and subject suffice. Never collapse two patient-specific readings into general suitability. |
| `intended` | `List<Snapshot>` 0..* | Desired or required conditions, plans or applicable work expectations with their source, scope and horizon. Competing intentions can coexist. |
| `observed` | `List<Snapshot>` 0..* | Attributed information about what was observed or reported, including contrary reports and reported absence. A performance report alone need not say anything about the resulting condition. |
| `assessed` | `List<Snapshot>` 0..* | The applicable interpretation or competing assessments, with their evidence and limitations. Where a direct source is sufficient cite it. A fresh material conclusion needs its own attribution. |
| `work` | `List<WorkRef>` 0..* | Relevant Tasks or specific undertakings, including historical contributors, failures and continuing obligations. Their cited statements supply actual states and outcome references. |
| `assurance` | `List<Snapshot>` 0..* | Independent findings identified by evaluator, exact subject, criteria, time, evidence and scope. Distinguish positive, adverse and inconclusive findings. Absence supplies no assurance. |

The authorised reader resolves the cited information under the dimension's declared binding. For example, show *clean at 09:20 for installation I7, independently verified* beside *new refresh accepted, awaiting start*. The cleanliness value comes from a condition assessment. The activity label comes from the undertaking. If the only evidence said “cleaning finished”, show the resulting condition as unknown. A transient presentation can carry the permitted values. These references avoid a second store of editable facts. Group readings by the verified subject identity, concept and qualifying scope. A new source Snapshot may revise a reading of the same subject. A changed installation creates a different scope even under the same service.

### Choosing the source

* Start with the [Information Assertion][assertion] and its actual subject. A typed HCIM Element, its qualified relationship, or an existing BusinessObject such as an inspection finding may already carry the meaning. A BusinessElement is too broad to specify which fact or which occupant a condition concerns. Keep independently governed source information intact.
* A [DataConceptAspect][jaspect] is a useful coded assertion on an Element. It requires one `Coding meaning` with a code. Context and evidence are each 0..1 InternalReference. Effective Period, asserted and assessed OffsetDateTime are each optional. Repeated occurrences preserve qualification. The [four illustrative fulfilment aspects](../../candidate-composite-revision/04-aspects.md) can coexist across scopes. They supply neither a universal state vocabulary nor proof of permission, commencement or an assured result. Use typed information for complex values and multiple evidence items.
* The [Topic][topic] names the concept. Its binding identifies expected type, subject selection, code system and version, units where relevant, scope, source authority and interpretation. Apply governed transformations when crossing vocabularies. An unknown mapping or opaque payload warrants only the observations its contract actually supports.
* This is a purpose-specific Information View. [Mneme Context][context] supplies materialised information to a particular execution. Neither the Context nor a collection of views is a transaction across sources. Use common citations to show a single undertaking influencing cleanliness, location and readiness without duplicating that undertaking.

### Time and evidence

Ask **what applied**, **what was claimed**, **what was available to whom**, and **what the decision actually used**. Preserve these distinctions where material.

| Evidence | Interpretation |
| --- | --- |
| Observation or effective period | When the event occurred or the claim applied. Preserve [Period][jperiod] precision, offsets, open boundaries and source conventions. Use the applicable window rule for inclusion or overlap. Do not infer exact order from coarse dates. |
| Assertion, correction and assessment times | When the source said it, when it corrected an earlier statement, and when someone evaluated it. Retain the earlier statement and the correction relationship even for a retrospective change. |
| Work and information progression | Request, offer, acceptance, actual start, stop, effect, report, receipt, durable establishment and release may all differ. An expired expectation can call for escalation while its effect is still unknown. |
| Knowledge and reliance | For an as-known question, reconstruct availability to the specified observer through the cutoff. For actual reliance require the inputs, versions, rule, decision and actor recorded then. A later reconstruction with new rules is a new assessment. A present caller still needs current authority. |

Select the particular subject and binding before comparing the dates. Apply the declared source, currency, supersession and conflict rules. A new device, intervening use or retracted finding can invalidate a previously adequate answer. Do not sort by receipt, IU revision or Topic version to decide business truth. Missing chronology, withheld evidence or a retention gap can leave a conclusion unknown. No common event ledger or universal temporal superclass is needed.

## ActionDefinition

Use a Participant profile of [TaskDefinition / ActionableTaskArchetype][arch]. The record below expresses the relevant parts of **one** definition. There is no second archetype to keep synchronised, or assumption of a released Java Task superclass. Reference the definition from each supporting Participant. An action can expose a goal whose realisation involves several Functions, a collective Interaction and more than one Behaviour. Leave those business and runtime structures intact.

```java
record ActionDefinition(Topic name, String objective, Optional<Snapshot> parameters,
                        List<Exclusion> exclusions, List<Predecessor> predecessors,
                        List<Condition> preconditions, List<Condition> postconditions,
                        List<Topic> requiredDuties, Snapshot fulfilment,
                        List<Snapshot> assurance) {}

record Exclusion(Topic other, Topic overlap) {}
record Predecessor(Topic action, Topic completion) {}
record Condition(Topic concept, Topic test) {}
```

| Definition member | Type and count | Contract |
| --- | --- | --- |
| `name` | `Topic` 1 | Stable qualified action kind, scoped to the domain. A display label is for people. The exact released definition establishes the applicable meaning. |
| `objective` | `String` 1 | Concise, non-empty statement of the intended result and limit, suitable for discovery. It carries no executable instructions. |
| `parameters` | `Snapshot` 0..1 | Exact input profile specifying types, required values, cardinality, terminology, units, correlations and validation. Absent declares no action-specific parameters. Common work context still applies. |
| `exclusions` | `List<Exclusion>` 0..* | Disallowed overlaps with other work, including the same action kind when appropriate. |
| `predecessors` | `List<Predecessor>` 0..* | Mandatory earlier performances for this request, each with a qualifying evidence rule. |
| `preconditions` | `List<Condition>` 0..* | Conditions on information, operational state or prior findings required at admission and specified later decision points. |
| `postconditions` | `List<Condition>` 0..* | Resulting state or outputs to demonstrate, when and with which proof. An observation-only action can require a report without changing the entity. |
| `requiredDuties` | `List<Topic>` 0..* | Applicable duty kinds from B. The release specifies holder rules, scope, minimum coverage, independence and when each must be met. No concrete assignee in the reusable definition. |
| `fulfilment` | `Snapshot` 1 | Governed fulfilment terms for this work. Cite eligible realisations, Context needs, consumed and produced information, Task controls, effect boundaries, completion criteria, deadlines and exceptional handling as applicable. Binding to existing Praxis and Behaviour arrangements is checked before offering work. |
| `assurance` | `List<Snapshot>` 0..* | Additional domain assurance requirements, with subjects, criteria, independence, evidence and timing. Separate a mandatory condition of reliance from retrospective review. An empty list cannot waive platform assurance. |

The three small value types give a designer different instructions.

| Value and members, each `Topic` 1 | Meaning of both fields |
| --- | --- |
| `Exclusion(other, overlap)` | `other` identifies a competing action kind. `overlap` identifies the test for shared subject or capacity, effective interval and conflicting phases. Compare reservations by slot and interval, maintenance by installed Device, substitution by duty. Consider pending claims and indeterminate effects where they could still exclude. |
| `Predecessor(action, completion)` | `action` identifies the required earlier kind. `completion` specifies which occurrence qualifies, including actor or resource, scope, correlation, required result, currency and order. A dispatch or generic state observation cannot prove that performance. |
| `Condition(concept, test)` | `concept` selects the concern. `test` names the exact criterion binding the subject and scope, argument use, evidence standard, validity and point of application. A satisfied current condition can come from any source that rule accepts. |

### What a release must explain

Every rule name resolves through the exact `fulfilment` terms to human-readable meaning and typed evidence requirements. Include who owns the rule, its applicability, relevant phase, required evidence, handling of uncertainty and permitted reason or next step. A repeated use with different semantics needs a distinguishable criterion. List order implies no execution order. All applicable requirements at the decision point must hold. If several ways to satisfy a requirement are valid, specify them in that criterion. The responsible Behaviour or existing authority evaluates it. Calliope supplies neither executable expressions nor a rule interpreter. Reject ambiguities, unbound criteria, contradictory requirements and cycles of mandatory prior performance without a valid starting case. Check that the objective has verifiable completion criteria even if there is no entity postcondition.

### Naming and versions

For example, `domain=Bed.action=MakeSuitableFor` is an illustrative qualified name. Display it as *Make suitable for*. No personal information goes in the name. [Topic.java][jtopic] compares ordered, case-sensitive qualifier/value paths. Equality, hashing and natural order ignore entry versions. Preserve versions, including absence, and compare complete `getEntries()` for exact bindings. An architecture element ID needs an explicit correspondence. Use at most one release per name path in a given catalogue. Reject duplicates before indexing. A `Map<Topic, …>` derived for lookup cannot safely carry two releases of that path. Pin the selected definition by Snapshot. A historical predecessor or overlap under an older release requires an explicit compatibility decision. An unrecognised version cannot silently satisfy a check.

### Parameterised work

```java
record SuitabilityRequest(Snapshot patientContext, Snapshot requirements,
                          Period window) {}
```

This example input to `MakeSuitableFor` has three required values. `patientContext` identifies the authorised case to which the requirements apply, using only the necessary information. `requirements` cites the exact competent statement of needs, including scope and validity. `window` is the requested interval of use with sufficient precision for this decision. Validate that all three agree and apply to the destination service. A second case or time can yield a different determination for the same installation. A revised requirement calls for fresh evaluation. The operational decision concerns whether the stated needs can be met. The competent authority retains the underlying clinical judgement.

For example, a particular release can require the following.

* `Condition(Cleanliness, AcceptedForThisUse)` can be met by a still-valid assured finding on this installation. A prior `Clean` may have established that condition. A further cleaning order is unnecessary solely to meet this test.
* `Predecessor(Inspect, PassedAfterLastMaintenance)` requires evidence identifying the qualifying inspection, its successful result and the relevant maintenance and installation. A general “serviceable” label cannot establish the required process. Where this rule applies, even a favourable condition assessment leaves that requirement intact.
* `Exclusion(Move, SameInstallationDuringSetup)` prevents relying on the old installation while it is being moved. Check actions in both directions. A declared conflict on either side blocks the overlapping pair. Check both releases even across Twins. A Device move and a Bed move with distinct Topics require explicit coverage or a verified correspondence. Shared display names cannot supply it. Where other users can act outside the catalogue, require evidence from the common resource authority.

These are example site rules. They establish no clinical or infection-control policy.

## ActionAssessment

Replace `actionEnvelope` with a **request-specific assessment**. Ask whether the Participant can take responsibility for the specified work in this context now, subject to fresh authority and actual acceptance. An affirmative answer at intake can still leave checks due before physical commencement, commitment, release or subsequent reliance. The definition must disclose those stages.

```java
enum Admissibility { ADMISSIBLE, BLOCKED, UNDETERMINED }
enum Verdict { MET, UNMET, UNKNOWN }

record Check(Topic criterion, Verdict verdict,
             List<Snapshot> evidence, List<WorkRef> work) {}

record ActionAssessment(Snapshot definition, Optional<Snapshot> arguments,
                        Admissibility result, List<Check> checks) {}
```

| Value member | Type and count | Contract |
| --- | --- | --- |
| `ActionAssessment.definition` | `Snapshot` 1 | Exact supported definition assessed for this ParticipantView. An unsupported name has no applicable definition. Distinguish it from temporary blockage when disclosure permits. |
| `arguments` | `Snapshot` 0..1 | Exact proposed inputs, usually selected from existing request information. Absence on a parameterised proposal cannot substantiate readiness. Keep proposals separate from accepted Tasks. A parameterless request still has a verified initiating context. |
| `result` | `Admissibility` 1 | Derived operational conclusion for that question alone. The parent view supplies binding, purpose and times. Carry the applicable verified request context in the decision evidence. |
| `checks` | `List<Check>` 0..* | Permitted explanations of the checks actually made. Withholding a reason may also require withholding the result. |
| `Check.criterion` | `Topic` 1 | The applicable release or common requirement, e.g. valid remit, coverage, or no overlap. Express exclusions positively as “clear of conflict” for evaluation. |
| `verdict` | `Verdict` 1 | `MET` has sufficient affirmative support, `UNMET` a demonstrated failure and `UNKNOWN` inadequate basis. The evidence distinguishes causes such as a disputed match or unavailable source. |
| `evidence` and `work` | `List<Snapshot>` and `List<WorkRef>` each 0..* | Permitted supporting facts and the particular preceding or competing work. Preserve exact decision inputs at the responsible boundary even when they cannot be disclosed here. |

The view binds the assessment to one verified context of invocation. Keep the actual initiating and acting parties, affected subjects, purpose, interval and any relevant delegations with the assessment basis, even if the authorised response omits them. A change of caller, patient, authority, requested time or material input requires a fresh question. For design exploration a reader can inspect a definition without establishing work or a separate IU per hypothetical value. A positive operational assertion needs the fixed input evidence above.

### How to reach an answer

1. **Identify the question.** Authorise discovery and assessment. Verify the binding, request context, release, arguments, relevant capacity, active operational route and authority of the sources. A disabled route may block intake even if the state tests pass. An as-of answer cannot admit present work.
2. **Establish the required checks.** Determine applicability under the bound rules. Include the remit, valid inputs, duty coverage due now, conflicts, predecessors, conditions and any assurance needed now. Look beyond the view to authorised evidence of relevant obligations and other resource users. A filtered list, inaccessible dependency or gap in coverage cannot prove absence of conflict. Uncertain applicability is itself unknown.
3. **Conclude before disclosure.** A demonstrated unmet applicable requirement gives `BLOCKED`. Otherwise missing, contradictory, stale or insufficient evidence gives `UNDETERMINED`. Only affirmative evidence for the complete required set gives `ADMISSIBLE`. The binding and input checks always apply. Never recompute a positive from an empty or redacted list. These values describe domain readiness. They are separate from Themis decisions and the common operation Outcome.
4. **At the effect, check again.** Revalidate the applicable definition, actual authority, arguments, binding, state, required precedents, resource claims, duties and time. A material change reopens the affected decision. Require the resource authority to establish an exclusive claim or conditional change against the basis it checked. For example, competing reservations require one authoritative decision on the slot and interval. Two unconditional writes could still conflict even after fresh reads. If exclusivity cannot be established, withhold the contested effect and reconcile.
5. **Test the expected result.** Verify the applicable postconditions, exact outputs, Task resolution and any independent evidence required for the next use. Distinguish a known shortfall from an unconfirmed effect. Keep outstanding review, escalation or recovery visible. No auto-dispatch, retry, compensation, lock or durable authorisation follows from this reading.

A designer can filter disclosed assessments for `ADMISSIBLE` to answer “what can I ask for now?” only for the proposals supplied. There is no complete list of all possible parameter values. Conventional tooling or an AI assistant can read the same released objective, typed inputs, requirements, conflicts, outcomes, permitted evidence and reason meanings. Use these to propose a Praxis, spot incompatible intentions, request missing evidence and plan failure paths. Require human and governed design review as applicable. The runtime makes fresh decisions under its own authority. No agent gains a new path to execution.

## Work, results and correlation

Use [Task][task] for one contextual obligation **W** and [TaskFulfillment][ft] for each undertaking **F**. W and F are shorthand in these papers. The [authoring praxis][author] distinguishes the business meanings of Work Order (human doing), To Do (human review, update or approval) and Task (synthetic). The shared information family can describe all three.

| At this boundary | Retain enough governed evidence to establish |
| --- | --- |
| Establish W | One Task identity and governing Participant release for the offered Action, original intent, exact definition and inputs, relevant subjects, authorities, correlation, controls, responsibility, obligations, deadlines and the assessment actually relied on. Interacting Participants can reference the same W. Issue distinct work when they make distinct commitments. |
| Undertake W | W can have **0..*** F. Each F belongs to **1** W. Identify the offer, accepted terms, actual assignee, scope, checkpoints, timing, performer, output and disposition separately. Keep prior terms on replacement. [Recoverable work precedes an acceptance acknowledgement][commit]. [Execution commencement][start] requires accepted work, full contextualisation, loading and the governed start checkpoint. Require competent evidence for actual physical activity as well. |
| Progress over time | Preserve correlation across [outgoing and incoming activity][effector], [deferred work][real], reports, revisions, escalation and restarts. An extra attempt of the same accepted undertaking keeps F and adds attempt evidence. A new undertaking, e.g. an accepted substitute, has its own F. Redelivery refers to the original obligation. Changed intent can require a successor W. Resolve ambiguous duplicates before repeating an effect. |
| Resolve W | Apply its three controls below. [TaskOutcome][outcome] is the governed resolution of W, references **0..*** participating F, contains completion metadata and represents Task outputs. No recursive outcome tree. Preserve explicit rules for opaque outputs. Outcome identity, mandatory presence, detailed lifecycle, qualification rules and ReportedTask retain their reservations. |
| Establish reliance | A successful Ergon, completed F, resolved W, durable IU, changed physical condition and independent finding answer different questions. Keep evidence of each required stage. The [operation Outcome][result] is `Success`, `Failure` or `Indeterminate` with governed reason for a specified operation. A timeout alone can leave the effect indeterminate. |

| Independent control on W | Meaning |
| --- | --- |
| `ExecutionConcurrency = [1..x]` | How many of this Task's undertakings may run together. Zero may actually exist or run. This limit cannot settle conflicts with other Tasks. |
| `OutcomeConcurrency.Mode` | `FirstToFinish` selects a qualifying finisher, `AssignedToFinish` a designated F, `Aggregate` multiple applicable F. Selection alone neither cancels others nor establishes success. |
| `Outcome.OutputRules.Mode` | `Direct` uses an applicable output, `Collection` preserves a collection, `Derived` requires an explicit derivation rule. Participation and output formation are separate choices. |

Record the applicable [Pragma][jpragma] UUID, concept, originating component and exact input IU reference, the targeted Pragmatosis where established, and actual execution and Journey evidence. Use existing identities directly when they demonstrably denote the required work. Preserve their correspondence otherwise. One request can involve several originating Pragmas, attempts and asynchronous reports. A transport ID, an input IU and an Ergon return cannot select the business undertaking by themselves. [A explains the reserved correspondences](01-architectural-assessment.md#conflicts-that-affect-the-design).

## Behaviour and recovery

The definition says what qualifies. Existing execution services realise the work.

1. A designer uses [Praxis][praxis] to specify intended results, required Context, progression and exception handling. Energeia governs the definition and Journey. [Ponos][ponos] governs execution. A Participant contract describes which offered outcome to request. It does not prescribe a one-to-one mapping between Action, Praxis, queue input or Ergo.
2. Apply the [DigitalTwin][twin] specialisation. One queue includes Stimulus and Effector. Process at most one queued input at a time. Determine interest and create an identifiable BehaviourStimulus or BehaviourEffector per interested Behaviour. Their analogy to W and F establishes no identity equivalence. Execute interested [Behaviours][behaviour] sequentially. A configured developer sequence is stable for the input. With no configuration the order is unspecified. Never rely on incidental order to prove a prerequisite.
3. Each Behaviour has a Praxis with a Pathway of exactly one Ergo. On the normal path, load fresh Context through Mneme after the previous Behaviour completes and saves. Produce authorised outputs through existing facilities. Same-Twin inputs rejoin the queue. A long external undertaking can continue while the Twin handles [unrelated work][parallel]. No Ergon waits on a thread for the life of the obligation.
4. Distinguish a [report][reconcile] from an established effect. In [qualified G03][g03] H06 accounts for output establishment, H07 for the Ergon execution, H08 for filtering, H09 for release, H10 for originating work and H11 for durable routing acceptance. Preserve uncertainty across these boundaries. Reconstruct from verified durable work and Context under governed recovery. Do not resume an abandoned Ergon stack, release dependent work on an uncertain save or redo a possibly completed effect blindly.

| Twin failure disposition | Consequence |
| --- | --- |
| `ContinueBehaviourOnFailure` | Contain the failure to this execution. The Behaviour remains active. Other interested Behaviours and the queue can proceed. No failed prerequisite becomes true. |
| `StopBehaviourOnFailure` | Stop the failing Behaviour immediately. Allow the remaining interested Behaviours to complete the current input, then halt the Twin. |
| `StopDigitalTwinOnFailure` | Halt immediately. Remaining current-input and subsequent queued processing cannot proceed. |

A stopped Twin retains pending inputs. Resume requires the authorised Administrative Function and Ergon through the established interaction path. No automatic restart, chat command or inferred retry. Recovery of a stopped Behaviour and detailed treatment of an uncertain save remain with the framework owners. A business refusal or adverse outcome need not be a Behaviour failure.

## Authority at every use

* **Themis** applies to discovery, reading evidence, assessing, invoking, changing and forwarding as applicable. Enforce ACCESS, CHANGE and FORWARD at the respective providers against the actual operation, verified IU and revision, SecurityMetadata and trusted context. [1.1.29 DR-1, DR-2 and DR-6][h29] require one active Role per Passport. Every member of a non-empty request must pass. A complete item needs one qualifying concern covering all required Topics and a complete privilege. Never assemble permission from fragments. R1/R2 universal temporal and location policy bounds leave operational validity, work scope, currency and professional privilege checks intact.
* **Delegation** follows [G01][g01]. Ergon.Process uses its own Role. Propagate only the calling agent's ID for identity delegation. Themis resolves applicable Passports for the processing and required delegated identities. Either eligible source may supply a complete grant under its own constraints. Preserve originating and acting attribution. A caller's credentials, role string or duty assignment cannot be passed as a grant. PEP.In prevents unauthorised processing. PEP.Out withholds unauthorised release. Distinguish unavailable determination from denial and withhold the affected operation in both cases.
* **Assurance and evidence** remain independent. Preserve actual subjects, rule versions, exact inputs, actors, attempts, outcomes and timing. Use [Dokimasia][dok] for provenance management and applicable independent assessment, including Praxis versus Journey. Return findings to the competent decision maker. The evaluator neither remediates the subject nor certifies clinical adequacy by doing so. [Kleio][kleio] owns authoritative audit. Missing mandatory capture blocks affected progression while preserving confirmed facts. Never use a projected view, a log, or the absence of an objection as independent evidence.

[assertion]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-object/f3bd4181bb394db8a505705b03972cea.md
[jaspect]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/DataConceptAspect.java
[topic]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/9e2ffa9b4a1d4422a33c2a4bbcfc86ef.md
[context]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/76ded4866bf443dabc0849d68b215690.md
[jperiod]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/datatypes/Period.java
[arch]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/1d6d4c3a2df440be94262855fa6564eb.md
[jtopic]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/naming/Topic.java
[task]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/c43139289cb649b4836521a96a51604c.md
[ft]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/30f4deffcd694f07bf54b2b192695d4f.md
[author]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/governance/architecture-authoring-praxis.md
[commit]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/feature/5ca0860d5f12444d893d7c98882b78d1.md
[start]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/feature/5148d7addc1f4c87a5dfcfa821fbc352.md
[effector]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/b6b30bc58b634f618a105983661afac1.md
[real]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/f578880fde1e4c8cb49141cfec70a3df.md
[outcome]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/08d8ee19a30f418f9d5bc497ced0d1ef.md
[result]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/6d43c35381a9438f9101cf1d8b530b19.md
[jpragma]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/workflow/entity/Pragma.java
[praxis]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/0f961462340348b290fd844357d54d67.md
[ponos]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/application-component/b521762c1ea444b48cd5f66be3752d30.md
[twin]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/application-component/3f64d339648246e99e8866c8089f8960.md
[behaviour]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/application-component/a26f06d66bec4981b266e202c46a9afb.md
[parallel]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/12f80565aaae4c13ac25c4226be077e6.md
[reconcile]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/44508f911d7a4941a98e134aba4c78f0.md
[g03]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/design/offline-design/DRP-Harmonia-Processing-Framework-and-Checkpoints.Final.001.md
[h29]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/design/register/1.1.29/hcrl-1.1.29-001.complete.md
[g01]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/design/offline-design/DRP-Ergon-Authorisation-and-Identity-Delegation.Final.001.md
[dok]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/application-component/d739c75dffe2453081735710b285f03b.md
[kleio]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/application-component/fefda110e2274884ad58906733606efd.md
