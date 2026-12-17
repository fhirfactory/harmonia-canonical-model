# HCIM Participant taxonomy reassessment

14 December 2026 · Supplement to [06 · Independent architectural challenge][review] · Advisory to the Harmonia Solution Architect

## 1. Recommendation

**MODIFY. Retain Participant as an HCIM abstraction for a party capable of acting in a defined context.** Prefer Model C (Contextual Identity) when the party has a continuing identity in that context. Require an evidenced Actor → BusinessRole Assignment whenever claiming that the party holds an allocated Role. The evidence does not justify exactly one defining Assignment for every active Participant.

I withdraw the universal Digital Twin objection in [06][review]. The Architect never intended Participant to be a superclass or prerequisite of every Twin. A passive Bed with a Twin fits the clarified design.

The main argument also changes. A person known before appointment proves that identity can precede allocation. That alone says little about the structure of an **active** Participant. The [CareTeam case](#5-careteam-as-the-decisive-test) is stronger. All three models can survive complete roster replacement given a stable team allocation. They differ when the team still owes a duty after **its own** allocation changes or where no such allocation was ever made.

This review tests the Solution Architect's clarification against [01][p1]–[05][p5], the evidence in [06][review] and the sources below. Increment 3B remains unaccepted. The Solution Architect retains all disposition and implementation authority.

[Impact on 3B](#8-impact-on-increment-3b) · [Earlier findings](#9-disposition-of-significant-findings-in-06) · [Minimum decisions](#10-minimum-decisions-before-continuing-3b)

## 2. Where the taxonomy holds

**The taxonomy works as a decision about what to represent. It breaks down as three disjoint structural types.** Simple and Composite describe how much structure the information needs. Participant identifies the party to whom intent, interaction or an undertaking can be attributed. An active team can need a composite representation. A passive object can have a lifecycle, many dated relationships and extensive Behaviour running in its Twin.

| Meaning in the scope under review | Test and least sufficient representation |
| --- | --- |
| Simple Object · passive | One independently identified referent can be described directly. A room designation can carry a classification and links to the ward. Repeated assertions alone need no composite. |
| Composite Object · passive | The whole has its own identity and interpretation depends on how distinct Elements fit together. Losing the link between a particular stay, place and Encounter, for example, changes what can be claimed. Include owned parts and refer to independently governed parts. |
| Participant · active | An identifiable party can act, communicate intent, undertake work or carry collective responsibility in its own capacity within a stated scope. Establish that capacity and the party it concerns. A particular act, an occupied post and uninterrupted availability are unnecessary to establish capacity. |

Apply this test to the **referent in context**. An HCIM description executes nothing. A reusable HCIM contract lets a plan, finding or late report identify a party after a Twin stops. An exclusively operational concept would leave that correspondence undefined in HCIM. A specialisation of [CompositeBusinessElement][composite] is viable where every instance meets the contract. An administrative Patient record and an unfilled offer show why some composites cannot promise that. Keep the accepted base field-free. No new universal parent or second Participant object follows from [D07, D12–15][directions].

Two other classifications need care. The [Participant stakeholder perspective][stakeholder] concerns an individual. Extending participation semantics to a collective needs evidence of collective capacity. Likewise, “passive” here describes the absence of agency in the represented context. It does not reclassify an ArchiMate BusinessService or BusinessProcess as a passive structure element.

### Capacity, management and permission

[01][p1] uses Active and Passive to describe management. In the clarification they also describe capacity. One flag would misclassify both an external specialist who acts and a managed Bed. I recommend reserving **active** for participation capacity here and recording **who manages which activity, for whom and when** separately, with the authority and evidence for that determination.

* An external specialist can be the accountable author of an opinion. Preserve the attribution. Use Participant when representing the specialist acting in that capacity. A bare authorship reference can remain a designation. Ingesting the opinion places that representation under Harmonia management. The external service can still manage the appointment and work.
* If Harmonia takes on coordination for one service and later returns it, retain the effective handovers and when they became known. Reconcile open work, access and routing at each change. A missing or disputed decision leaves management unresolved. Neither a switch of manager nor a Twin becoming quiescent ends the party.
* A passive referent normally takes the simplest adequate representation. An exception would need to identify the precise participation claim lost with ordinary relationships, explain why the responsible party cannot carry it, and obtain explicit architectural justification for the scope and consequences. None of the supplied passive examples needs this exception.

[AX-13 and AX-16][axes] allow management of information and coordinated state progression. [AX-18][domain] requires a separate basis for domain authority. Check permission for the particular operation even when both capacity and management are established.

### Two passive cases that test the boundary

**Group.** The same people can be an enumerated cohort and, separately, a constituted team. Preserve inclusion criteria, periods and source. A definitional [R5 Group][f-group] can have an incomplete list of known members. Even an exhaustive roster proves no shared intention or obligation. Express [collection membership][forward] from collection to member and derive inverse navigation. Evidence that a collective can act justifies representing that party separately.

**RelatedPerson.** Preserve the relationship to the particular patient, its direction, periods and any independently attested duties or permissions. [R5 RelatedPerson.patient][f-relative] is required. The relationship can survive expiry of a proxy mandate. A person who accepts a [representative role][representative] may participate in that capacity while also being a practitioner and a patient. Check mandate, subject, limits and authority at use. Neither kinship nor the resource establishes proxy powers. I would remove RelatedPerson from the general Participant specialisations proposed in [01][p1] and [04 §1][p4].

## 3. Digital Twin eligibility

The clarification identifies eleven **intended** types. Harmonia still has to identify the particular managed entity, operational need, scope and Twin binding. The [coordination decision][strategy] favours that entity's Twin for entity-specific operational activity unless there is an explicit architectural reason for an exception. Its historical examples do not approve a catalogue. The readings in the right column are my recommendations.

| Intended type in the clarification | What the Twin would concern and where agency lies |
| --- | --- |
| 1. Person / Patient | Distinguish the enduring human, healthcare subject and capacity to participate in care. Use Participant for the person capable of acting in that care context. A subject record alone leaves this open. |
| 2. Person / Practitioner | The individual can participate professionally across several posts. Keep the workforce identity, each appointment and its privileges distinct. |
| 3. PractitionerRole | Identify whether the referent is a specific practitioner binding or an enduring service position. They diverge on substitution. A vacant position can have managed availability. It remains passive. Identify the acting party separately, including any evidenced capacity of an office to act in its own right. |
| 4. CareTeam | The constituted team is an active collective. Its context and obligations survive ordinary changes of membership. See §5. |
| 5. HealthcareFacility / Campus, 6. Ward, 7. Room / ConsultationSpace | As [places][place] these are passive. Keep any operating organisation, ward staff or accountable service unit distinct from the space. |
| 8. Bed | Passive. Its condition, availability, configuration and occupancy can justify coordination. Neither the Bed nor the HealthcareService acquires a role allocation. |
| 9. Device | Treat the [asset][device] as passive on evidence of state, telemetry or automatic operation alone. Establish any independently acting party and its remit separately. |
| 10. Organisation acting as PractitionerRole | The organisation may be a Participant. This label conflicts with the established [PractitionerRole][arrangement] binding to an individual [Practitioner][practitioner] if taken literally. Qualify the organisational capacity separately pending a decision on its meaning. [R5 practitioner][f-role] cannot point to Organization. |
| 11. Organisation acting as HealthcareService | The organisation may act as [Service Provider][provider]. The offered or configured service remains passive. [R5 providedBy][f-service] identifies a provider. It cannot turn the service into the provider. |

**Outside the intended set.** ServiceRequest (including Referral and DiagnosticRequest) and ServiceResponse (including Report, DiagnosticReport and Observation) remain possibilities only. Before admitting any, establish which real-world subject of coordination would persist across correction, cancellation or reissue. A document revision alone supplies no such answer. There is no implied eligibility for Group, RelatedPerson, User, Encounter, CarePlan, Task or every HealthcareService.

**Bed substitution test.** Suppose one service covers two beds and a device moves between bays. Represent each Bed through the HealthcareService and its qualified Location, Device and resource relationships. If the operator identifies an enduring bed place, a device swap changes its [device association][device-assoc] while the Bed and its Twin binding can continue. If the intended referent is the physical asset, the asset moves. A service identifier shared by both beds cannot select one. Establish the referent before routing a cleaning report. Practitioners, patients, cleaners and porters can coordinate through their own applicable Participant contexts and Twins. Cleaning evidence alone cannot establish clinical suitability or current availability. Distinguish the [offering][offering], [configured provision][provision] and [actual delivery][delivery].

Keep the [Twin identity and referent][referent] explicit. Preserve the relevant [scope among possible contexts][multitwin], participating party, original intent and work correlation when interacting with another Twin. One referent per Twin leaves open how many Twins may concern that referent. No HCIM class, FHIR record, Participant key or current fulfiller chooses a queue, creates a Twin or determines its lifecycle.

## 4. When Actor–Role–Assignment is justified

Use the [models in 06 §3][models]. A requires one defining Assignment per established Participant at a given revision. B identifies the participation by the Assignment. C gives the context its own identity where the business evidence supports it.

**P** denotes the particular participation context. **X** denotes one allocation of a BusinessActor to a BusinessRole. The Actor identifies the party, the Role defines the capacity and X says who holds it under which terms. For an allocation, require all three, with one source and one target per X. They may be referenced. A relationship endpoint labelled “subject”, “member” or “performer” supplies only its meaning in that relationship. [Information rule 8][rules] expressly separates that from holding a Business Role.

**A generic participation Role can be real.** Suppose a programme formally admits a person to exchange contact details and availability while their application is assessed. That capacity could be common to applicants awaiting a first patient appointment and workers awaiting professional registration. The programme can confirm admission, withdraw it or let it lapse without deciding either application. This hypothetical policy would give the generic Role a testable meaning and the Assignment an identifiable occurrence.

Use a more specific existing meaning where supported. A pre-appointment agreement could establish the [Client][client] role if it creates a service relationship. In either case identify the issuer, Actor, Role definition, act establishing the allocation, occurrence, scope, effective terms, evidence and what ends it.

| Evidence available before appointment or registration | Inference warranted |
| --- | --- |
| Imported history or referral naming an individual, with no interaction or enrolment established | Represent the Person and supported healthcare subject context. Even the existence of a [Subject of Care Business Role][subject-role] does not allocate it to every subject. [Patient as information][patient] can precede [active receipt of care][patient-role]. |
| Workforce entry with verification pending, no post evidenced | Preserve the professional identity. [Statutory Registration][registration], [professional qualification][professional-role], organisational appointment and eligibility for a particular act are separate claims. |
| Evidenced admission before either appointment or registration | Use X for that capacity alone. It may continue through a later specific appointment. Give a different allocation its own occurrence. A generic X supplies no professional privilege or evidence of care delivery. |
| An identified person exchanges an attributable preference in their own capacity before entering any service agreement | If the service attests an ongoing participation context for the exchange, represent that context. If only a single attributed message is known, retain that fact. Inferring enrolment from either would manufacture an allocation. |

Ask whether the issuer can establish the allocation independently of the label “Participant”. A role defined by the mere existence of P fails. If every active context must have one attested admission, and the authority defines how admissions succeed one another, A can be required **within that policy**. Pre-admission records would then remain outside verified participation. The clarification establishes no such universal process.

**When to keep P.** Ask which claim would still name the same party in the same scope after replacing X. Preserve identity on evidence from the competent identity or constituting authority. Reuse the established domain identity when it answers that question. One [Person][person] can have two independently administered patient contexts even with identical role codes, record numbers and dates. A renewed allocation and closure followed by readmission may have identical endpoints. Look for the relevant authority's continuity decision. Preserve a corrected statement about the same occurrence with lineage. Distinguish a fresh allocation, a new party or a genuinely new scope. Replacing an incumbent never moves that person's history to another human.

A verified P needs an identified party, a defined scope and positive evidence of participation capacity. It may link **zero or more** evidenced Assignments. An empty list can reflect unavailable evidence. Preserve unknown, withheld, disputed, expressly absent and vacant separately. Whenever a claim depends on X, select the exact occurrence or explicit set applicable to that actor, activity, site and time. Verify that its endpoints agree with the claimed party and capacity. Ambiguity blocks the inference. When every claim begins and ends with one allocation, Model B is sufficient.

## 5. CareTeam as the decisive test

**What identifies the team when the member list is empty?** The constituting authority recognises team T, its remit and its continuing accountability. That gives T a business identity independent of the roster, any member, the sponsoring organisation, a shared room or a plan. Use that identity for P where the scopes coincide. A roster with exactly the same people but only a selection criterion is a Group. A replacement team constituted after dissolution needs its own identity and an explicit handover, even if the name and every member are reused.

### Three distinct claims

1. **The team and its capacity.** [Care-Team Collaboration][collab] establishes joint activity. The [HCIM correspondence example][correspondence] proposes BusinessCollaboration. [BusinessCollaboration][collaboration], [BusinessActor][actor] and the composite base are siblings. Neither that collaboration nor a CareTeam composite automatically supplies a BusinessActor endpoint. If the authority recognises T as a collective Actor and allocates it a defined Role, an Assignment from that Actor to the Role expresses that fact. Otherwise retain the evidenced collective and its mandate. Leave the Actor → Role claim open. Substituting the chair or sponsor would change who owes the duty. Check the [permitted endpoint meanings][archi] before any ArchiMate claim.
2. **Member and team.** Identify each admission, removal and return. Bind T, the specific member or designated context, membership function, period, coverage, appointing authority and evidence in one distinguishable membership occurrence. For multiple parties retain their individual qualifications under that occurrence, as in the [CareTeamMembership rule][forward]. A [qualified directed Association][edges] can carry a simple membership. For a multi-party claim, group the binary links by the actual membership occurrence. Uncorrelated lists lose the pairing. Keep each person's professional allocation and any appointment to a team role distinct. An appointment can outlast membership. A member can be unavailable.
3. **Duty and undertaking.** Identify the team's objective, milestone, responsible party, outstanding work, accepted contributions and outcome criteria. Cite any relevant membership and allocation at the time. A member, substitute, delegate, reporter, accountable team and actual performer can all differ. Retain each acceptance, change of responsibility and contribution under its competent authority. [B05.01.04][handover] requires individual accountability, including [unfinished work][unfinished] and [independent contributions][contributions].

### A worked change of membership

Consider a hypothetical operational case in one time zone. A clinical service has already made the relevant clinical decisions. T undertakes to coordinate transport and obtain receiving-ward acknowledgement by noon. Both are required. The service attests a continuing team duty and a separate escalation route. For the strongest test of A and B, also assume an evidenced team Actor and a team-level allocation **XT1** to coordinate transfers.

| Time | What changes | What the team must still be able to explain |
| --- | --- | --- |
| 08:00 | T accepts work W. Jo is the sole member under M1. Jo's own assignment XJ, scoped mandate, eligibility and acceptance of the booking undertaking F1 are established separately. | Keep the requester, purpose, booking and acknowledgement criteria, deadline and original basis for F1. |
| 09:30 | Jo becomes unavailable. The membership authority records the end of M1. T has no members. | Record the coverage gap. Preserve T, W, F1 and the deadline. Trigger the authorised escalation route. Reassess access. The service monitors the outstanding duty while T is unstaffed. |
| 10:00 | Sam becomes a member under M2 and is available. | Verify Sam's identity, assignment XS, applicable authority and capacity. Sam inherits neither F1 nor Jo's access to conversations or findings. |
| 10:30 | A competent work owner approves substitution. Sam accepts a new undertaking F2 to resolve the outstanding booking. | Establish the effective transfer and retain the reason, prior party, disposition of F1 and relation of F2 to W. Until confirmation keep the gap visible. Reconcile any existing booking before repeating it. |
| 10:45 | A late message reports that Jo booked transport at 09:20. | Correlate to F1. Check speaker, actual performer, booking evidence, event-time basis and current permission to process. Preserve conflicting reports for review. Do not credit Sam or issue a second booking by default. |
| Noon | The receiving ward has yet to acknowledge. | Record the missed milestone and escalate the outstanding obligation even if the booking is confirmed. The team outcome remains unresolved under the stated criteria. |

The team Twin can coordinate governed changes to membership, checks of availability, substitution requests, evidence gathering, milestone assessment and reconciliation. A membership decision, roster change and Agora room operation require their respective authorities. [E06.09.07.F04][reassignment] preserves the previous party and reason. [E07.02.08.F04][chat-work] excludes reassignment by chat. The identity of W and its outstanding obligations must remain recoverable across inactivity or failure.

### Change just the team allocation

First leave XT1 in force throughout. Then repeat the case with XT1 ending at 09:30 and a newly issued XT2 effective at 10:15. The service confirms that T, its existing duty and the management scope continue. No authority to exercise the expired Role is assumed during the gap. Escalation rests on the separate service arrangement.

Finally suppose the service constitutes T for this transfer and directly entrusts W to it. The charter names T, the patient, the objective, the deadline and the escalation route. It allocates no office or general capacity to T. This tests whether accepting **this work** implies holding **a Business Role**. Conversely, if the same charter also appoints T to a defined transfer coordination Role, that clause can evidence XT1. No second document or ceremony is needed. The difference is in what the authority actually conferred.

| Model from 06 | Member replacement while XT1 continues | Team allocation replaced or absent |
| --- | --- | --- |
| **A · Participant Composite** · one defining X per established P at a given revision | Works. Derive the team Actor and Role from XT1. M1 and M2 are separate facts. A stable generic team X can also span changing specialist appointments. | With an explicit succession rule P can survive replacement. Retaining an expired XT1 explains past capacity during a gap. It provides no present authority. The charter-only case cannot satisfy A. Two concurrent team mandates also need grounds for choosing a defining one. |
| **B · Participation Relationship** · X identifies the participation | Works for XT1 and for precise member allocations. It gives the simplest account when the participation begins and ends with one X. | XT2 identifies a different participation. T and W can persist outside that view. A late reply can still cite XT1. The relationship alone cannot identify the continuing participation across the gap or without a team allocation. |
| **C · Contextual Identity** · independently evidenced P links applicable Xs | T stays identifiable while each change to membership and coverage is attributable. There is little advantage over A for a single invariant appointment. | Use T throughout, preserve both terms and the gap, withhold unsupported acts. A charter can establish T without manufacturing X. This costs a continuity decision and checks on every material link. A stale join could select the wrong performer. |

**Result.** All three pass the membership test under XT1. T needs **identity independent of membership and replaceable allocations**. Reuse T's governed identity where it has that continuity. If B relies on the independently identified team for continuing coordination, that team already supplies the context C needs. A can constrain C to cases with a defining allocation. A duty and a Role allocation each need evidence.

**R5 countercheck.** [CareTeam.participant][f-team] allows zero or more entries, including expected participation. Each needs a role or member (`ctm-2`). Preserve role-only entries, repeated roles, actual member kind, the Practitioner restriction on `onBehalfOf` (`ctm-1`) and the Period or Timing choice in `coverage[x]`. General availability differs from actual attendance. A missing list proves neither a staffing gap nor dissolution. Even an R5 member pointing to another CareTeam or a RelatedPerson establishes no local agency, role allocation or authority.

### What the Twin coordinates

The [DigitalTwin][twin] and [Behaviour][behaviour] decisions support interpreting intent and coordinating activity relative to T. Behaviour specialises Ergon. The Twin processes Stimulus and Effector inputs one at a time. Interested Behaviours run sequentially and each normally loads fresh Context after its predecessor saves. Two Behaviours responding to one input can therefore see different evidence. Keep W recoverable independently of a running Ergon. A failure halt retains pending inputs and requires authorised resumption. A roster edit cannot resume it.

* **Work and interaction.** Ponos governs execution, Mneme manages active Context and Pragma, Mnemosyne establishes authoritative durable state and Petasos handles handoff. [Correlate the sending and receiving Twins][cross], W, the undertaking, originator, intended party and purpose across the handoff. [Agora][agora] controls collaboration and keeps native dialogue. Omilia operates the experience. Only a defined interaction can yield a governed Communication Information Unit (IU) or Pragma. Keep its origin, speaker, event and receipt times and relevant evidence.
* **Authority and assurance.** [Themis][themis] adjudicates and providers enforce access, change and forwarding. An [Ergon][g01] uses its own processing identity with separate checks before processing and release. An Assignment is distinct from a Passport's selected authorisation Role. Check applicable domain mandate, clinical and operational privileges independently. The Twin supplies observations and responds to findings. [Dokimasia][dok] coordinates [independent assurance][assure]. Insufficient evidence remains inconclusive. Originators supply provenance, Dokimasia manages it and Kleio retains audit. A team cannot be the sole judge of its own missed milestone.
* **Release scope.** In **R1/R2** Harmonia coordinates operations around clinical work. The competent clinical service retains clinical allocation, execution and handover. A future release could explicitly assign Harmonia clinical allocation, execution or both, with separate authority and safety evidence for each. None of the three identity models decides that question. The [clinical boundary][clinical] constrains what follows from coordination itself.

## 6. Temporal reconstruction without copied histories

**The foundation can carry the evidence for a specified view. It cannot select a coherent view by itself.** Capability and intention describe the nature of a claim. Current and historical describe its relation to an assessment time. A prior intention can now be historical without ever having been fulfilled. All four [perspectives][aspects] can coexist on one composite and are unsuitable as successive values of one status.

For example, an authorised Omilia view of W at 10:40 could show Sam's evidenced booking capability, the team's intended noon acknowledgement, a 10:39 observation of F2 in progress and the earlier acceptance of F1. Label the observation time and any limits on currency. Preserve the plan even after a contrary observation. A due time passing does not turn intention into performance.

### The same 09:20 action, four different questions

Add one correction to §5. Suppose the membership authority revises the end of M1 from 09:30 to 09:00. For this example only, a separate mandate requires membership at the instant of action.

| Question | Evidence and answer |
| --- | --- |
| What time is represented? | The correction applies from 09:00. On today's corrected account Jo was outside M1 at 09:20. That defeats reliance on this mandate. It cannot erase an act that actually happened. |
| When was that asserted? | The authority issued the correction at 10:05. Preserve its identity, source version, reason, effective terms and the statement corrected. The 10:45 report is a separate assertion about the booking. |
| When was it known? | The coordinating service received the correction at 10:12. A view limited to its evidence at 10:08 can still show the former end of 09:30. Another observer needs its own acquisition evidence. |
| What did a particular execution have? | A Behaviour at 10:14 might have had only the earlier membership in its authorised Context. Use the recorded input and loaded versions to establish availability, and decision evidence to establish reliance. Receipt by the service proves neither. With no such evidence the answer is unknown. |

Preserve the prior decision and trigger review of its consequences. Today's authorised reconstruction of 09:20 and a reconstruction of the service's 10:08 knowledge can legitimately differ. Omilia should identify the perspective, scope, cutoff and any limitations the viewer may see. Re-evaluate disclosure now, including the sensitivity of the links. [Correction history][history], [acquisition provenance][origin] and [assembly rules][assembly] support these distinctions.

### What the current mechanisms establish

| Mechanism | Supported claim and remaining limit |
| --- | --- |
| [Element][element], [Relationship][relationship] and [Assignment][assignment] | A keyed occurrence can be locally addressed. Full-root validation checks containment, uniqueness and Local resolution. Fixed endpoints can carry qualified roles, meaning and effective period. Construction leaves those qualifications optional. Verify direction, kinds, attribution, time, cardinality and evidence under F01. Containment alone proves no membership, mandate or business Composition. |
| [DataConceptAspect][aspect] | Repeated assertions can each carry a coded meaning, one context and one evidence reference, effective period, assertion time and assessment time. Use a cited domain record for multiple sources, correction targets and richer provenance. Neither timestamp is an observer's knowledge time. Preserve partial precision, offsets, applicable bounds and uncertainty. |
| [Snapshot and Current][refs] with [InformationUnitReference][iuref] | A Snapshot identifies an exact managed IU by UUID and exact positive Managed Revision, corroborated by the complete Topic including versions. The host must verify the target. Current anchors a separately authorised current read. Record the actual result used. Current supplies no historical proof under F02 and cannot discover a different successor IU by itself. |
| [Immutable IU][iuclass], [Content][content] and [ElementDigest][digest] | An IU snapshot preserves one representation. Inline bytes are copied. A preserved locator alone cannot verify external bytes. The HCIM object graph still has mutators. Its immutable per-Element Digest neither freezes the graph nor records lineage. A Digest change requires a successor Element. There is no automatic aggregation or IU Digest promotion. |

**A historical Assignment in another root.** Suppose IU U at revision 4 contains two appointments with the same Actor and Role. `Local(x)` identifies the keyed one within U. In an Encounter root V it could resolve to V's unrelated x. `Snapshot(U@4)` targets the root. An authorised reader can inspect that exact representation under a recorded rule identifying the occurrence unambiguously. This substantiates a claim about what U recorded. If V must target X directly, X needs its own governed root under the current reference contract, with independently resolvable endpoints such as Actor and Role snapshots. Avoid mutually dependent pins. Ordinary local relationships need no separate IU.

**Minimum reconstruction rule.** Name the question, referent, scope and cutoff. Retain the exact inputs, source occurrences, effective and assertion evidence, authority for each link, selection rule and any supersession. Two exact snapshots can still be incompatible. Combining Jo's original M1 with Sam's current XS cannot establish who held the booking mandate at 09:20. If an earlier version is unavailable, report the gap and withhold the inference. Never silently substitute today's incumbent or the latest record.

Keep independent history with each competent owner. Record which versions were combined and why. Under [D02][directions] and the [transformation contract][maps], each returned root has one IU. The extracted IU's same-UUID revisions preserve representation. Transforming U's content creates a [different IU][iu], say Z at revision 1. The [successor helper][successor] links to the source UUID without specifying its revision. Preserve exact derivation inputs and business continuity separately. Never order business events by Managed Revision across IUs.

One [IU authority field][metadata] cannot replace [authority per assertion][authority]. Retain each source and protect the whole or produce separately authorised results where disclosure differs. The gaps concern evidence, version selection and authority. They require no general temporal framework or copy of every constituent's history.

## 7. Pragma, Pragmatosis and the passive Task

Use the brief's enterprise meanings for the example in §5.

| Concept | Example and boundary |
| --- | --- |
| **Pragma** · identifiable undertaking or unit of work | Identify the instruction to secure this transport booking, including the originating intent and input. Another instruction concerning the same patient could be different work. |
| **Pragmatosis** · broader process of realising intent | Follow the effort to secure transport through attempted contact, the coverage gap, substitution, confirmation and reconciliation. One attempt need not exhaust the process. |
| **HCIM Task** · passive composite | Bring the original request, applicable capability, intended deadline, current undertaking and earlier attempts together by reference. The Task can describe both concepts without executing the process or adjudicating its outcome. |

This supports the taxonomy. Complexity, rapid change and the presence of work inside the description are poor tests of agency.

Three limits prevent a direct mapping by name.

* The bounded [Task definition][definition], [ActionableTask][task], [FulfillmentTask][undertaking] and [TaskOutcome][outcome] meanings distinguish reusable form, work instance, zero or more undertakings and governed resolution. Keep F1 and F2 distinct from W. Concurrency, which contributions count and how outputs combine are different decisions. Preserve the Business distinctions between a human Work Order, human review or approval as a To Do, and a synthetic Task.
* The extracted [Pragma][pragma] is an immutable originating-work projection with its own ID, concept, producer and exact input IU. It sits outside the HCIM Element tree. Its ID cannot serve as an IU reference. [Software acceptance][pragma-acceptance] reserves wider correspondence. The extraction supplies no HCIM Task or Pragmatosis implementation.
* [FHIR R5 Task][f-task] requires status and intent. Retain native identity, immutable intent, request, focus, requested performer, owner, performer occurrences, execution period and outputs where present. A team named as owner does not prove which member acted. One or several Task resources may contribute evidence. A single status cannot reconstruct F1, F2 and the resolution of W. Withhold any projection requiring missing distinctions.

**A terminology conflict remains open.** [RAD 1.1.29 DR-4][prag-recovery] relates recoverable Pragmatosis work to a target Ergon. A [pending framework draft][framework] uses Pragmatosis for **one undertaking directed to a receiving Ergon**. It distinguishes that undertaking from a pathway traversal (Praxiosis) and proposes outcomes for both. Equating it with the whole process in the brief would lose that distinction. Equating it with FulfillmentTask would also conflict over who owns TaskOutcome, which the bounded Topics place with ActionableTask. Require an explicit mapping before relying on these operational identities. The clarification alone changes no outcome authority.

## 8. Impact on Increment 3B

Keep the four representative composites. Change the claims consumers may draw from them. These recommendations qualify [02][p2] and the [attribute matrix][p3]. None adds a fifth implementation target.

| Slice | Architectural disposition | Current evidence and limit |
| --- | --- | --- |
| [Patient][patientjava] | Keep the human healthcare subject context independently of record, registration and allocation. Apply Participant semantics to evidenced capacity for interaction in this context. Preserve reported demographics and identifiers by issuer and period alongside independently governed Person facts. Distinguish record use, custody, nominations, service, eligibility and actual care. | A contained person is possible. The demonstrated [shared Actor binding][ptest] uses the registration source. With no X, a named or otherwise unambiguous, evidenced Patient → Person link is needed for that claim. The [sample registration][pat-sample] lacks key, endpoint roles and period. The period on the Role leaves the registration dates unproved. [R5 active][f-patient] concerns record use. Patient links are deferred and multiple birth unsupported. |
| [PractitionerRole][rolejava] | Preserve a passive directory description, including an evidenced offer, separately from a verified practitioner binding. Identify each actor, capacity, organisation, location, service and interval together when asserted. Distinguish affiliation, appointment, roster, professional participation and performance. A change of incumbent ends the personal binding even if a position continues. | [Empty construction][rtest] proves no vacancy. One optional designation can coexist with several uncorrelated allocations. The service list is missing. [R5][f-role] permits zero or one practitioner and recommends distinct instances for non-adjacent periods. Never select by list order, insert an organisation as practitioner or infer every site–service pairing. |
| [Encounter][encjava] | Passive interaction composite. Preserve subject, planned and actual intervals, participation groups and stays. Verify presence, involvement, visit function, particular performer and any allocation independently. [Encounter][encounter] alone proves no delivery. | The [triage example][enc-sample] cites a directory composite as both Assignment source and evidence. A shared Role cannot select an occupant. For verified involvement bind the actor and any exact visit allocation to the group. Retain the 10:05 stay end beside the 09:52 encounter end for review. [R5][f-enc] requires status, actor or type per participant and a Location per stay. A Patient or Group participant must be the subject and lack a type. Subject alone permits absence. R5 excludes CareTeam from `participant.actor`. |
| [CarePlan][planjava] | Passive plan of intended care. Distinguish subject, custodian, contributors, expected team, specific duties, activities, goal support, actual work and results. A reference to T can survive substitution. Keep individual undertakings under their own authorities. Limit Composition to evidenced integral parts. | The [fixture][plan-sample] cites directory evidence on two activities and connects only one to the goal. [R5][f-plan] requires status, intent and subject. It allows CareTeam as custodian and separately in `careTeam`. The latter, performed activity and progress are deferred. Required local work in Activity prevents faithful reference-only or performed-only groups without more evidence. |

For all four, distinguish retention of a native designation, an interpreted association, a verified relationship and authorised new issuance. Preserve RAW, source base/type/id/version, original References, identifier issuer, choice, precision, grouping, extensions and exact occurrence correspondence where material. Never pair repeated entries by equality or position. Keep unresolved facts attributable and decline the unsupported inference or projection. The [fixture references][pin-sample] derive UUIDs from concept labels. Neither those references nor the [correspondence table][ctest] demonstrate identity resolution or round-trip fidelity.

## 9. Disposition of significant findings in 06

Numbered contradictions below refer to the four items in [06 §5][contradictions].

| Original finding or test | Disposition | Reason |
| --- | --- | --- |
| §§1–2 · Participant required beneath every Twin | **Withdrawn** as an objection | The universal premise was never intended. A passive Bed can have a Twin. The separate concern about treating P as sufficient Twin identity remains below. |
| §§2–3, 7, contradiction 1 · Pre-appointment identity defeats mandatory X | **Revised** | A universal requirement across source identities still fails. For active parties, a real generic allocation can work. The continuing team and the possibility of direct participation without an allocated Role now carry the argument against universal X. |
| §§3, 4.1, 7 · C preferred, B sufficient for an allocation, A conditional | **Revised** | Keep the ranking for continuing contexts. Give A and B full credit for stable team allocations. Limit C to evidenced parties with a reason to persist. Retain separate concurrent contexts and exact occurrence selection. |
| §§4.2–4.3 · Condition history and concurrent capacities | **Retained** | Clinical onset, recording, correction and abatement are independent of enrolment, discharge and Twin state. Preserve [Condition.subject][f-condition] as Patient or Group. Credentials, business capacities, family relationships and proxy mandates confer no combined grant. |
| §§4.4–4.5 · Passive specialist and management change | **Revised** | Separate agency from scoped management. Preserve the prior cutover, delayed knowledge, authorisation and outstanding-work concerns. |
| §§4.6–4.7 · Replacement, late reports, merge and unlink | **Retained** | A changed assignment transfers no undertaking. Preserve historical endpoints and decisions. Respect the [identity authority][correct], retain equivalence and reversal evidence, reassess affected work, access and Twin links, and suspend unsafe routing during a dispute. |
| §4.8, contradictions 2–3 · Distinct Twin identity, intent, work, privileges and assurance | **Retained** | Participant identity alone cannot select a Twin or confer authority. The clarification confirms the separation of coordination, independent assurance and durable custody. No general Twin-owned “Concept” follows. The clinical work restriction remains specific to R1/R2. |
| §2, contradiction 4 · Direct cross-root targeting, provenance and custody | **Retained** | A root reference cannot address a child. Exact inputs, authority per assertion, historical availability and independent disclosure controls remain necessary. Local inspection remains proportionate where sufficient. |
| §5 · FHIR fidelity, fixture limitations and costs | **Retained** | Candidate structure still falls short of verified correspondence. Distinguish independent interpretation, replay, semantic equivalence and new issuance. Separate custody improves citation at the cost of additional authorised reads. |

For the [thirteen decisions in 06 §6][decisions], **revise** P01–P03 to require evidence of capacity before treating a context as a Participant. **Revise** P07–P08 to separate management of the activity, eligibility of the referent and the Twin binding. **Retain** P04–P06 and P09–P13 on custody, personal facts, registration, predicates and correspondence, with the limits in §8. In particular, P10's distinction between offer and binding now matters to Twin identification as well.

## 10. Minimum decisions before continuing 3B

I recommend that the Solution Architect settle three matters against the [open decisions][p5]. These qualify the recommendations in 06 §6.

1. **Choose the identity and completeness rule (P01–P03, P06, P10).** Adopt the scoped Participant contract in §4, including when an evidenced generic X suffices and when none may be asserted. Confirm the Patient subject and the distinction between an offer, continuing position and personal PractitionerRole binding. Decide who attests continuity after replacement. Keep unsupported organisational meanings outside the verified slice.
2. **Define what each slice can substantiate (P04–P05, P09, P11–P13).** For each relied-on claim choose the subject, qualified predicate, competent source, grouping, applicable times and historical reference. Specify which need direct targeting and which allow root inspection. Decide which links must be unambiguous in HCIM alone, which may rely on governed correspondence and which projections to withhold. The gaps in §8 are the concrete choices.
3. **Bound the operational claim (P07–P08).** Confirm that 3B can represent or cite participation and management evidence without determining eligibility, provisioning a Twin, allocating work or deciding authority or assurance. Leave runtime binding multiplicity, transfer protocols, the detailed CareTeam and Task designs and the Pragmatosis mapping to their owners. They need not delay a bounded four-composite decision.

**Final recommendation · MODIFY.** Preserve the party whose responsibilities continue. Record each allocation and undertaking on its own evidence. To test a later design, keep the same open obligation while changing the roster, then the team mandate, then the evidence about earlier membership. Each change should alter only the conclusions it actually affects.

### Evidence and scope

Static review on 14 December 2026 at HCIM `aea3517de827462a23f689a0795f071d0b49ac78`. The [3B notes][notes], four classes, fixtures, tests and Participant papers were untracked inputs. The complete source checksum matches [06 §2][review]. The [Increment 1][i1], [2][i2] and [3A][i3] closures and their qualifications remain in force, including F01–F05, contextual datatype validation, Digest Q2 and O1–O4. The [reserved IU questions][iub] and [later increments][readiness] remain separate.

Harmonia links pin RAD 1.1.42 at `a8a4436a83f05727d61859a57ed8a4223dc03f69`. Catalogue entries establish required meaning. U02, U19 and U16 are used within their recorded scope. No candidate runtime or draft is treated as delivered. FHIR checks used the R5 5.0.0 StructureDefinition snapshots in the local core package with the [digest recorded in 02][p2]. Examples are reasoning tests. No implementation, acceptance test or architectural amendment is part of this supplement.

[review]: 06-independent-architectural-challenge.md
[decisions]: 06-independent-architectural-challenge.md#6-thirteen-decision-disposition-analysis
[p1]: 01-participant-concept-assessment.md
[p5]: 05-open-decisions.md
[composite]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/CompositeBusinessElement.java
[directions]: ../../candidate-composite-revision/08-decisions.md
[stakeholder]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/motivation/stakeholder/a3d1f5cc3e9b4d9eab326a5388445101.md?plain=1#L151-L157
[axes]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architectural-axioms.md
[domain]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/motivation/principle/architectural-axiom/b8cafe3cf5904d2bb9a9767260fddf78.md?plain=1#L293-L331
[f-group]: https://hl7.org/fhir/R5/group-definitions.html#Group.membership
[forward]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architecture-authoring-praxis.md?plain=1#L835-L896
[f-relative]: https://hl7.org/fhir/R5/relatedperson-definitions.html#RelatedPerson.patient
[representative]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-role/ca4ae4c178eb488d98118db7773b2127.md?plain=1#L59-L63
[p4]: 04-proposed-architectural-amendment.md
[strategy]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/course-of-action/f601fe1f39a3447f8e9fb2cc4ffe9dee.md?plain=1#L63-L104
[place]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/9ee4df4d76864bb1ac90fe1077c56c6f.md?plain=1#L197-L207
[device]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/25c1b751956446cea17065b6254419d5.md?plain=1#L197-L207
[arrangement]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/cb7ac98f62aa4599ba57263338cb8b3c.md?plain=1#L197-L209
[practitioner]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/4e8f2bd581a5418889813cf7ee414750.md?plain=1#L197-L211
[f-role]: https://hl7.org/fhir/R5/practitionerrole-definitions.html#PractitionerRole.practitioner
[provider]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-role/7e85b6b2c65a4e038e11711a4c7f7c60.md?plain=1#L59-L63
[f-service]: https://hl7.org/fhir/R5/healthcareservice-definitions.html#HealthcareService.providedBy
[device-assoc]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/303f8586953d450d8d82d3d5f76e488a.md?plain=1#L197-L207
[offering]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/441b0891822f4add834ea930c3fe58b7.md?plain=1#L197-L207
[provision]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/8d41e9fb6a164deb93afb5fc4c671e10.md?plain=1#L197-L207
[delivery]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/4627ee33845744f2ae2e10c84e313755.md?plain=1#L197-L207
[referent]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/3eeecceef60b40a68b9d2ca3376fbe92.md?plain=1#L312-L320
[multitwin]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/02d0af4102014099966b84c57abf4d90.md?plain=1#L143-L151
[models]: 06-independent-architectural-challenge.md#3-competing-model-comparison
[rules]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architecture-authoring-praxis.md?plain=1#L738-L797
[client]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-role/3b90ebcc858e4b0685c7950ceeb8f3fd.md?plain=1#L59-L63
[subject-role]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-role/ada564bbff80416aa661a1d2cde705f4.md?plain=1#L59-L63
[patient]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/e92ea15616ea43c9a1d698e34ed1376b.md?plain=1#L197-L213
[patient-role]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-role/0d4ad18a7472447ebcd30619b37dce39.md?plain=1#L59-L63
[registration]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/26c72794993044af98b5329b8b14ae89.md?plain=1#L197-L212
[professional-role]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-role/0b5544e3d9d741b39607a5e61d79049f.md?plain=1#L59-L63
[person]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/1163ffac87814f319578ef5cb95dcd4d.md?plain=1#L197-L209
[collab]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-collaboration/f748b6d3b83c4591a721f773a3f372be.md?plain=1#L59-L65
[correspondence]: ../../candidate-composite-revision/05-correspondence.md
[collaboration]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/business/BusinessCollaboration.java
[actor]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/business/BusinessActor.java
[archi]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/archimate-model-mapping.md?plain=1#L58-L84
[edges]: ../../candidate-composite-revision/06-relationships.md
[handover]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/438fc5e1b7b649d0887c5c4137806932.md?plain=1#L315-L323
[unfinished]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/3ab594b4324e49288dd32f62f57e0b13.md?plain=1#L143-L151
[contributions]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/a859caf7371647ddaf56271681553bb0.md?plain=1#L143-L151
[reassignment]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/1714110f727b46a38297fefb13af5004.md?plain=1#L143-L151
[chat-work]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/c62c8e502662468e88935b6a365b60fc.md?plain=1#L143-L151
[f-team]: https://hl7.org/fhir/R5/careteam-definitions.html#CareTeam.participant
[twin]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/3f64d339648246e99e8866c8089f8960.md?plain=1#L513-L562
[behaviour]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/a26f06d66bec4981b266e202c46a9afb.md?plain=1#L483-L514
[cross]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/b2708d6c7d964377901016145454fed1.md?plain=1#L143-L151
[agora]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/d1c4053e68384080b8eb79d2008632ba.md?plain=1#L2367-L2401
[themis]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/899d34ec491948b68aad09e507dea6d1.md?plain=1#L3055-L3077
[g01]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/design/offline-design/DRP-Ergon-Authorisation-and-Identity-Delegation.Final.001.md?plain=1#L34-L100
[dok]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/d739c75dffe2453081735710b285f03b.md?plain=1#L359-L399
[assure]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/motivation/requirement/bbb7438e78604308abba93afc14f4e2e.md?plain=1#L267-L277
[clinical]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architecture-authoring-praxis.md?plain=1#L586-L600
[aspects]: ../../candidate-composite-revision/04-aspects.md
[history]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/a37ef85b86bb4ab19960a721c4bc88e2.md?plain=1#L315-L323
[origin]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/f8380437093b41a0a8fdd1f198d7bf42.md?plain=1#L642-L650
[assembly]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architecture-authoring-praxis.md?plain=1#L530-L558
[element]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/Element.java#L22-L201
[relationship]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Relationship.java#L13-L75
[assignment]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Assignment.java
[aspect]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/DataConceptAspect.java#L12-L78
[refs]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/InternalReference.java
[iuref]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/operations/entity/datatypes/InformationUnitReference.java#L10-L79
[iuclass]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/InformationUnit.java#L25-L69
[content]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/datatypes/Content.java#L11-L82
[digest]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/ElementDigest.java
[maps]: ../../candidate-composite-revision/07-transformations.md
[iu]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-object/10284034c8534b639284386b064f2c54.md?plain=1#L396-L456
[successor]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/InformationUnit.java#L372-L400
[metadata]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/datatypes/InformationMetadata.java#L8-L34
[authority]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-object/f3bd4181bb394db8a505705b03972cea.md?plain=1#L142-L195
[definition]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/1d6d4c3a2df440be94262855fa6564eb.md?plain=1#L197-L207
[task]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/c43139289cb649b4836521a96a51604c.md?plain=1#L197-L230
[undertaking]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/30f4deffcd694f07bf54b2b192695d4f.md?plain=1#L197-L232
[outcome]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/08d8ee19a30f418f9d5bc497ced0d1ef.md?plain=1#L197-L263
[pragma]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/workflow/entity/Pragma.java#L10-L53
[pragma-acceptance]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/design/register/software-0.1.0/hcrl-software-0.1.0-012.complete.md?plain=1#L50-L66
[prag-recovery]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/design/register/1.1.29/hcrl-1.1.29-001.complete.md?plain=1#L176-L194
[framework]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/design/offline-design/DRP-Harmonia-Undertaking-and-Execution-Framework.Draft.000.009.md?plain=1#L31-L75
[f-task]: https://hl7.org/fhir/R5/task-definitions.html#Task.intent
[p2]: 02-increment-3b-composite-reassessment.md
[p3]: 03-attribute-disposition-matrix.md
[patientjava]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/Patient.java#L105-L153
[ptest]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/PatientCompositeTest.java#L63-L81
[pat-sample]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/HealthcareCompositeFixtures.java#L95-L139
[f-patient]: https://hl7.org/fhir/R5/patient-definitions.html#Patient.active
[rolejava]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/PractitionerRole.java#L64-L124
[rtest]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/PractitionerRoleCompositeTest.java#L67-L77
[encjava]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/Encounter.java#L601-L627
[encounter]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/fb464349f13b41c4ae9920a743fc6c12.md?plain=1#L282-L301
[enc-sample]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/HealthcareCompositeFixtures.java#L180-L228
[f-enc]: https://hl7.org/fhir/R5/encounter-definitions.html#Encounter.participant
[planjava]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/CarePlan.java#L598-L617
[plan-sample]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/HealthcareCompositeFixtures.java#L238-L281
[f-plan]: https://hl7.org/fhir/R5/careplan-definitions.html#CarePlan.activity
[pin-sample]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/HealthcareCompositeFixtures.java#L288-L292
[ctest]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/CompositeFhirCorrespondenceTest.java
[contradictions]: 06-independent-architectural-challenge.md#fatal-contradictions-in-the-strong-reading
[f-condition]: https://hl7.org/fhir/R5/condition-definitions.html#Condition.subject
[correct]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-process/72f3c63da45d44868579a3bb15d1568c.md?plain=1#L499-L536
[notes]: ../../hcim-increment-3b-implementation.md
[i1]: ../../review/hcim-increment-1/06-acceptance-closure.md
[i2]: ../../review/hcim-increment-2/18-acceptance-closure.md
[i3]: ../../review/hcim-increment-3a/04-acceptance-closure.md
[iub]: ../../hcim-iu-boundary.md
[readiness]: ../../candidate-composite-revision/09-readiness.md
