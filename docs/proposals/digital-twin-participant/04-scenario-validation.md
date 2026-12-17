# D · Scenario validation

[Review guide](README.md) · [Action contract](03-actions-and-state.md) · [Decisions](05-decisions.md)

These are worked examples of the proposed [Participant model](02-participant-model.md). They use fictitious parties, local requirements and evidence, with no claim of clinical policy or deployed behaviour. Each example states what a designer can reasonably infer and what the model cannot establish by itself.

In the sketches, `@D7` abbreviates a fixed Snapshot such as `(domain=Fixture.concept=Device, 71000000-0000-4000-8000-000000000007, 3)`. Every `@` alias expands to its own full Topic, UUID and positive managed revision. Different content has a different IU UUID. A short action, test or duty name denotes a qualified Topic. `B12`, `W20` and `F1` stand for issuer-scoped Identifiers. `W21/F1@Start21` expands to `WorkRef(W21, F1, @Start21)`. Omitting `/F1` cites W alone. `–` means an absent optional value. Times use 15 December 2026 at +11:00 unless stated. Intervals in the examples have explicitly governed bounds. The notation illustrates objects and facts, without specifying a wire format.

## Bed

### Identify the right resource

```text
@S12     HCIM HealthcareService, site N, bed service position 12
         has care place @Bay12 at Location @L12, supported by Device @D7 via @I7
@Bay12   CarePlace specification of this bed slot
@L12     Ward North, room 3, slot 12
@I7      DeviceAssociation, @D7 installed for @S12 at @L12 from 07:10
@R12     site N's decision for B12 to coordinate position 12, mandate @SiteDuty
@B       BedParticipant(emptyDigest, B12, @S12, @R12,
           [@Clean, @Refresh, @Move, @Fit, @Reserve, @Release,
            @Prepare, @Inspect, @Maintain])
```

The passive HealthcareService carries or cites the relevant qualified links. [Location][location] identifies the bay. [CarePlace][place] describes what it was built to support. [Device][device] identifies the asset. [DeviceAssociation][link] supplies the time-qualified installation. Verify these and the [provider map][mappingservice] independently of occupancy, ward staffing or current suitability.

Here the **service position** endures through equipment replacement. An installation elsewhere can involve the same Device under a different Bed. Where many places share one service record, the remit needs an authoritative, independently distinguishable position within it. If the service record and binding can select only a pool, the proposal cannot safely reserve one Bed. Require better evidence from the service authority. Never pick the first listed Device.

### What the catalogue tells a designer

Use [Maintain Operational Bed State][bed], [Manage Bed Turnover Progression][turnover], the [Bed Turnover Lifecycle Service][bedservice] and [operational dispatch][dispatch]. The following nine *candidate* entries describe local uses. Checks apply to the relevant case, resource, phase and interval. Shared rules for valid mandate, qualified duty holders, current evidence and release continue to apply.

| Offered Action and input | Representative admission and conflict rules | Expected result and evidence |
| --- | --- | --- |
| `Clean` (installation, turnover, work specification) | Confirm vacancy and release to environmental services. Exclude overlapping Move, Maintain, Refresh or duplicate physical cleaning. | Work Order and attributable report. Obtain the required verification before crediting the clean condition. |
| `Refresh` (scope, reason) | Require the specified limited intervention to be appropriate and access safe. Exclude overlapping Clean or Move. | Evidence of the specified replenishment or reset. It cannot discharge a separately required terminal clean. |
| `Move` (device, source and target) | This offer moves equipment. Verify vacancy, release, authority and destination capacity. Exclude active setup, maintenance and conflicting claims at both ends. | Record removal and verified new installation separately. Reassess affected claims even after partial movement. |
| `MakeSuitableFor` (case, requirements, window) | Require applicable clean evidence and the qualifying inspection below. Exclude Move or Maintain on this installation during setup. | Attributed configuration and assessment against this case. Outstanding clinical questions go to the competent authority. |
| `Reserve` (case, interval, basis) | Require readiness for the requested use, available capacity within the offer and no competing claim. Recheck at the slot authority. | Confirmed time-bounded hold with holder, terms and expiry. It establishes neither occupancy nor ward acceptance. |
| `Release` (specific claim or stay, disposition) | Identify the exact held claim and empowered releaser, or require verified departure for an occupied stay. Exclude a second incompatible disposition of the same claim. | Relinquished hold or recorded vacancy, as requested. A vacated stay enters the applicable turnover process. |
| `Prepare` (case, requirements, window) | Accept a feasible preparation objective with an identified service, authorised requirements and coordination capacity. Exclude an incompatible preparation for that position and window. Missing achievable results can be the purpose of this work. | Verified readiness against the stated need, or explicit shortfall with residual work. No implicit hold. |
| `Inspect` (particular subject, reason, criteria) | Require access and a stable target. Exclude work that would invalidate this inspection while under way. | Attributed finding, including a possible adverse result. Inspection performance and passing the test are distinct. |
| `Maintain` (device, mandate) | Require equipment release and appropriate technical duty. Exclude occupancy, Move, setup and incompatible bookings. | Intervention report, any restrictions and inspection obligation. A report by itself cannot return the device to service. |

**A concrete release** uses the following objects. Here `@FitTerms` binds the named tests, qualification rules, applicable Behaviour arrangement and an example Task policy of `[1..1]`, `AssignedToFinish`, `Direct`. The post-maintenance rule applies when that installation has a maintenance event requiring inspection.

```text
@Fit = ActionDefinition(MakeSuitableFor,
    "Establish the specified setup for the indicated use", @SuitabilityInputs,
    [Exclusion(Move, SameInstallationDuringSetup),
     Exclusion(Maintain, SameInstallationDuringSetup)],
    [Predecessor(Inspect, PassedAfterLastMaintenance)],
    [Condition(Cleanliness, AcceptedForThisUse),
     Condition(Occupancy, VacantForSetup),
     Condition(Capability, CanMeetRequirements)],
    [Condition(Suitability, SetupVerifiedAgainstRequest)],
    [Coordinate, Configure, IndependentlyAssess], @FitTerms, [@SetupCriteria])

@A = SuitabilityRequest(@CaseA, @NeedsA, 10:00–11:00)
@Breq = SuitabilityRequest(@CaseB, @NeedsB, 10:00–11:00)
```

`@NeedsA` is an authorised statement of the required setup. `@NeedsB` requires a capability absent from the confirmed care-place specification. The second request cannot inherit A's suitability. The requirement author retains clinical authority.

### What the designer can inspect

The two releases below use the same input profile. `Prepare` accepts the objective of bringing about readiness. `MakeSuitableFor` undertakes the narrower setup once its prerequisites hold. The difference is visible before either request is sent.

```text
@Prepare = ActionDefinition(Prepare,
    "Establish and evidence readiness for the specified use", @SuitabilityInputs,
    [Exclusion(Prepare, IncompatibleUseOfPosition)], [],
    [Condition(Capability, CanMeetRequirements)],
    [Condition(Readiness, ReadyForThisUse)],
    [AccountForService, Coordinate], @PrepareTerms, [@ReadinessCriteria])
```

These excerpts are part of the cited terms. Each row binds a stable criterion to an explanation and a typed evidential test. The caller can discover the needed evidence and respond to a failed check. The Bed's Behaviour retains the detailed site rules.

| Published criterion | Subject, stage and required proof | What a designer can do |
| --- | --- | --- |
| `CanMeetRequirements` | At intake compare the authorised requirement set and requested interval with the position's capabilities and permissible setup. Preserve the capability source and requirement versions. | Select another service if an essential capability is absent. Seek clarification if the requirement is ambiguous. |
| `PassedAfterLastMaintenance` | Before setup, the equipment authority must attest a passing Inspect result for this Device and installation, performed after the latest applicable maintenance. Require the cited undertaking, qualifying result and event order. Recheck if that basis changes. | Request preparation or await inspection. A passing report for another installation cannot unblock setup. |
| `AcceptedForThisUse` | At setup and before readiness, require the applicable turnover verification and independent finding under this site's terms. An intervening use, change of equipment or changed requirement triggers reassessment. | Reuse adequate findings. Let the Bed determine whether new work is required. |
| `ReadyForThisUse` | At completion require the current binding, turnover evidence, suitable setup against the supplied need, required independent findings and clearance of relevant restrictions. The output identifies the case, position, installation, evidence and limits of reliance. | Use that result as an input to a fresh reservation assessment. A different case requires its own answer. |

### Follow one request

The [Bed Turnover Process][process] distinguishes **Bed Vacated → Cleaning Dispatched → Sanitisation In-Progress → Terminal Cleaning Verified → Bed Ready / Available → Bed Allocated / Occupied**. This example expands the middle of that sequence. The installation and the cleaning verification must both remain applicable.

| Time | Evidence and implications |
| --- | --- |
| 07:00–07:55 | Previous stay confirmed vacated. I7 installed at 07:10. Maintenance W18 ends at 07:55 and establishes a required equipment inspection. A general “serviceable” label predates that intervention. |
| 08:00–08:30 | W19 Clean dispatched, accepted and actually performed under F1 from 08:06 to 08:25. The worker reports completion. A ward supervisor verifies terminal cleaning at 08:29. A separate eligible evaluator establishes `@CleanFinding` for the example's assurance need at 08:30. Neither finding satisfies the equipment inspection. |
| 08:32–08:34 | A designer requests `Prepare(@A)`. Bed Manager can coordinate. W20 is durably accepted and waits for evidence. The original terms retain who is accountable while waiting. An independently assigned inspection warrants W21. F1 of W21 is executing. The equipment authority confirms the mandatory inspection remains outstanding. |
| 08:40 | F1 of W21 completes. The participating output and W21 resolution establish the required pass for D7 under I7 after W18. Reassess `MakeSuitableFor`. A qualifies. B is blocked by `CanMeetRequirements`. No intervening invalidation calls for another Clean. |
| 08:42–08:48 | The authorised setup W22 for A is accepted, performed and reported. Verify its output against `@NeedsA`. Independent finding `@FitFinding` and the readiness decision support W20's result. Notify allocation staff through the existing turnover exposure. The [availability query][query], a hold, placement and [ward capacity decision][ward] remain separate. |

At 08:34 a permitted **partial** view could contain these values. `@Start21` attests the particular accepted undertaking and its observed start. All citations of W21 below concern that single inspection.

```text
ParticipantView(@B, SiteDesk, TransferPreparation, 08:34, 08:34, 08:34,
  roleAssignments = [],
  responsibilities = [
    Responsibility(AccountForService, @Site, @SiteDuty, SiteTerm, –),
    Responsibility(Coordinate, @Manager, @Dispatch20, Shift, W20@Waiting20),
    Responsibility(InspectEquipment, @Tech, @Accepted21, JobTerm, W21/F1@Start21)],
  concepts = [
    ConceptView(Cleanliness, @S12, @I7, [@TurnoverNeed], [@Report19],
                [@Verification19], [W19@Resolved19], [@CleanFinding]),
    ConceptView(Serviceability, @D7, @I7, [@AfterMaintenance], [@Report18],
                [@InspectionDue], [W18@Resolved18, W21/F1@Start21], []),
    ConceptView(Location, @D7, @I7, [], [@SeenAtL12], [@InstallCheck], [], []),
    ConceptView(Occupancy, @Bay12, –, [], [@Departure], [@Vacant], [], []),
    ConceptView(Suitability, @S12, @A, [@NeedsA], [], [], [W20@Waiting20], [])],
  openWork = [W20@Waiting20, W21@InProgress21],
  activeUndertakings = [W21/F1@Start21],
  assessments = [
    ActionAssessment(@Fit, @A, BLOCKED, [
      Check(AcceptedForThisUse, MET, [@Verification19, @CleanFinding], []),
      Check(PassedAfterLastMaintenance, UNMET, [@InspectionDue], [W21/F1@Start21])])])
```

The later setup illustrates how the standing and action-specific duties fit together.

```text
Responsibility(AccountForService, @Site, @SiteDuty, SiteTerm, –)
Responsibility(Coordinate, @Manager, @Dispatch22, Shift, W22@Accepted22)
Responsibility(Configure, @Installer, @Delegation22, SetupTerm, W22/F1@Start22)
Responsibility(IndependentlyAssess, @Reviewer, @ReviewOrder, ReviewTerm, W22@Reported22)
Responsibility(FundSetup, @Sponsor, @Agreement, CoverTerm, W22@Accepted22)
```

`@Delegation22` cites the appointing authority, permitted task and installer acceptance. It covers configuration only. The service remains accountable through handback. The sponsor's agreement covers this setup and conveys no authority to set needs, perform the work or certify the result. Verify the reviewer against actual performance and interests before relying on `@FitFinding`. If the installer is substituted as reviewer, obtain an eligible independent assessment. An unresolved assurance requirement prevents the readiness claim.

The designer can rely on the offer to **coordinate preparation** while `MakeSuitableFor` is blocked. Within the Bed, interested Behaviours handle the initial request, subsequent inspection report and setup evidence on their respective inputs. They use the declared criteria to request only work still needed. Praxis defines the relevant fulfilment and exceptions. W20 waits without holding an Ergon open. The parent goal does not exclude its own compatible contributory work.

### When the evidence changes

If the inspection source is offline without a known negative, the missing predecessor gives `UNDETERMINED`. A confirmed failed inspection gives `BLOCKED` even if W21 successfully delivered an inspection report. Replacing D7 with D8 creates installation I8. Prior evidence remains addressable for I7. Re-establish which findings still apply. A late pass for D7 cannot lift a restriction on D8. If a Move on the Device Twin claims D7 concurrently, use the same underlying resource when checking the conflict. The Bed's local queue cannot ensure exclusivity across Twins.

## CareTeam

### Keep the obligation when the people change

The constituting authority recognises T as a continuing team in an organisational unit. For this example it also recognises the team as a collective Actor with a specific intake allocation. The evidence for that Actor facet is explicit. A list of members, a selection criterion or an Omilia room cannot establish it.

```text
@Team    HCIM representation of constituted team T
@Charter continuing remit of T for operational transfer support, including open cases
@XT1     Assignment from T's evidenced Actor to intake role, ends 09:02
@T       CareTeamParticipant(emptyDigest, CT5, @Team, @Charter,
           [@Coordinate, @ReviewMembership, @CheckAvailability, @Substitute,
            @ReviewMilestone, @Escalate, @Reconcile])

@Coordinate = ActionDefinition(CoordinateSupport,
    "Return the required logistical confirmations for this transfer", @SupportInputs,
    [Exclusion(CoordinateSupport, DuplicateCaseCommitment)], [],
    [Condition(Mandate, CanAcceptCase)],
    [Condition(Milestone, RequiredConfirmationsAvailable)],
    [AccountForCase, Coordinate, Contribute], @TeamTerms, [@ReviewCriteria])

W70  @T, @Coordinate, @SupportA, accepted 08:50, due 09:15, escalation due 09:10
     ExecutionConcurrency [1..2], OutcomeConcurrency.Mode Aggregate
     Outcome.OutputRules.Mode Collection
     required contributions = receiving desk confirmation and equipment confirmation
```

The Task's explicit participation rule selects one accepted, qualifying contribution of each kind. Preserve both outputs for the recipient. A desk acknowledgement here concerns logistics only. No clinical handover follows. T owes the result under `@Charter`. Jo and Lee each owe a bounded contribution on acceptance. An authorised operational coordinator can replace a contributor. Independent review checks the evidence of completion, reassignment and deadlines.

| Time | New evidence | Permitted inference or action |
| --- | --- | --- |
| 08:50–08:58 | Memberships `@MJ` and `@ML`, duty allocations, actual availability and individual acceptances established. W70/F1 Jo and W70/F2 Lee commence. Lee supplies equipment confirmation `@Lout`. | Two undertakings can overlap even though the Twin processed their inputs sequentially. F2's success satisfies only one contribution. |
| 09:00 | The roster authority reports both members leaving at 09:00. Jo is offline. | The team is temporarily empty. F1's actual effect is uncertain. Stop relying on Jo for new work, establish the unresolved obligation and seek a disposition. Team accountability continues. |
| 09:02 | T's own intake allocation `@XT1` expires. Another unit takes new cases. | `CanAcceptCase` fails for new requests under XT1. The charter explicitly retains W70 with T and empowers its coordinator to finish already accepted work. If the charter were silent, hold reassignment for a competent decision. |
| 09:04–09:07 | Sam joins under `@MS`, is available and meets the duty criteria. An authorised coordinator requests substitution. A message says “I can help”. | Check independent eligibility, current permission and [work acceptance][inbox]. Resolve F1's authority to continue and duplicate-effect risk. For this repeatable request, approve a new enquiry with correlation to the first. A message alone establishes no acceptance. |
| 09:10 | No second qualifying confirmation. The milestone rule fires. | An authorised escalation identifies T, W70, the outstanding portion, deadline, recipient and current basis. Keep W70 open. Reaching an escalation point does not change the due time. |
| 09:11–09:14 | Sam explicitly accepts the reallocation. F3 commences after the start checkpoint and supplies `@Sout`. | T's coordinator checks scope and timing. Resolution cites F2 and F3 and collects `[@Lout, @Sout]`. Preserve F1 and the reason for replacement. Independent review can still be outstanding. |
| 09:17 | Jo reconnects and reports a contrary desk response for 08:59. | Attribute the report to W70/F1, original terms and observer times. Reassess the contradiction, notify the responsible coordinator and suspend affected reliance. Preserve the earlier resolution and subsequent correction or follow-up basis. No automatic overwrite or second credit. |

The following are excerpts from the resulting views. `@Change` cites the approving coordinator, replaced party, retained duty, authorised new scope, reason, effective period and acceptance. `@Start3` cites the actual undertaking.

```text
08:55  roleAssignments = [@XT1]
       Responsibility(AccountForCase, @Team, @Charter, CaseTerm, W70@Accepted70)
       Responsibility(Contribute, @Jo, @JoTerms, JoTerm, W70/F1@Start1)

09:06  roleAssignments = []
       openWork = [W70@Pending70]
       ConceptView(Membership, @Team, –, [], [@Roster], [@MS], [], [])
       ConceptView(Availability, @Sam, @SupportA, [@NeedDesk], [@Shift],
                   [@AvailabilityCheck], [W70@Pending70], [])
       ActionAssessment(@Substitute, @OfferSam, UNDETERMINED,
          [Check(PriorEffectSafe, UNKNOWN, [@LostContact], [W70/F1@LastSeen])])

09:12  Responsibility(Contribute, @Sam, @Change, SamTerm, W70/F3@Start3)
       activeUndertakings = [W70/F3@Start3]
       ConceptView(Milestone, @Team, @SupportA, [@Due], [@Lout],
                   [@Escalated], [W70@PendingAgain, W70/F3@Start3], [])

09:14  W70 resolution @Result70
       participating = [W70/F2@Done2, W70/F3@Done3]
       outputs = [@Lout, @Sout]
```

### Reconstruct what the team knew

At 09:20 the roster authority corrects Jo's effective departure to 08:57. The team desk receives that correction at 09:23. For `effectiveAt=08:59` and desk `knownThrough=09:18`, the original roster supported membership and Jo's late report was available. At `knownThrough=09:24` the corrected roster no longer supports it. Check the actual mandate and evidence for the reported contribution separately. Determine what the 09:14 decision used from its own record. Neither later fact was available then. Restrict disclosure of both readings under current authority.

### Coordinate contributions through existing services

Interested Behaviours can respond to roster changes, assess eligibility, correlate offers, check deadlines, escalate, evaluate milestones and reconcile late contributions. Each receives its own input and governed Context. [Agora][agora] manages collaboration intent and [Omilia][omilia] operations implement the authorised membership change. Check room permissions separately, including after departure. [Task-context collaboration][teamwork] supports the conversation. Governed handoff, [individual accountability][contrib], [traceable replacement][replaced], [deadlines][teamdeadline] and [outstanding obligations][obligation] survive loss of the room, client or running Twin.

If T itself is dissolved, an identical roster in a new team cannot settle succession. Require an accountable transfer or explicit disposition of W70 and its unfinished contributions. The common Participant contract records the basis and surviving evidence. It cannot decide whose mandate continues.

## Cross-Participant coordination

### One slice of transfer preparation

A Praxis designer has a governed transfer intent `@TransferA` with correlation `K44`, case A, authorised requirements and a requested destination window. The [Patient Flow Coordinator][flow] coordinates operations. Reuse the Bed and team examples. K44 links the work without assigning all Participants the same identity or inventing an overarching Action occurrence. This slice stops at a decision about readiness and illustrates the conditions on a later origin release.

| Participant and represented subject | Disclosed action and relevant view | Local responsibility and evidence |
| --- | --- | --- |
| P4, Patient in the selected person/care context | `ConfirmTransferContext(@TransferA)`. Check subject, case and applicable communication arrangements. | W60/F1 under the Patient context correlates the request to `@CaseA`. An authorised contributor supplies `@CaseMatch`. The Patient incurs no assumed duty or implied consent. |
| PR6, Practitioner with an evidenced appointment | `ProvideTransferRequirements(@CaseA)`. Verify appointment, operational availability and authority for the contribution. | W61/F1 obtains and attributes the authorised statement `@NeedsA`. The practitioner or competent clinical service owns its clinical meaning. The Twin coordinates access and communication. |
| CT5, team T | `CoordinateSupport(@SupportA)`. Observe charter, outstanding contributions, availability and due time. | W70 above. T answers for the operational bundle. Contributors own their accepted portions. The receiving clinical party separately accepts clinical responsibility. |
| B04, originating bed service | `Release(@Stay4)`. Occupancy still confirmed. | The originating service retains the place under its existing terms. Release is blocked pending a qualified departure or other authorised disposition. No release undertaking is inferred. |
| B12, destination bed service | `Prepare(@A)` then assess `Reserve(@HoldA)` against the specific interval. | W20 supplies the readiness decision. W80, if accepted, requests a hold from the responsible authority. Verify the actual committed reservation. Clinical acceptance, transport and placement have separate evidence. |

Illustrative references after the first two answers and before movement are shown below. The arrows express evidential dependence. They do not make one Participant's object a child of another.

```text
K44  @TransferA
     P4  W60/F1@CaseCheck   → @CaseMatch → @CaseA
     PR6 W61/F1@Reply       → @NeedsA applying to @CaseA
     B12 W20@Ready          → @ReadyA for @A, @I7, @FitFinding
     CT5 W70@Pending70      → @Due, @Lout, desk contribution outstanding
     B04 @Stay4             → @OriginOccupied

@HoldA = requested position 12, @CaseA, 10:00–11:00, @ReadyA, K44
B12 ActionAssessment(@Reserve, @HoldA, ADMISSIBLE,
      [Check(ReadyForUse, MET, [@ReadyA], [W20@Ready]),
       Check(SlotClear, MET, [@SlotReading], [])])
B04 ActionAssessment(@Release, @Stay4, BLOCKED,
      [Check(DepartureVerified, UNMET, [@OriginOccupied], [])])
```

These are excerpts of separate authorised readings. The designer can correlate them without requiring a simultaneous snapshot or access to all private details.

### What the Praxis needs to say

1. **Establish the common intent.** Require the verified case and applicable clinical statement before relying on case-specific preparation. Ask the team to coordinate contributions and the Bed to achieve readiness as their inputs become available. The originating stay can be checked independently. If a report is for a different case or wrong subject, stop that dependency and reconcile.
2. **Allow independent progress.** The team can reconcile a substitution while the Bed verifies readiness or requests a limited hold where policy permits. The Bed uses its own cleanliness and inspection criteria. The Praxis need only state the required result, permitted period of reliance and exception routes. An offer of assistance from the practitioner cannot resolve W70.
3. **Require a verified hold and current support.** If still admissible under fresh authority, W80/F1 can request the reservation. For this example its Task controls are `[1..1]`, `AssignedToFinish` and `Direct`. Require the slot authority's confirmed hold `@HeldA`, its period and correct holder, plus the team result, current ward acceptance of operational capacity and required independent findings. A successful communication is insufficient. The adverse 09:17 reply in the team example requires renewed review even after an earlier positive decision.
4. **Stop at the authority boundary.** Before any dependent effect recheck changed needs, evidence, authorisations, deadlines and achieved conditions. Preserve the [transport checkpoints][transport] and the distinction between [preparation][transfer], physical arrival, [Transfer of Care][transferofcare] and [clinical acceptance][handover]. Under R1/R2 the competent clinical service owns allocation, execution and clinical handover. Departure evidence can support a new assessment of origin release under local terms. Destination readiness alone cannot do so.

| Challenge | Expected response |
| --- | --- |
| A competing request claims position 12 after `@SlotReading` | The authority conditionally grants one hold. A confirmed losing W80 cannot claim readiness to move. Seek another slot or a new window. The winning claim, subject and interval stay intact. |
| W80 times out after possible commitment | Keep the effect indeterminate and any potentially conflicting use constrained. Reconcile by the original request, work and resource before retry, abandonment or release. Preserve redelivery evidence without creating a second hold. |
| Required inspection fails or needs change after a hold | Withhold dependent progression. Reassess affected dimensions and work. Where required, request a separately authorised release of that exact hold and confirm its effect. Preserve the original failure and any uncompleted release. |
| T misses a deadline, an independent finding is adverse, or the receiving party declines | Retain outstanding responsibility, route the exception to the competent coordinator and preserve the origin arrangement as applicable. A notification, escalation, expired hold or another Twin's success cannot manufacture acceptance. |
| Themis cannot determine authority, or a Twin halts mid-coordination | Withhold the affected operation, protect undisclosable reasons and retain recoverable obligations. Independent authorised work may continue. Re-establish current conditions on governed resumption. |

Energeia supplies the Praxis and Journey. Ponos and the relevant Twins govern execution and failure. Mneme supplies fresh Context and work evidence through the governed persistence boundary with Mnemosyne. Petasos carries durable handoffs. Themis governs operations, Dokimasia independently assesses applicable evidence, and Kleio captures required audit. Agora and Omilia support coordination. None of these responsibilities moves into a transfer controller on Participant.

### What the scenarios establish

The same four Participant fields support a physical service position, a continuing collective and separately accountable collaborators. The designer can specify which results must be available together and handle failure without reimplementing turnover, roster or eligibility rules. The model needs competent resource arbitration, trustworthy case correlation, effective mandates and verifiable outcomes. It cannot provide those facts, guarantee distributed atomicity or settle a disputed clinical decision.

[location]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/9ee4df4d76864bb1ac90fe1077c56c6f.md
[place]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/779f2295b0b648dda9dbd21c4ade3ba0.md
[device]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/25c1b751956446cea17065b6254419d5.md
[link]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/303f8586953d450d8d82d3d5f76e488a.md
[mappingservice]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-function/ea06c77ea3c841cc94cb1686295322b4.md
[bed]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-function/22f3016539cf4c2db68baa9921acf31b.md
[turnover]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-function/7637b9bcb38d4e3abbe01a59dc23f485.md
[bedservice]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-service/f0ab3847b1bf41869a85b1a5ef217429.md
[dispatch]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-function/05a14489d3e943499581620356130007.md
[process]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-process/69f74289926942f4baed4acf4c654a3b.md
[query]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-service/c51894eccd7b45019c2f084993f4cfc6.md
[ward]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-function/eca5f4fbf92743f987a01930dc4ee763.md
[inbox]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/7ee54c918ed848adac3581feeee5a4af.md
[agora]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/application-component/d1c4053e68384080b8eb79d2008632ba.md
[omilia]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/application-component/369907025d06492bb414a72cea834a77.md
[teamwork]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/0ce2d4475d9e4fee8296f9101a6aa2af.md
[contrib]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/438fc5e1b7b649d0887c5c4137806932.md
[replaced]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/feature/1714110f727b46a38297fefb13af5004.md
[teamdeadline]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/1422a267251f467ca311b0c666c6b713.md
[obligation]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/6912c02df7244bf39e829b3d60c36653.md
[flow]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/e8f5b7caaee84a67afda4844b1580cee.md
[transport]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-process/f2e58fd18cd94b0faaa364d3890a7c9e.md
[transfer]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/fccedc8be9f74eab861e8f31e14f0f1a.md
[transferofcare]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-interaction/8bb02a34807f4bb183bb42a722f4509b.md
[handover]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/656bcd1e124d4f70b063c9b5e0978b73.md
