# Independent architectural challenge · Participant and Digital Twin

14 December 2026 · Advisory report for the Harmonia Solution Architect · Increment 3B remains unaccepted

## 1. Executive verdict

**MODIFY. Participant is useful as a shared description of a business context. It is unsuitable as the foundation of every Digital Twin.** A Twin coordinates activity for a particular managed real-world entity. Its association with that entity has to survive execution changes and support accountable correction. An Actor–Role–Assignment composite cannot supply that association on its own.

Consider a healthcare worker known before credential verification, later appointed twice, who also receives care. The workforce identity predates both appointments. A finding about the first appointment must still name it exactly. The clinical record requires a separate subject context, purpose and access decision. Making an Assignment compulsory either loses the initial workforce identity or invents a role allocation.

**Model C, Contextual Identity, is strongest where a business authority can attest continuity independently of any allocation.** Reuse the domain identity and link evidenced Assignments, possibly none. Where only the allocation is identifiable, Model B's relationship suffices. Model A can describe one fully evidenced binding. Its additional key needs an independent reason to persist or end.

**In R1/R2, Harmonia coordinates activity around clinical work. Clinical allocation and execution are outside those releases.** A future release could explicitly authorise both. Participant identity need not change if clinical authority, work, performance and independent assurance remain separately attributable. The verdict turns on continuity of identity across changing mandates.

**For 3B, settle what each composite identifies, how another claim cites the right occurrence, and which source assertions justify each inference.** No new superclass, execution framework or universal Participant identifier is justified by this review.

## 2. Evidence and architectural assumptions

### Standing of the evidence

| Evidence | Weight in this assessment |
| --- | --- |
| HCIM [Increment 1][i1], [Increment 2][i2], [Increment 3A][i3] closures | Accepted with qualifications. F01 requires endpoint roles and explicit meaning where mandated before verified use. F02 requires fixed historical evidence. F03–05 retain obligations for distinct participants, inspection hooks and tests. Contextual period, leap-second and contained-reference checks remain with their validators. Digest Q2 and O1–O4 still govern disclosure, vocabulary, interchange, projection and integration. |
| [HCIM decision register][directions], [relationships][edges], [transformations][maps] and [IU boundary][iub] | Apply the direction column, particularly D02, D05–07, D09, D12–16. DR-1–5 expressly accept the Digest amendment. Illustrative healthcare mappings and the reserved D03 integration matters have no comparable disposition. |
| Participant [assessment][p1], [3B reassessment][p2], [field matrix][p3], [amendment][p4] and [open decisions][p5] | Hypotheses under challenge, including the premises declared settled in 05. [3B implementation notes][notes] and Java sources show representational possibilities and omissions. |
| Harmonia RAD 1.1.42, revision `a8a4436a83f05727d61859a57ed8a4223dc03f69` | Apply the [axioms][axes], [information rules][rules], established Topic meanings, [entity coordination decision][strategy] and [independent assurance requirement][assure]. E and B numbers identify capabilities and features by catalogue ID. They state required semantics without proving delivery. |
| [DigitalTwin][twin], [Behaviour][behaviour], [Dokimasia][dok] and [Agora][agora] | Use the bounded U02/U19 execution decisions, assurance separation and U16 collaboration baseline. The Step-B application design retains candidate standing. Use incorporated [Themis authorisation][themis] and [G01][g01] within their decided scopes. No reliance on a proposed runtime API. |
| Solution Architect clarification for this assessment, 14 December 2026 | The clinical allocation and execution restriction applies to R1/R2. Future governed clinical work is an extensibility test. No future capability or implementation is authorised here. |

Static review of `feature/hcim-candidate-model` at `aea3517de827462a23f689a0795f071d0b49ac78`. Tracked sources match the 3A closure checksum. With the untracked 3B classes and tests, the complete `src/` checksum by the same procedure is `8abfee7e4cf80ced1f6e8d6f598f373280ad0630d9d94d63a21926d863d80eba`. The five proposals and 3B notes were also untracked. HEAD alone cannot reproduce this review. No acceptance tests were run. R5 checks used the local `hl7.fhir.r5.core#5.0.0` StructureDefinition snapshots, with package digest as in [02][p2].

### The distinction that changes the result

The enduring [Person][person] can be the subject of healthcare information without actively receiving care. The [Patient information context][patient] permits precisely that. The [Patient Business Role][patient-role] concerns active care. [Information rule 8][rules] explicitly separates Healthcare Subject from that Role. An endpoint called *subject* supplies no evidence of role fulfilment.

Likewise the [Practitioner][practitioner] can be known before verification and independently of any organisational assignment. The [Practitioner Business Role][professional-role] entails professional qualification, certification or registration. Statutory [Registration][registration] is an external assertion. A narrower “enrolled” or “workforce member” Role might be evidenced in a particular service. Defining it from the existence of the very record it is supposed to validate would be circular.

The [coordination decision][strategy] says entity-specific activity **should** go through the managed entity's Twin absent an explicit architectural reason. A managed bed supplies a counterexample to any universal Participant requirement. Even for a Patient, two source records establish neither two entities nor two Twins. [E05.07.01.F03][identity] requires entity continuity across roles. [E05.07.08][referent] distinguishes the referent from its Twin and fulfiller. [F05][multitwin] requires distinguishable contexts without prescribing a one-to-one mapping.

[AX-18][domain] expressly allows the architecture to assign domain authority to Harmonia. The [clinical-work boundary][clinical] and [Twin strategy][strategy] describe what coordination itself permits. The release scope above comes from the Solution Architect. Keep three decisions distinct. The architecture assigns responsibility for a class of work. An Actor holds a Business Role. An authorised performer undertakes a particular task. Each requires its own evidence.

### What HCIM can actually identify

* [Element][element] supports optional root-scoped keys. Complete-root validation rejects cycles, repeated containment, duplicate keys and unresolved local references. It cannot corroborate an external target, endpoint kind or historical validity. `relationships()` returns directly owned edges. [CompositeBusinessElement][composite] adds no fields. It is a sibling of [BusinessActor][actor] and [BusinessRole][role]. Inheritance supplies no right to act.
* [Assignment][assignment] is a [Relationship][relationship] Element with fixed, non-null reference endpoints. Endpoint roles, meaning and effective period are optional in construction. It has no automatic occurrence key or issued mandate number. Interpret a business identifier by issuer, purpose, subject and period. Equal endpoints or a repeated number alone cannot establish occurrence identity.
* [DataConceptAspect][aspect] permits repeated coded claims on a bearer, each with at most one context and one evidence reference, effective period and assertion and assessment times. It cannot establish observer knowledge, adjudicate authority or preserve a correction chain by itself. [ElementDigest][digest] is immutable per Element, possibly empty. Keep unique non-negative sequence numbers in semantic order, including gaps, repeated values and exact Topic versions. Changing a Digest requires a successor Element. It supplies neither identity nor lineage and does not aggregate children or automatically populate an IU Digest.
* [Information Unit][iu] governance applies to the whole representation. D02 requires one managed root per IU and one IU per returned result, allowing several results. [Assertion authority][authority] may vary inside a composite despite the single [IU authority field][metadata]. Preserve each source, author, scope, evidence and derivation. If disclosure differs, protect the whole or produce separately authorised results. A view acquires no originating rights by [assembly][assembly].

**Can another root cite a nested Assignment?** Suppose a [PractitionerRole][rolejava] root in IU `U@4` contains two allocations for the same Actor and Role. `Local(x)` can select one keyed occurrence there. Used in Encounter root V it may fail or resolve successfully to V's unrelated `x`. The sealed [reference choices][refs] offer no cross-root child selector. `Snapshot(U@4)` cites the root via [complete Topic, UUID and exact positive Managed Revision][iuref]. Authorised inspection can substantiate a uniquely identified claim under a fixed selection rule. Even for a Patient with just one registration the endpoint still denotes the Patient. `Current` requests a separately authorised read and cannot prove history.

If a Task must **directly** target the allocation across roots, give that allocation independent custody where justified, with its own exact reference and endpoints resolvable from its root, for example Actor and Role snapshots. Avoid a local back-reference or mutually dependent pins. Otherwise keep the occurrence local and limit the claim. A missing, ambiguous or inaccessible historical target leaves the inference unproved. No IU per relationship follows.

Business succession also differs from IU revision. In the [extracted IU class][iuclass] same-UUID revisions preserve the representation. Changing embedded content cannot be assumed to produce `U@5`. A transformed successor such as `Z@1` has another UUID. The [successor helper][successor] records the source IU without its exact revision. Preserve the actual inputs and the business succession claim separately. Neither a new IU nor a new Digest decides whether it is still the same Participant.

## 3. Competing-model comparison

Use **P** for a contextual identity and **X** for a particular Actor → BusinessRole allocation. The comparison grants each model the same HCIM references, independent clinical records and Harmonia services.

* **A · Participant Composite.** Test [04 §2][p4] at its strongest. Each established P has one defining X at a given revision. Derive the Actor and Role from X. References and additional subordinate allocations are allowed. Simultaneous physical containment of all three is unnecessary. Succession is explicitly open.
* **B · Participation Relationship.** X identifies the participation. A Participant view derives the Actor, capacity, terms and evidence from that occurrence. An enduring Person, healthcare subject or professional may still be independently represented outside the view.
* **C · Contextual Identity.** P names an independently established business context with a subject and scope. Link zero or more evidenced X occurrences. Where an act relies on an allocation, select the applicable X or explicit set by authority, scope, time and evidence. An ambiguous selection fails. A mandate, delegation or privilege needs its own basis even when X is known.

| Criterion | A · Composite | B · Relationship | C · Context |
| --- | --- | --- | --- |
| Semantic correctness | Exact for one binding. Overstates a subject or pre-verified professional. | Exact for an allocation. Other meanings stay outside. | Represents enduring context. Requires evidence that the context exists. |
| Identity and time | Distinct key, unresolved survival across X. | New X gives a new participation. Clear history, no identity in gaps. | P can span gaps and overlaps. Needs explicit continuity and historical selection. |
| Twin lifecycle | Attractive single target, susceptible to restart or retargeting on renewal. | Fits coordination bounded to X. Longer obligations need another referent. | Stable target when P is operationally material. Several contexts require disambiguation. |
| Assurance and authorisation | The defining X is convenient evidence. Concentrating decisions here is unsafe. | Precise allocation evidence. No independent grant. | Separates subject and mandate. Stale or overbroad joins are dangerous. |
| Provenance | One snapshot simplifies review but can obscure different authorities. | Shortest path to allocation terms. View needs its derivation. | Separately attributable links. Needs evidence for the joins too. |
| FHIR R5 | Useful for registered cases. Mandatory X excludes legitimate incomplete or unassigned records. | Good appointment source. Insufficient for whole Patient or Practitioner. | Supports independent sources and periods. No automatic resource correspondence. |
| ArchiMate | Sound for true Actor → Role. Composite cannot silently take the Actor's place. | Closest to native Assignment. | Same valid X. Contextual links require separate semantic justification. |
| Implementation complexity | One convenient read, two identities and consistency across replacements. | Lowest for single occurrences. Repeated longitudinal reconstruction costs more. | More lookups, partial evidence and correction paths. |
| Accepted HCIM fit | Composite and owned edges fit. No nested external address. | Existing first-class edge fits. Requires verified qualification. | Existing references fit. No built-in temporal resolver or durable P key. |
| Extensibility | Reusable across evidenced roles. Clinical work can outlast a binding if retained separately. | Additional allocations are simple. Longer-lived work and subjects need independent identities. | Supports changing mandates. Risks adding empty contexts and relying on outdated evidence. |

### When does P earn a separate identity?

**P is distinguishable from its Actor, but a human participation cannot move between people.** One Person may have many contexts. The same capacity may serve many people. A revised role description or replacement X need not end an independently identified healthcare or professional context. A context defined by a specific capacity ends when that capacity genuinely changes.

Ask what obligation or assertion would still name the same context if X ended or were replaced. A clinic may attest a continuing patient relationship between two courses of treatment. Consider the same Person, Role, dates and two consecutive Xs under two histories. In one the clinic renews the relationship. In the other it closes and readmits the patient under a new agreement. All the allocation facts can be identical. Only continuity evidence distinguishes the answers. Without it, leave continuity unresolved.

Renumbering, corrected spelling and a change of record custodian preserve a demonstrated referent. A transfer from North to South ends the North-specific relationship if responsibility really leaves North. South's relationship has its own identity. The wider healthcare subject and professional identity can survive transfer.

If P always changes with X and has no independent claims, removing the extra key loses no business distinction. **B wins that case.** If P can exist without a defining X, the design has C's semantics, even if serialised as a composite. B can also target a separate Patient or Practitioner directly. C should reuse that very identity. Another Participant object would add a second place to correct the same fact.

A source record can precede local Actor resolution, and an attested subject context can precede any Business Role. A verified human P requires reliable identification of the individual in the asserted scope, possibly by an external authority before creation of a local Person. Unmatched, disputed and withheld evidence have different meanings. None alone establishes a verified binding, an empty post, Passive management or permission to act.

**A concrete HCIM limit on C.** The candidate [Patient][patientjava] can contain a Person Actor without a registration. Its demonstrated route to a *shared* Actor uses the registration's source. Remove X and an unlabelled external reference cannot prove which Person is the subject. A separately evidenced, directed [Association][assoc] between exact Patient and Actor roots can express the subject link under the relationship contract. That requires a defined predicate, endpoint checks and authority. The current Patient has no named external subject binding. C is structurally feasible, with a real gap in this slice.

## 4. Eight scenario assessments

Each case fixes the facts, owners and times for all three models. **Supported** credits only the named distinction, using the semantics and reference mechanisms above. **Limited** identifies a missing fact or rule. A contradiction is a failure. Evidence for business continuity, where stipulated, comes from the named authority. No model gets credit for implementing historical resolution, transfer, work correlation or R5 conversion.

### 4.1 Two concurrent Patients at different organisations

North and South independently attest care relationships for one Person H. Both issue medical record number 42. Both attest an actual Patient Role allocation, with overlapping intervals. North later ends its allocation. Each clinic controls its own record statements. Neither can end the other's relationship.

| Model | Result |
| --- | --- |
| A | **Supported for the overlap.** Two separately identified composites, each deriving H from its own keyed X and both citing the same Actor snapshot, distinguish North from South. Closing North's X leaves South intact. Whether North's P survives is open in P02. |
| B | **Supported for the two allocations.** XN and XS have different occurrence identities, scope and terms despite identical endpoints. North's view ends with XN. A renewed X cannot itself identify a continuing North relationship. |
| C | **Supported for the two attested contexts.** PN and PS share H and cite XN and XS separately. End XN alone. Retain PN during a gap only on North's continuity evidence. If the inputs were merely two records, the count of patient contexts would remain unknown. |

[PatientCompositeTest][ptest] demonstrates the shape `Snapshot(Person) → Local(Role)` without a contained Person. In the [fixture][fixtures], lines 71–80, 95–139 and 288–292 give the registration no key, put an activity period on the Role and derive UUIDs from concept strings alone. Calling its helper twice for “Patient” at revision 4 yields identical references. This fixture cannot demonstrate the distinction above. [Patient][patientjava] lines 105–153 and 477–479 permit inconsistent person, role, registration and custodian claims.

### 4.2 A chronic Condition spans participation

A clinician records a Condition for H in 2024, reporting onset in 2022. Care at North lasts from 2024 to 2025. A 2026 clinical assessment confirms persistence and revises onset to 2021. North received the original assertion in 2024. South first receives the history in 2026. A Twin activated in 2026 reads a different evidence set from a 2024 review.

**Was onset by the end of 2021 supported?** North's 2024 record gives no support for such an early onset. The corrected 2026 account does. South cannot claim knowledge in 2024. Even North's receipt does not prove a particular Behaviour read it. Reconstruct the allocation effective at the event, the source version, acquisition by that observer and actual input to that execution separately. Apply present disclosure controls. Missing acquisition or execution evidence leaves that answer unknown. See [E01.02.04][history] and [E01.03.02][origin].

| Model | Result |
| --- | --- |
| A | **Supported for clinical independence.** [01][p1] expressly keeps the clinical assertion about H separate. The 2024 P identifies the recording context. Requiring a complete P at onset would fail, but A need make no such claim. |
| B | **Supported for clinical independence.** Retain the external clinical assertion and X's historical terms separately. The view can establish the 2024 allocation only. Clinical continuity resides with the independently identified subject and condition. |
| C | **Supported for separate histories.** A continuing subject context may link both versions and the 2024 encounter without a 2022 allocation. The clinician controls the correction. Neither ending P nor quiescing a Twin abates disease. |

[Condition.subject][f-condition] requires one Patient or Group. Preserve it even if unresolved, plus required clinical status, original onset and abatement choices and precision, recorded date and creation encounter. A Person association alone cannot supply the R5 target. In all three models, reconstruct past participation from the dated allocation and fixed evidence. Keep the independently attributable clinical assertion and any evidenced link to H outside the participation. Neither registration nor discharge changes onset or abatement. No model derives observer knowledge from an effective period, missing end, IU revision order or Twin uptime.

### 4.3 One Practitioner is also a Patient, RelatedPerson and system User

H has overlapping clinical appointments, Patient registration, a family relationship to Patient J and an account under a system-use agreement. H receives care at noon while still holding all four capacities. A proxy mandate for J expires at 17:00. The identity provider controls H's credentials, the mandate issuer controls representation and the treating clinician controls care facts. [Kinship and legal representation][family] require separate evidence.

| Model | Result |
| --- | --- |
| A | **Supported for concurrent allocations, limited for kinship.** Four composites can share H if four genuine allocations exist. Neither a login nor kinship alone establishes one. Even an X for “support” fails to identify J without an explicit relationship. |
| B | **Supported for the evidenced roles.** End the mandate on its own terms. Retain H, the family association to J, workforce identity and account separately. A projection of X alone loses the ongoing kinship and any professional identity between posts. |
| C | **Supported for distinct referents.** Use the patient and workforce identities and H's relationship to the Person behind J. Preserve the separate designation of Patient J. Use a system participation only if independently established. Credential replacement changes no human identity. End proxy use at 17:00 even if all four contexts continue. |

[Themis][themis] selects one eligible AuthorisationRole per Passport. Changing the selected Role revokes the previous Passport and requires another. Concurrent business capacities confer no combined privileges. Verify clinical privilege, operational privilege and access to H's own record separately.

### 4.4 Passive external specialist in managed care

An external service attests specialist S's appointment and supplies S's signed opinion at noon. It retains responsibility for managing S. Harmonia coordinates the managed patient's care-related operations. The author attests the opinion. A 09:00 directory listing alone would prove neither authorship nor performance. Under [AX-13][axes] Harmonia can govern the ingested representation without taking over the participation or controlling the sender's copy.

| Model | Result |
| --- | --- |
| A | **Supported for this appointment.** The external X together with the management evidence permits a Passive P without a local specialist Twin. Remove the appointment evidence and even a valid author and opinion require attribution outside the mandatory composite. |
| B | **Supported for the appointment.** Cite the external X and the opinion separately. Expiry ends that allocation. If only the opinion survives, retain its author directly. The patient's local care obligation continues. |
| C | **Supported for representation.** Link the known professional and actual opinion to the patient context, adding X only if supplied and verified. External management persists through local use. Local custody of the opinion creates no duty accepted by S. |

The 3B [PractitionerRole][rolejava] permits one optional practitioner designation beside multiple allocations without enforcing their correspondence. The [empty case][rtest] passes even with no Role. It proves neither vacancy nor the existence of an offer. Even an explicit unfilled offer differs from Harmonia's [PractitionerRole binding][arrangement] to an actual Practitioner.

### 4.5 Passive becomes Active, then reverts

Harmonia accepts management of S's coordination for service L effective at 10:00. Evidence reaches the processing context at 10:20. At 16:00 responsibility returns externally while an accepted follow-up remains open. S and the appointment continue. Active and Passive describe who manages this scope. Neither classifies the Person globally. No complete transfer protocol was found.

| Model | Result |
| --- | --- |
| A | **Limited.** The same P and X can persist. Dated aspects on P can cite the decisions. A single flag on the whole person would extend management to other services and erase the 10:00–10:20 knowledge gap. |
| B | **Limited.** A separate determination can name this X while it lasts. Replacing X breaks the view. The decision cannot extend to a successor or a wider professional context by implication. |
| C | **Limited.** An independent decision about P and L survives an unrelated roster edit. The same P can be Active here and Passive elsewhere. Neither P nor an aspect proves that the new manager accepted outstanding work. |

The 10:20 evidence can correct the historical account without proving authority was established for a 10:10 action. Withhold affected actions on missing or contested evidence. Coordinate on demand once authorised. Reconcile, retain or explicitly transfer obligations on exit. Ordinary quiescence can occur while Active. A [failure halt][recovery] leaves queued inputs pending and requires authorised administrative resumption. A new management assertion cannot resume a halted Twin.

### 4.6 Assignment replaced with work, findings and conversation outstanding

A reviewer accepts undertaking F1 of work W under X1 at 09:00. An assurance finding and an Omilia discussion refer to F1. X2 replaces X1 at noon. At 13:00 a message reports action at 11:50. Compare action at 12:10. Only the former falls inside X1. The latter requires another basis. Neither report proves who acted.

| Model | Result |
| --- | --- |
| A | **Supported for history, limited for continuity.** The old P snapshot and unique defining X1 can support attribution. The current P alone cannot. A new P per X loses the continuing target. Reusing P without retained versions hides the change. |
| B | **Supported for attribution.** Directly cite independently governed X1 and its terms. X2 has a new identity even with identical endpoints. W preserves the obligation across the break. The view alone cannot show a continuing professional context. |
| C | **Supported for attribution and evidenced continuity.** Retain the professional P on reappointment. Cite X1 separately for F1. For a different incumbent use that person's context and X2. The position can continue. The old performer identity stays with F1. |

[E06.09.07.F04][reassignment] requires the previous party and reason. Changing X does not reassign W. A governed reassignment records its own effective time and responsibility. Correlate the reply to F1 before adjudicating it under current policy. Keep the work owner's original acceptance and purpose, the independent assessor's finding and basis, and Agora's speaker, dialogue and time separately traceable to the original context. A name match cannot discharge a successor.

### 4.7 Dispute, correction, merge and later unlink

On Friday an identity authority contests Monday's identity link. Separately, a role issuer withdraws a role assertion effective Tuesday. Distinguish a spelling correction, an incorrect match to another human, and two records for one human. [Person correction][correct] places originating person merge and unlink decisions outside Harmonia. Harmonia verifies applicability, preserves history and applies and communicates consequences.

| Model | Result |
| --- | --- |
| A | **Limited.** A spelling change leaves the binding. A wrong Actor invalidates the defining claim. Reconstruct a corrected edge with lineage, preserving the disputed original. Reusing its P for another human silently changes the subject of earlier evidence. |
| B | **Supported for qualifying X, limited for identity repair.** Keep the original X. Fixed endpoints require a distinct corrected assertion for a different target. A person merge cannot collapse two appointments or choose a surviving clinical record. |
| C | **Limited.** Preserve P for a demonstrated correction to the same real context. Suspend reliance on a contested link. Where another human was involved, separate the affected contexts and record correction or successor evidence. P supplies no merge authority. |

After a confirmed duplicate merge, preserve both prior references and the evidence of equivalence, so a later unlink can identify affected decisions. Keep Wednesday's original reliance on the mandate distinguishable from Friday's account of Wednesday. Reassess disclosure, open work and Twin associations individually ([E05.07.05][unlink], [E05.07.08.F03][correction]). Hold unsafe routing while unresolved. No automatic union of grants, Twins, rooms or clinical histories follows.

### 4.8 Clinical work across Behaviour, Omilia and governed processing

**R1/R2.** In §4.6 the clinical service determines that report D needs review, assigns responsibility and retains clinical oversight. Its reviewer undertakes W. Harmonia neither allocates nor executes that clinical work. A Patient Twin Behaviour can originate the operational Task of coordinating the review. The human review is a To Do. The generic Task information family can describe both. The restriction applies equally to A, B and C and carries no weight against their extensibility.

1. **Initiate.** Under [U19][behaviour] a Stimulus enters the specific Twin's single queue for Stimuli and Effectors. Interested Behaviours execute serially. Each Behaviour gets an identifiable input and runs through Praxis and Pathway with one Ergo. Mneme loads fresh Context after the previous save on the normal path. Preserve D's exact version, requesting authority, purpose, subject, responsible party and applicable mandate with the work. Resolve Twin-relative references where the receiver requires explicit ones. [Behaviour outputs][egress] allow ActionableTask and Pragma.
2. **Publish.** Hand off through Petasos. Authorise processing and release separately. Agora controls publication and membership. Omilia operates the collaboration experience. Publication establishes neither [acceptance nor commencement][accept]. Preserve the external service's evidence of F1. Keep the coordination obligation recoverable without holding an Ergon open.
3. **Capture.** In the [report-review example][capture] Omilia.Server exposes “Report Reviewed” to Agora through its Application Services API. Only a defined interaction may derive a Communication IU and/or Pragma. Attribute it to the original dialogue event, speaker and time. Agora keeps native dialogue. The report stays with its source authority. Ordinary chat, membership and acknowledgement confer no access grant or reassignment power ([E07.02.08.F03][chat] and [F04][chat-work]).
4. **Reconcile.** Return via Petasos to governed processing. Check current authority, the work, undertaking, [reporter and claimed performer][reporter], original entity and mandate, action and receipt times. Reject a mismatched context. Handle duplicates and late reports under policy. Retain conflicts for review. Any input for the same Twin rejoins its queue. Fresh Context cannot replace the original evidence. A report can remain pending. Even an accepted result proves neither information commitment nor independent assurance ([E06.09.03][correlate], [.05][fulfil], [.07][duration]).

**Future release, conditional on explicit authority.** Keep D, the patient and the collaboration path fixed. Suppose the architecture assigns Harmonia responsibility under a governed protocol to originate W through Behaviour, allocate W to an eligible reviewer and execute a specified clinical check on D through Behaviour. A grant to allocate alone would leave execution outside its scope.

* **Allocation.** W can exist before anyone accepts it. [ActionableTask][task] permits [zero undertakings][undertaking]. Preserve the protocol version, accountable decision-maker, patient, report version and original intent. Check the allocator's authority, the reviewer's [clinical privileges in this setting][privilege] and [eligibility at assignment and acceptance][allocation]. A defined Omilia action can request acceptance. Only the [governed result][confirmation] confirms it.
* **Execution.** Check the executing process's own authority under [G01][g01], the protocol's safety conditions and the exact input before acting. If D has been corrected, establish which version may safely be used. Attribute the check, time and result to that process. Keep the reviewer's F1 distinct. [Twin progression cannot attest human performance][performance]. Preserve the evidence for clinical outcome, durable commitment and [independent assurance][assure] separately.

**Failure test.** Suspend the reviewer's clinical privilege at 11:45 while X1, the Passport and room membership remain valid. For an act at 11:50, the 09:00 acceptance cannot override the suspension ([B08.03.04.F03][expired]). Withhold the affected action and route the open obligation for accountable reassessment. A 13:00 reply reporting an act at 11:40 requires evidence of authority then and permission to process it now. Preserve [critical-result follow-up and deadlines][followup] and [safety escalation][escalate] throughout.

| Model | R1/R2 coordination | Future clinical allocation and execution |
| --- | --- | --- |
| A | The subject and reviewer are addressable when both have evidenced bindings. Their snapshots alone cannot distinguish two reviews. | **Conditional fit.** Keep the defining X as context and cite W, F1 and the authority for each act separately. No redesign for bound cases. A patient with no evidenced X still requires a different subject target or relaxation of A's completeness rule. |
| B | X1 identifies the original role allocation. Keep W and the patient independently identifiable after X1 ends. | **Conditional fit.** A new undertaking can cite X2 while W retains F1 and X1. This works with independent work and subject identities. Making work follow the current X would lose the original responsibility. |
| C | Patient and professional contexts persist across evidenced replacements. W and F1 distinguish concurrent reviews. | **Conditional fit.** Keep P stable, select the applicable X when required and decide authority per act. No change to the identity contract. A stale privilege lookup would still admit the wrong reviewer. |

**Evidence limit.** [Pragma][pragma] identifies an originating occurrence, undertaking concept, producing component and exact input. Two reviews of D may have different IDs. Neither tells which review an unqualified “Report Reviewed” answers. No model demonstrates end-to-end execution. The future mandate, validated safety controls, capture criteria, durable correlation, recovery and reference resolution remain open. The comparison establishes which identities and boundaries could be retained.

## 5. Fundamental contradictions and risks

### Fatal contradictions in the strong reading

1. **Mandatory X for every healthcare or professional identity.** Harmonia recognises both identities without the alleged allocation. A family relationship can also survive the loss of legal authority. The [ArchiMate mapping][archi] supports Actor → Role for an evidenced allocation. Naming a relationship endpoint “subject” does not make it a Business Role. The composite has no native Actor semantics. ArchiMate export still requires checking actual endpoint pairs, especially relationships involving another relationship.
2. **Treating P as a sufficient Twin or security identity.** Two authorised service contexts for the same P could require isolated work. A return addressed only to P cannot choose the correct queue. If one stops, sending its pending work to the other would defeat [E06.02.05][workflow]. Preserve a separate Twin identity, intended referent and applicable scope across activation, failure and correction. Neither P, X nor room membership grants access.
3. **Assuming authority from participation or allowing sole self-assurance.** [AX-18][domain] requires explicit assignment of domain authority. A Participant binding, Active management or Task publication alone cannot grant it. Even when authorised to act, a Behaviour that missed a follow-up cannot be the sole judge of its own performance ([REQ-FND-005][assure]). [01][p1] already recognises independent owners. The risk arises if “belongs” displaces their authority.
4. **Direct cross-root targeting of a nested X.** Impossible under the reference contract in §2. Fatal only to that representation claim. [04][p4] correctly allows independent custody when direct citation matters.

| Concern | Proper Twin responsibility | Authority that must survive the Twin |
| --- | --- | --- |
| Assurance | Supply observations, request assessment and react to findings. | Dokimasia coordinates independent assurance. For workflow, Praxis supplies the basis and Journey the observations. Insufficient evidence stays inconclusive. Originators produce provenance. Dokimasia manages it. Kleio retains audit. These records are distinct. |
| Tasking | Coordinate entity-specific work in R1/R2. A future Behaviour may undertake expressly authorised clinical steps within their safety limits. | [ActionableTask][task] identifies work. [Zero or more undertakings][undertaking] have execution state. [TaskOutcome][outcome] resolves the work under its outcome policy. Energeia owns Praxis and Journey, Ponos governs execution, Mneme manages active Context and Pragma, and Mnemosyne establishes authoritative durable state. |
| Concept | Interpret governed information relative to the referent. | [Information Concept][concept], terminology, an aspect on a bearer and the undertaking Topic of a Pragma mean different things. No authoritative definition of a general Twin-owned “Concept” was found. Leave any additional meaning unresolved. |
| Contextual Intent | Interpret the originating purpose and constraints for this action. Retain any authorised change with its time and evidence. | [Care intent][intent] may span episodes. Plan author, task requester and delegator can differ. Agora controls publication intent. Themis judges ACCESS, CHANGE and FORWARD separately. A current Twin preference cannot reconstruct earlier intent. |

Under [G01][g01] an Ergon uses its own processing identity with checks before processing and release. Delegation identifies the caller for evaluation. Providers enforce decisions against trusted facts and applicable exact IU requirements. Denial and unavailable authority both withhold access and remain distinguishable. Historical permission confers no present grant. [Themis][themis] R1/R2 evaluates only explicit universal temporal and location policy bounds. It cannot settle clinical eligibility at a past site by itself.

### Correctable weaknesses and projection limits

**R5 fidelity is possible for evidenced subsets only.** The [correspondence test][ctest] checks a disposition table and representative values. It establishes no transformation. No 3B Practitioner, RelatedPerson or User composite was supplied. Preserve native content under AX-02/03, including source base, type, id, version, issuer, original Reference, group and occurrence. Separate replay, independent interpretation, semantic equivalence and authorised new issuance through Pylai. Withhold unsupported projections.

| Projection | Counterexample or constraint |
| --- | --- |
| [Patient][f-patient] | Preserve reported demographics even after correction. `active` concerns record use. `managingOrganization` names at most one record custodian. Neither selects X. 3B defers typed, directed Patient or RelatedPerson links and cannot express multiple birth. Animal subjects exceed the human contract. |
| [Practitioner][f-pract] and [PractitionerRole][f-role] | Preserve the required qualification code in each group and issuer and period where supplied. PractitionerRole permits zero or one designated practitioner. A list of allocations cannot choose one by order. Preserve site and service groupings and separate non-adjacent terms as R5 advises. The candidate lacks the service list. |
| [RelatedPerson][f-relative], [Person][f-person] and User | `RelatedPerson.patient` must identify J in §4.3. Preserve relationship and period when supplied. Person link assurance qualifies a match only. No general User-to-Practitioner correspondence follows. |
| [Encounter][f-enc] | Require status, actor or type per group (`enc-1`), and location per stay. A participating Patient or Group must also be the subject and have no participant type (`enc-2`). Subject alone permits a case conference without attendance. |
| [CarePlan][f-plan] | Require status, intent and subject. A custodian is responsible for the plan. Contributor and performer may differ. A performed-only activity is representable in R5 but [3B Activity][planjava] requires local work. |

In the [fixture][fixtures] lines 197–227 a directory composite is both the source of a triage Assignment and its evidence. An R5 PractitionerRole reference is legitimate as a designation. It establishes neither a BusinessActor endpoint nor actual attendance. [Participation.role][encjava] cannot distinguish two occupants. The 10:05 stay end also exceeds the 09:52 encounter end. Preserve and investigate both times. Lines 238–281 cite the directory as “responsible-role” for two activities. Only one links to the goal. Neither the directory nor plan custody identifies an accountable individual for either request.

### Acceptable trade-offs

Local custody costs less when review of one snapshot suffices. Independent custody allows narrower disclosure and direct citation at the price of additional authorised reads and potentially unavailable evidence. C also costs a separate continuity decision. B avoids it for single allocations. These costs justify restraint. They cannot justify fabricating X or choosing today's incumbent for yesterday's work.

## 6. Thirteen-decision disposition analysis

The numbers follow [05][p5]. **Architectural** changes what a consumer may infer. **Derived** follows once identity and evidence rules are chosen. **Mixed** separates that choice from its expression. All dispositions below are recommendations.

| Decision | Nature | Recommended disposition |
| --- | --- | --- |
| P01 · Specialisation | Derived after P02–03 | Decline universal substitution. Reuse Participant semantics on a domain composite where the identity test holds. Keep the field-free base. Java inheritance, grouping and inspection hooks follow from the chosen claims. |
| P02 · Identity | Architectural | Require the independent continuity test in §3. Distinguish a corrected assertion about one occurrence from renewal that creates a new allocation. Allow concurrent Xs and select explicitly per claim. Transfer across the defining scope creates a new P. |
| P03 · Completeness | Architectural | Require a human subject for the human Patient, Practitioner and relative. Distinguish a human User from a participating external System. Handle Group and non-human designations on their own terms. Keep unknown, redacted, disputed and unfilled distinct. |
| P04 · Custody | Architectural | The applicable identity authority establishes Actor continuity and the role authority establishes capacity meaning. Keep X once with its attested terms. Choose local review or independent targeting per §2. Clinical and management attestations remain attributable individually. |
| P05 · Person facts | Mixed | Retain source spellings, classifications and periods. Keep shared personal assertions under their source authority and governed correction process. A typed Person or subject-linked demographic record is an implementation choice. Preserve contextual preferences separately. |
| P06 · Registration | Architectural | Determine whether the issuer identifies a record, a subject relationship, a statutory assertion or an actual allocation. Preserve status, identifiers and custody at that scope. Only evidenced allocation warrants X. No default delivery or eligibility. |
| P07 · Management | Architectural boundary, operational detail deferred | Require explicit scope, responsible authority, validity and evidence for reliance. Withhold managed action on conflict. A decision reference can suffice. Active status grants no clinical authority. The actual transfer authority and cutover rules remain unresolved and outside a static 3B claim. |
| P08 · Twin | Architectural boundary, operational detail deferred | Bind each Twin to one real referent. Preserve distinct scopes, original intent, mandate, work and performer across handoff. Neither Twin count nor clinical authority follows from P. Decide clinical authority by release and action. Provisioning, recovery and successor routing remain operational decisions. |
| P09 · Predicates | Mixed | Scope X → site to the evidenced interval. Distinguish a reservation from actual presence. Referral → beneficiary or requested service proves no delivery. [Episode][episode] links problems across care. [Encounter][encounter] → subject proves no attendance. Cite X as endpoint only for claims about the allocation. |
| P10 · PractitionerRole | Architectural | Distinguish offer, capacity, filled arrangement and appointment. Bind actual practitioner, organisation, role, site, service and time together where asserted. Reuse an allocation only on evidence of the very same occurrence. |
| P11 · Encounter | Derived evidence rule | Keep each involvement group and stay. Verify subject, attendance, named actor, visit function and allocation independently at their relevant times. A directory or shared role alone never selects the individual. Surface conflicting intervals. |
| P12 · CarePlan | Derived evidence rule | Distinguish plan attribution, team, specific duty, intended activity, goal support and actual work. Compose only evidenced integral parts. Preserve independent requests and reference-only or performed-only groups, or declare them unsupported. |
| P13 · Correspondence | Mixed | Decide which claims must be interpretable from 3B alone. Bind repeated groups to exact source occurrences and endpoints. Preserve unresolved references and discrepancies. Never join by list order or value equality. Use named bindings when governed correspondence evidence alone would leave an ambiguous reading. |

Use [qualified forward relationships][forward] with one identifiable occurrence for multi-party claims. Two services and two sites do not prove four combinations. Qualify the binary edges with endpoint roles, explicit direction for asymmetric claims, meaning, compatible kinds, times and evidence. Derive inverse navigation. Use Serving only for supported service provision to a permitted consumer. A referral, appointment or Encounter alone proves no delivery. No new relationship family or Junction is required.

## 7. Final recommendation and minimum corrective decisions

**MODIFY. Retain a reusable Participant contract for independently identifiable contexts under Model C.** The decisive case is a known healthcare subject or professional whose identity is needed before the first allocation or between two allocations. A requires a defining X. B leaves this referent outside the participation view. C keeps it addressable without inventing a mandate. Where the use case ends with X, use B's simpler relationship. No separate Participant wrapper is warranted.

I recommend three decisions before further work on the four 3B composites.

1. **Define the referents and continuity policy** under P02–03 and P06. Confirm the Patient subject, the status of an unfilled arrangement, the Encounter occurrence and the plan. Specify what survives renewal, transfer and correction. Make P01 follow from this.
2. **Set the minimum evidence for each claim** under P04–05 and P09–13. Identify author, subject, occurrence, effective and knowledge times where material, local or external target and required source correspondence. Retain a designation if verification fails and withhold the inference. Bound the four slices to the distinctions they can actually preserve.
3. **Limit the 3B operational claim** under P07–08. A composite may cite a management determination or execution context. It creates no Twin, grant, clinical mandate, work transition or assurance conclusion. Keep R1/R2 execution limits in release governance. Encoding them into Participant identity would force unnecessary redesign.

**Future clinical work does not change the verdict.** Model A can accommodate it for evidenced bindings without fundamental redesign if work and authority retain their own lifecycles. Its mandatory X remains the obstacle for subjects without a binding. Model C removes that dependency. Explicit clinical responsibility, authorisation, independent assurance and demonstrated safety would require separate decisions and evidence before clinical use. They add no implementation requirement to this 3B assessment.

The decisive evidence for a later authorised review would be two genuinely different same-role contexts, a subject without an allocation, a replacement with a late reply and a correction that changes the present answer while preserving the original evidence. The existing fixture does not establish those results. [Representation, projection and integration][readiness] retain their separate scope and earlier qualifications. The Solution Architect retains disposition and implementation authority.

[p1]: 01-participant-concept-assessment.md
[p2]: 02-increment-3b-composite-reassessment.md
[p3]: 03-attribute-disposition-matrix.md
[p4]: 04-proposed-architectural-amendment.md
[p5]: 05-open-decisions.md
[notes]: ../../hcim-increment-3b-implementation.md
[i1]: ../../review/hcim-increment-1/06-acceptance-closure.md
[i2]: ../../review/hcim-increment-2/18-acceptance-closure.md
[i3]: ../../review/hcim-increment-3a/04-acceptance-closure.md
[directions]: ../../candidate-composite-revision/08-decisions.md
[edges]: ../../candidate-composite-revision/06-relationships.md
[maps]: ../../candidate-composite-revision/07-transformations.md
[iub]: ../../hcim-iu-boundary.md
[readiness]: ../../candidate-composite-revision/09-readiness.md
[element]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/Element.java#L22-L201
[composite]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/CompositeBusinessElement.java
[actor]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/business/BusinessActor.java
[role]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/business/BusinessRole.java
[assignment]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Assignment.java
[assoc]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Association.java
[relationship]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Relationship.java#L13-L75
[aspect]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/DataConceptAspect.java#L12-L78
[digest]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/ElementDigest.java
[refs]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/InternalReference.java
[iuref]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/operations/entity/datatypes/InformationUnitReference.java#L10-L79
[iuclass]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/InformationUnit.java#L25-L69
[metadata]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/datatypes/InformationMetadata.java#L8-L34
[successor]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/InformationUnit.java#L372-L400
[pragma]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/workflow/entity/Pragma.java#L10-L53
[patientjava]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/Patient.java#L105-L153
[rolejava]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/PractitionerRole.java#L64-L124
[encjava]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/Encounter.java#L601-L627
[planjava]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/CarePlan.java#L598-L617
[fixtures]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/HealthcareCompositeFixtures.java
[ptest]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/PatientCompositeTest.java#L63-L81
[rtest]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/PractitionerRoleCompositeTest.java#L67-L77
[ctest]: ../../../src/test/java/net/fhirfactory/harmonia/model/cim/composite/CompositeFhirCorrespondenceTest.java
[axes]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architectural-axioms.md
[rules]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architecture-authoring-praxis.md?plain=1#L738-L797
[assembly]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architecture-authoring-praxis.md?plain=1#L530-L558
[clinical]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architecture-authoring-praxis.md?plain=1#L586-L600
[domain]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/motivation/principle/architectural-axiom/b8cafe3cf5904d2bb9a9767260fddf78.md?plain=1#L293-L331
[followup]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/8c3dd1bbcb23428381c76f89bc2959f7.md?plain=1#L382-L390
[privilege]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/addeadbd69fe470198b32c563f476f75.md?plain=1#L315-L323
[expired]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/a765f8d1feb94efeae7a6967db001119.md?plain=1#L143-L151
[allocation]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/982a67a3508c4064bbc62b24b741d7a3.md?plain=1#L143-L151
[performance]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/75d422362e26460ba7cd583399460f44.md?plain=1#L143-L151
[confirmation]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/979eb853c88042a8b8f49536ebf16f32.md?plain=1#L143-L151
[escalate]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/20d566a770804b50b3bcb8396f4484e5.md?plain=1#L316-L324
[concept]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architecture-authoring-praxis.md?plain=1#L811-L833
[forward]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/architecture-authoring-praxis.md?plain=1#L835-L887
[archi]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/governance/archimate-model-mapping.md?plain=1#L58-L84
[strategy]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/course-of-action/f601fe1f39a3447f8e9fb2cc4ffe9dee.md?plain=1#L63-L104
[assure]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/motivation/requirement/bbb7438e78604308abba93afc14f4e2e.md?plain=1#L267-L277
[person]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/1163ffac87814f319578ef5cb95dcd4d.md?plain=1#L197-L209
[patient]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/e92ea15616ea43c9a1d698e34ed1376b.md?plain=1#L197-L213
[patient-role]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-role/0d4ad18a7472447ebcd30619b37dce39.md?plain=1#L59-L63
[practitioner]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/4e8f2bd581a5418889813cf7ee414750.md?plain=1#L197-L211
[professional-role]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-role/0b5544e3d9d741b39607a5e61d79049f.md?plain=1#L59-L63
[registration]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/26c72794993044af98b5329b8b14ae89.md?plain=1#L197-L212
[arrangement]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/cb7ac98f62aa4599ba57263338cb8b3c.md?plain=1#L197-L209
[episode]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/3927d161556d48f4b2cc57bd46ab785d.md?plain=1#L246-L265
[encounter]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/fb464349f13b41c4ae9920a743fc6c12.md?plain=1#L282-L301
[family]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-object/33ddad9f1ce1424bbe0fb9a25efadb9f.md?plain=1#L177-L184
[correct]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-process/72f3c63da45d44868579a3bb15d1568c.md?plain=1#L499-L536
[iu]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-object/10284034c8534b639284386b064f2c54.md?plain=1#L396-L456
[authority]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/business/business-object/f3bd4181bb394db8a505705b03972cea.md?plain=1#L142-L195
[task]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/c43139289cb649b4836521a96a51604c.md?plain=1#L197-L230
[undertaking]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/30f4deffcd694f07bf54b2b192695d4f.md?plain=1#L197-L232
[outcome]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/data-object/topic/08d8ee19a30f418f9d5bc497ced0d1ef.md?plain=1#L197-L263
[identity]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/258c987b0f02495fb66b45a3481b509f.md?plain=1#L143-L151
[referent]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/3eeecceef60b40a68b9d2ca3376fbe92.md?plain=1#L312-L320
[multitwin]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/02d0af4102014099966b84c57abf4d90.md?plain=1#L143-L151
[correction]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/5673c281a531411b96002003201970c5.md?plain=1#L143-L151
[history]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/a37ef85b86bb4ab19960a721c4bc88e2.md?plain=1#L315-L323
[origin]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/f8380437093b41a0a8fdd1f198d7bf42.md?plain=1#L642-L650
[unlink]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/34f95770622e4077a87a669f9b279019.md?plain=1#L318-L326
[workflow]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/ad76045ef9b745a086d54231b61a472a.md?plain=1#L312-L320
[accept]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/7dd8a3f7f9cc46b18125234079577915.md?plain=1#L312-L320
[reassignment]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/1714110f727b46a38297fefb13af5004.md?plain=1#L143-L151
[chat]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/9b8a42c3d61546a4bed126e9003b8fc5.md?plain=1#L146-L154
[chat-work]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/c62c8e502662468e88935b6a365b60fc.md?plain=1#L143-L151
[reporter]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/feature/36f761357beb403eb75cabf41776c82c.md?plain=1#L143-L151
[correlate]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/b6b30bc58b634f618a105983661afac1.md?plain=1#L312-L320
[fulfil]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/44508f911d7a4941a98e134aba4c78f0.md?plain=1#L312-L320
[duration]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/f578880fde1e4c8cb49141cfec70a3df.md?plain=1#L312-L320
[intent]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/strategy/capability/6cc8684e611342debacff1b2ce70bb91.md?plain=1#L312-L320
[twin]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/3f64d339648246e99e8866c8089f8960.md?plain=1#L513-L562
[behaviour]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/a26f06d66bec4981b266e202c46a9afb.md?plain=1#L483-L514
[egress]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/a26f06d66bec4981b266e202c46a9afb.md?plain=1#L608-L635
[recovery]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/3f64d339648246e99e8866c8089f8960.md?plain=1#L778-L836
[dok]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/d739c75dffe2453081735710b285f03b.md?plain=1#L359-L399
[themis]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/899d34ec491948b68aad09e507dea6d1.md?plain=1#L3055-L3077
[g01]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/design/offline-design/DRP-Ergon-Authorisation-and-Identity-Delegation.Final.001.md?plain=1#L34-L100
[agora]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/d1c4053e68384080b8eb79d2008632ba.md?plain=1#L2367-L2401
[capture]: https://github.com/fhirfactory/harmonia/blob/a8a4436a83f05727d61859a57ed8a4223dc03f69/enterprise-architecture/continuum/application/application-component/d1c4053e68384080b8eb79d2008632ba.md?plain=1#L2468-L2529
[f-condition]: https://hl7.org/fhir/R5/condition-definitions.html#Condition.subject
[f-patient]: https://hl7.org/fhir/R5/patient-definitions.html#Patient.active
[f-pract]: https://hl7.org/fhir/R5/practitioner-definitions.html#Practitioner.qualification
[f-role]: https://hl7.org/fhir/R5/practitionerrole-definitions.html#PractitionerRole.practitioner
[f-relative]: https://hl7.org/fhir/R5/relatedperson-definitions.html#RelatedPerson.patient
[f-person]: https://hl7.org/fhir/R5/person-definitions.html#Person.link.assurance
[f-enc]: https://hl7.org/fhir/R5/encounter-definitions.html#Encounter.participant
[f-plan]: https://hl7.org/fhir/R5/careplan-definitions.html#CarePlan.activity
