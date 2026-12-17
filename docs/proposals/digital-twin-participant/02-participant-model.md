# B · Participant and responsibility

[Review guide](README.md) · [Architectural assessment](01-architectural-assessment.md) · [Actions and state](03-actions-and-state.md)

**One Participant describes one logical Digital Twin in one remit.** The remit answers “which entity, for what purpose, under whose management, in which scope and for how long?” It can be as simple as an existing attested registration. A Bed under that remit can coordinate cleaning even though another party accepts and performs the work.

## Shape and ownership

Place the proposed types in `net.fhirfactory.harmonia.model.digitaltwin` in Calliope, alongside `model.cim` and `model.core`. The new model depends on HCIM and Core. Neither depends on the new model. It describes the actor and its contract. Running DigitalTwin and Behaviour components consume that description. They retain their established specialisations of Ponos and Ergon. Neither runtime component inherits this Java class.

```text
HCIM     Element ← BusinessElement ← BusinessActor
                                            ↑
Digital Twin model                    Participant
                                         ↑   ↑
                             BedParticipant   CareTeamParticipant  …

one Participant description ───→ 1 entity anchor, 1 remit, 0..* ActionDefinition releases
one ParticipantView         ───→ 1 description in force for the question
                            ├──→ 0..* evidenced role allocations
                            ├──→ 0..* Responsibility, optionally scoped to work
                            ├──→ 0..* ConceptView ───→ evidence and WorkRef values
                            ├──→ 0..* open WorkRef, 0..* executing WorkRef
                            └──→ 0..* ActionAssessment ───→ a release and its checks

WorkRef cites 1 ActionableTask and optionally 1 of its FulfillmentTasks
```

Arrows towards BusinessActor, BusinessElement and Element show the Java inheritance chain. BedParticipant and CareTeamParticipant extend Participant. Rightward links show references or view content. [BusinessActor][jactor] and CompositeBusinessElement occupy separate branches. Use the inherited actor shape only on the operational side. Constrain canonical containment, mappers, endpoint checks and type registration to their admitted HCIM types. Java assignability to `BusinessActor` alone would also admit a Participant and leak this dependency. No entity needs a back pointer.

### Illustrative Java

The Java blocks in B and C form one illustrative compilation unit. Use Java 21 with the existing model. Lists are present, retain occurrence order and have no null entries. Optional values use `Optional.empty()` for absence. The code illustrates shape and inspection. At a production boundary, validate each input, copy record collections defensively and enforce disclosure rules. The examples omit serialisation and diagnostics.

```java
package net.fhirfactory.harmonia.model.digitaltwin;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import net.fhirfactory.harmonia.model.cim.ElementDigest;
import net.fhirfactory.harmonia.model.cim.InternalReference;
import net.fhirfactory.harmonia.model.cim.Snapshot;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessActor;
import net.fhirfactory.harmonia.model.cim.datatypes.Identifier;
import net.fhirfactory.harmonia.model.cim.datatypes.Period;
import net.fhirfactory.harmonia.model.core.naming.Topic;

public abstract class Participant extends BusinessActor {
    private final Identifier twinId;
    private final Snapshot entity;
    private final Snapshot remit;
    private final List<Snapshot> catalogue;

    protected Participant(ElementDigest digest, Identifier twinId,
                          Snapshot entity, Snapshot remit, List<Snapshot> catalogue) {
        super(digest);
        this.twinId = Objects.requireNonNull(twinId);
        this.entity = Objects.requireNonNull(entity);
        this.remit = Objects.requireNonNull(remit);
        this.catalogue = List.copyOf(catalogue);
    }

    public final Identifier twinId() { return twinId; }
    public final Snapshot entity() { return entity; }
    public final Snapshot remit() { return remit; }
    public final List<Snapshot> catalogue() { return catalogue; }

    @Override
    protected void collectReferences(List<InternalReference> into) {
        super.collectReferences(into);
        into.add(entity);
        into.add(remit);
        into.addAll(catalogue);
    }
}

final class BedParticipant extends Participant {
    BedParticipant(ElementDigest digest, Identifier id, Snapshot service,
                   Snapshot remit, List<Snapshot> catalogue) {
        super(digest, id, service, remit, catalogue);
    }
}

final class CareTeamParticipant extends Participant {
    CareTeamParticipant(ElementDigest digest, Identifier id, Snapshot team,
                        Snapshot remit, List<Snapshot> catalogue) {
        super(digest, id, team, remit, catalogue);
    }
}
```

| Participant member | Type and count | Meaning and source of truth |
| --- | --- | --- |
| `twinId` | `Identifier` 1 | Established logical Twin identifier in the managing authority's namespace. Use it for the Participant throughout this remit. Retain any existing native Twin key losslessly. No extra Participant serial number. |
| `entity` | `Snapshot` 1 | Exact HCIM representation used to establish the binding. Together with the remit it must identify one continuing referent. Later facts about it are loaded separately. A historical anchor carries no claim of freshness. |
| `remit` | `Snapshot` 1 | Evidence of the competent management decision. Verify Twin and subject designations, purpose, jurisdiction or site, any distinguishing service instance, effective scope, issuer, continuity terms and accountable mandate. An authorised external decision can be evidenced by an attributed statement. There is no new remit registry. |
| `catalogue` | `List<Snapshot>` 0..* | References to the applicable published work definitions, shareable by many Participants. The responsible domain governs the selection for this remit. Empty permits monitoring or a restricted offer. The runtime still requires its Behaviours. |
| inherited `digest()` | `ElementDigest` 1 | Summary of this Element, empty by default. Independent of every linked Element. |
| inherited identifiers, references and aspects | `LocalIdentifier`, `InternalReference`, `DataConceptAspect` each 0..* | Root-local navigation, additional qualified links and coded assertions on this description. Keep named links in their own fields. An aspect here qualifies the operational actor, for example a recorded management qualification. Entity assertions stay with their subjects. |

A new profile can start with an entity binding, a mandate and one shared definition. Only the information needed to answer a particular question has to appear in a view. The two specialisations add **no mandatory data**. The Bed profile requires an unambiguous service instance. The CareTeam profile requires evidence of the continuing team. Both narrow permissible referents and catalogues. A new specialisation is useful when it enforces different invariants. Changes of vocabulary, site, staff or policy usually require only different releases or evidence.

## Identity and change

Use each existing identity at the scope where it answers a question.

| Question | Identity and continuity test |
| --- | --- |
| Which real-world subject? | Governed entity identity, possibly supported by several source identifiers, versions and link decisions. Each source retains its own assertion and information authority. A record merge is evidence to evaluate. |
| Which operational actor? | One logical Twin per established binding, with one Participant identity. A referent can have **0..*** Twins. Two administrations of the same service must distinguish their scope and decision rights. Reject ambiguous routing, including overlapping claims to exclusive control. |
| Which release? | The exact Participant description and definition used. A new catalogue, corrected terms or updated anchor may give another description of the same Twin. The deciding authority must establish continuity. At a decision point select one applicable description for that remit. |
| Who had a capacity or duty? | The specific appointment, mandate or other allocation, holder and terms. Repeating the same actor–role endpoints can create different occurrences. A replacement does not inherit the predecessor's history. |
| Which work and performance? | The Task's identity, the undertaking's identity within that work, then any individual execution attempts, communications and results. A repeated request to clean the same Bed may create new work. A redelivery alone cannot do so. |
| Which realisation ran? | Actual component identity, e.g. [SoftwareComponentInstanceReference][jsci], and governed input, Ergon instance, attempt and checkpoint evidence. A component can serve many Twins. Rehydration, restart, migration and new processing identities neither rename the Twin nor transfer authority. |

For [Identifier][jidentifier] as a key require a verified non-empty issuer system and value, with uniqueness in the declared scope. Preserve lexical distinctions such as leading zeroes. A nested undertaking key is scoped by its Task unless the issuer guarantees wider uniqueness. Compare under issuer rules. The general datatype permits partial values and its record equality includes other data. This use of Identifier is a candidate representation. If a native key cannot be mapped losslessly, retain it under its existing contract and withhold this projection.

### Establishing and retiring a binding

Establish a binding only on [positive evidence][referent]. Creation of an HCIM record is insufficient. Activate for justified coordination or monitoring. A dormant realisation may be reconstructed from governed information and outstanding work. A stopped Twin requires the [separate recovery path](03-actions-and-state.md#behaviour-and-recovery). During suspension or retirement, account for pending inputs, work, late results and any transfer or discharge before relinquishing control. Historical references survive subject to governing retention. These rules add no lifecycle enum to HCIM or Participant.

For [correction][correction], [merge or unlink][identity], preserve the old claim, authority, reason, effective interval, decision time and affected work. Hold unsafe new effects and re-evaluate evidence, routing and disclosure. Correct a mistaken description of the *same intended subject* with explicit lineage. Give a genuinely different subject or independent remit a distinct Twin. Reconcile misdirected work under its original references. Never silently relabel it. Apply the same discipline to material definition changes during an undertaking.

## From roles to accountable work

```java
record WorkRef(Identifier task, Optional<Identifier> undertaking, Snapshot evidence) {}

record Responsibility(Topic duty, Snapshot holder, Snapshot basis,
                      Period effective, Optional<WorkRef> work) {}

record ParticipantView(Snapshot participant, Identifier observer, Topic purpose,
                       Instant effectiveAt, Instant knownThrough, Instant assessedAt,
                       List<Snapshot> roleAssignments,
                       List<Responsibility> responsibilities,
                       List<ConceptView> concepts,
                       List<WorkRef> openWork,
                       List<WorkRef> activeUndertakings,
                       List<ActionAssessment> assessments) {}
```

**WorkRef** cites existing [work][task] or a particular [undertaking][ft]. It is a value, with no mutable status or separate identity. **Responsibility** is one evidenced duty as it applies to the enclosing Participant, optionally narrowed to work. It projects existing information. No accepted HCIM Responsibility class is assumed.

| Value member | Type and count | Constraint |
| --- | --- | --- |
| `WorkRef.task` | `Identifier` 1 | The contextual ActionableTask whose intent the reader must be able to trace. |
| `undertaking` | `Identifier` 0..1 | Absent cites the Task. Present identifies one FulfillmentTask of that exact parent. Reject a mismatched pair. |
| `evidence` | `Snapshot` 1 | Exact statement substantiating the citation at the relevant point. Verify target, disposition and provenance before inferring a fact. Several versions can describe the same work. |
| `Responsibility.duty` | `Topic` 1 | Governed kind of obligation in this scope. Its definition identifies the required contribution, any separation of duties and conditions of discharge. |
| `holder` | `Snapshot` 1 | Evidence identifying the obligated party, team or specifically designated office. A role-only requirement cannot fill an office or identify the actual performer. |
| `basis` | `Snapshot` 1 | Particular mandate, appointment, contract or authorised decision. Recover issuer, subject, scope, terms, assertion, relevant acceptance, amendments and any delegation chain. A holder's name cannot substitute for this evidence. |
| `effective` | `Period` 1 | Applicable interval derived from the basis, constrained by parent authority and scope. Preserve open bounds and precision. Insufficient temporal evidence cannot establish present coverage. |
| `work` | `WorkRef` 0..1 | Absent applies at remit scope. A Task citation narrows the duty to that obligation. An undertaking citation narrows it to that performance. Preserve all applicable levels. |

**ParticipantView** is a purpose-limited reading produced through authorised operations. Use one trusted request context for a reading. It can answer a historical question today. The view itself is disposable. Preserve significant decisions and what they relied on through the existing evidence contracts.

| View member | Type and count | Interpretation |
| --- | --- | --- |
| `participant` | `Snapshot` 1 | Released description selected for the question. In-flight work retains its own earlier description. |
| `observer` | `Identifier` 1 | Party or operational context whose knowledge is being assessed. A separate present caller may request the reading. Themis governs each disclosure. |
| `purpose` | `Topic` 1 | Governed purpose limiting selection and interpretation. The asserted label needs independent validation. |
| `effectiveAt` | `Instant` 1 | Point of applicability under examination. Request windows and source intervals retain their own bounds. |
| `knownThrough` | `Instant` 1 | Cutoff for information demonstrably available to this observer. A cutoff supplies no completeness guarantee. |
| `assessedAt` | `Instant` 1 | Time of this evaluation, at or after the knowledge cutoff. Keep historical assessments separate from this one. |
| `roleAssignments` | `List<Snapshot>` 0..* | Evidence of applicable Actor → BusinessRole allocations in this remit. Verify exact occurrence and endpoints. Derive the capacity from the target. |
| `responsibilities` | `List<Responsibility>` 0..* | Evidenced duties visible for the selected remit, work and time. An unfilled requirement stays visible through its definition or check where allowed. |
| `concepts` | `List<ConceptView>` 0..* | Independent subject, concept and scope readings specified in [C](03-actions-and-state.md#conceptview). |
| `openWork` | `List<WorkRef>` 0..* | Distinct unresolved Tasks, including deferred and waiting obligations. Task citations only. |
| `activeUndertakings` | `List<WorkRef>` 0..* | Distinct confirmed executing undertakings. Include their identifiers. A sibling could still be running after Task resolution. Suspension, pending acceptance and unknown effect need their own evidence. |
| `assessments` | `List<ActionAssessment>` 0..* | Answers to specific requests against the selected catalogue and context. Omission can simply mean unasked. |

Across the view, preserve conflicting, unknown, disputed, withdrawn and withheld facts on their own evidence. An empty visible collection cannot prove absence. Do not expose a count, missing key or reason if it would reveal protected information. Repeated citations across concerns share the same work. Do not count them as new undertakings.

### Disposition of the proposed role and five assignments

Replace the single `role` field with the remit and zero or more evidenced allocations. A Twin coordinating for a practitioner can cite that practitioner's appointment. It cannot claim the appointment as its own. Where an operational actor itself has an allocated capacity, require evidence naming that actor. A Bed needs no invented allocation. Distinguish a directory PractitionerRole, a BusinessRole, [one active PractitionerCapacity][capacity], the selected Themis Role and the qualifications to act in a particular case.

Use [Assignment][jassignment] where the parties and allocation actually fit. Verify orientation, roles, meaning, mandate, validity and endpoint kinds under [F01][i1]. An operational [Work Assignment][assign] is an interaction. A qualified Association may record a contractual relation. Neither alone proves [Work Acceptance][accept]. Prefer the existing statement and its actual qualifications over creating an edge for every duty.

| Preliminary field | Proposed treatment at remit and work scope |
| --- | --- |
| `owner` | Retain property ownership with the asset or contract. Cite operational custody here only when it carries a duty, e.g. site stewardship. Keep [Information Custodian][custodian], originating information authority and entitlement to change the record separate. |
| `responsibleParty` | Name the duty **accountability for fulfilment**. Require unambiguous coverage for the managed purpose and each accepted obligation, including who answers for an unresolved result. One collective may owe it. For divided duties establish each portion's scope. A conflict blocks reliance on the disputed portion. |
| `executor` | Distinguish coordination from performance when they differ. [Bed Manager][bedmanager] can coordinate placement, [Work Coordinator][coordrole] can dispatch cleaning, and an identified worker can accept and perform one undertaking. The canonical [Performer][c87e99ff] has a narrower care meaning. Software attribution is separate. |
| `assurer` | Cite the applicable independent remit, criteria and evaluator, e.g. [Service Guardian][guardian]. [Service Assurance Modeller][modeller] designs assurance. Dokimasia supports independent assessment. Check conflicts against the actual subjects, performers, delegates and interests. Another title on the same actor cannot establish independence. |
| `fundingParty` | Cite financial obligation only where applicable, qualified by agreement, coverage, share and period. Preserve multiple payers and the [external adjudication boundary][fund]. Payment supplies no clinical authority, execution privilege or independent conclusion. |

Each kind admits **0..*** evidenced allocations per scope and history. The remit and definition specify necessary coverage, cardinality, qualification and stage. A named on-call role may suffice for dispatch. Require an actual accepted assignee before crediting that person's undertaking. A view can legitimately disclose less than the provider needs to verify.

### Delegation and replacement

Verify the delegating power, parent and child, exact subjects, purpose, work, limits, dates, revocability and acceptance where required. Check each link for authority, allowed further delegation, narrowing and absence of cycles. Removal of a parent defeats dependent future reliance. Delegating performance ordinarily leaves accountability in place. A transfer of accountability needs its own competent decision and effective handover. For [reassignment][reassign], close or qualify the old terms with reason and timing, establish the successor separately and reconcile any overlap, gap or unfinished undertaking. Keep earlier reliance reviewable. Neither reassignment nor a domain delegation creates a Themis grant.

## Reference and release rules

1. **Cite what exists.** [InternalReference][jinternal] permits `Local`, `Snapshot` and `Current`. Use `Snapshot(InformationUnitReference)` here for fixed evidence. The [full reference][jref] carries the complete IU Topic including versions, IU UUID and exact positive managed revision. The UUID and revision identify the representation claimed. Corroborate the Topic, authority, permitted content, subject and semantic kind on resolution. A reference performs no I/O and conveys no rights.
2. **Respect the root.** `Local` resolves the complete local identifier within the containing root. `Snapshot` targets a managed root. If that root contains two similar assignments, an authorised inspection can use the recorded selection rule and a unique local key there. The citing profile and evidence must unambiguously select the occurrence. Otherwise decline the claim. A direct cross-root endpoint at the assignment requires independent management with self-contained endpoints. Avoid cyclic requirements for simultaneous exact releases. Use scoped designations in the mandate and cite it from the description.
3. **Separate a live read from evidence.** `Current` anchors a separately authorised current query. It neither establishes historical truth nor discovers the next UUID for changed content. Apply governed identity and succession rules to select applicable facts. Record the exact versions relied on under [F02][i1]. An external or runtime fact can be cited through a governed attestation retaining its native identity and limits. The contract assumes such evidence is available for claims requiring fixed citation. It demands no IU per child, sample, delivery or attempt.
4. **Publish immutable information.** Honour the [IU boundary][hist] and [D02][directions] for HCIM results. Retain one managed root per IU and one IU per returned result. Independent representations can concern the same entity. Changing representation content creates a new IU identity. A managed revision of the same [InformationUnit][jiu] preserves its representation. A transformation preserves the exact inputs, rule, attribution and outcome through provenance. A `DERIVED_FROM` association alone lacks that exact evidence. Protect a mixed root as a whole or disclose only a separately authorised projection.
5. **Expose contained and referenced information separately.** [Element][jelem] remains mutable during assembly. These fields own no child Elements. Append each named reference once, in field and occurrence order. Further subtypes must chain the hooks and expose actual children in `collectChildren`. Referenced relationships never appear as directly contained `relationships()`. Full-root `validate()` checks structure and local resolution only. Independently validate semantic endpoints, time, versions, duties, catalogue and release before reliance.
6. **Separate the released value from the Java object.** Final fields, records and shallow list copies cannot freeze inherited mutators or nested aspects. Take a validated immutable representation at publication. Do not share an editable object as a release. Keep the [ElementDigest][jed] immutable, with unique non-negative sequence numbers, gaps and repeated content allowed. Preserve explicit numbers and exact versions. A changed Digest requires a successor Element. No automatic IU Digest promotion. [3A Q2 and O1–O4][i3] still apply. Apply the zero-PHI rule before any logging. Even identifiers, Topics, lengths and generated record diagnostics can disclose protected information.

[jactor]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/business/BusinessActor.java
[jsci]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/operations/entity/datatypes/SoftwareComponentInstanceReference.java
[jidentifier]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/datatypes/Identifier.java
[referent]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/3eeecceef60b40a68b9d2ca3376fbe92.md
[correction]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/feature/5673c281a531411b96002003201970c5.md
[identity]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/34f95770622e4077a87a669f9b279019.md
[task]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/c43139289cb649b4836521a96a51604c.md
[ft]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/topic/30f4deffcd694f07bf54b2b192695d4f.md
[capacity]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/application/data-object/008f622bf9ce4d40b8a85024748bd485.md
[jassignment]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/archimate/relationship/Assignment.java
[i1]: ../../review/hcim-increment-1/06-acceptance-closure.md
[assign]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-interaction/c5611769a52d44aebeef55bd48e1f433.md
[accept]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-interaction/64d7dfac2f5f4b61998df127b44c0521.md
[custodian]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/603a0fada51746ef9d26dd6fe20b2e78.md
[bedmanager]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/4f44e0f4c2ae4774a652c44874449487.md
[coordrole]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/5c52eb31e8ba45a7a4eea4fa8d66d0c5.md
[c87e99ff]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/c87e99ff36224b9da5a05bbd3002da34.md
[guardian]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/3ed945eeff23404d8dae43382ea746d1.md
[modeller]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-role/962735ea17a840e5a772f813d3ad7d45.md
[fund]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/strategy/capability/b529aecd95bf438c85ab7e3e510512bf.md
[reassign]: https://github.com/fhirfactory/harmonia/blob/137d79165f98539beee44b5faa6906d692894158/enterprise-architecture/continuum/business/business-interaction/d4fb961b6148436686632668c98a6139.md
[jinternal]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/InternalReference.java
[jref]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/operations/entity/datatypes/InformationUnitReference.java
[jiu]: ../../../src/main/java/net/fhirfactory/harmonia/model/core/information/entity/InformationUnit.java
[hist]: ../../hcim-iu-boundary.md
[directions]: ../../candidate-composite-revision/08-decisions.md
[jelem]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/Element.java
[jed]: ../../../src/main/java/net/fhirfactory/harmonia/model/cim/ElementDigest.java
[i3]: ../../review/hcim-increment-3a/04-acceptance-closure.md
