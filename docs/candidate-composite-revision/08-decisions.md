# 8 · Decision register for review

Compare the [prior register](../candidate-revision/07-decisions.md) and [independent findings](../review/hcim-direction-critical-review/06-decision-register.md). The middle column records Solution Architect directions or explicitly retained prior boundaries. The right column records Codex proposals and outstanding evidence. Carry-forward of a proposal confers no approval.

| ID and change | Direction or retained constraint | Candidate treatment and review evidence |
|---|---|---|
| D01 revise | Keep EIS mechanics and core separation. Aspect is fundamental. | Replace the closed enum with ordered occurrences with optional qualifications. Demonstrate detached reuse without I/O. |
| D02 retain | One managed root per IU, one IU per result. | Test mixed containment, references, zero results, withheld content and replay after partial writes. |
| D03 reserve | Preserve existing IU contracts and separate integration authority. | Keep the four owner questions below outside standalone model approval. |
| D04 correct | Retain EIS inheritance. Withdraw mandatory single placement per FHIR name and exclude connectors. | Compare all parent edges. Use the five composite examples and conditional direct place. Retire mandatory PatientActor, HealthcareLocation and RoleAssociation specialisations. |
| D05 replace connector rule | Explicit typed relationships, including the EIS professional affiliation meaning. No implicit branching. | Binary qualified edges plus condition values. Verify grouping, endpoint roles, time and negative alternatives. |
| D06 carry forward | Preserve mandate, duty and work distinctions. | Keep Responsibility under DataObject as a proposal. Compare C and C2, bounded delegation and retained accountability using classified equipment. |
| D07 refine | Distinguish business designations, local targets and IU references. Identity resolution stays outside HCIM. | Test one person with several roles, disputed matches, reused identifiers and missing actor evidence. |
| D08 retain | Preserve coding occurrences and existing Naming responsibility. | Retain Topic only for justified correspondences. Omit unprovided getShortName() pending owner disposition. Validate repeated and versioned codes. |
| D09 revise | Governed mappings preserve required meaning and RAW custody across decomposition. | Replace single placement with the matrix. Test interpretation, replay, equivalence and issuance separately across all roots. |
| D10 retain | Preserve release-specific meaning across shared datatypes. | Require explicit choices and versioned vocabulary bindings. Reject lossy Encounter downgrade. |
| D11 retain | Independent additive model development. Separate authorisation for integration. | Retain binary, generated, signed, migration, policy and rollback checks before substitution. |
| D12 retain | Ergons adjudicate for purpose. Themis authorises. Execution remains operational. | Replay late reports against the original duty and Twin binding, preserving observer-specific knowledge. |
| D13 new | Accepted candidate name CompositeBusinessElement, directly under BusinessElement. Composite concepts inherit it. | Empty abstract cim extension with ordinary typed fields in concrete classes. Inspect its absence of management fields. |
| D14 new | Allow direct, composite and multiple outputs subject to evidence. Preserve familiar concepts. | Review 120 direct, 33 composite and five open readings. A direct HealthcareService and composite ServiceRequest illustrate the criterion. |
| D15 new | Coexisting aspects with governed vocabularies. Capability, intent, actual and historical fulfilment are distinct. | Coding alone suffices for simple aspects. Govern the four illustrative codes and their conditional context, time and evidence rules. Test all four together. |
| D16 new | Junction excluded from classes and instances. Preserve external meaning or refuse. | Verify explicit condition truth cases including uncertainty and unsupported synchronisation. |
| D17 new | Clean canonical names in model.cim. Separate external namespace. Qualify the two Location types. | Propose cim.spatial.Location under cim.archimate.Location alongside cim.Location. Verify collision-free references. |

## ElementDigest architectural acceptance

**ACCEPTED · Solution Architect · 13 December 2026 · Decision process closed**

The Solution Architect formally accepted the [ElementDigest amendment](../proposals/hcim-element-digest/02-proposed-amendment.md), including [DR-1 through DR-5 and their rationale](../proposals/hcim-element-digest/04-open-decisions.md). This disposition applies to the amendment alone. The standing of other candidate decisions is unchanged.

| Decision | Binding outcome |
|---|---|
| DR-1 | Sequence numbers are unique within each Digest. Gaps are permitted. Preserve repeated content at distinct numbers. Sequence determines semantic order independently of collection and serialisation order. Equality includes all four entry fields and the complete ordered occurrences. Preserve exact Topic versions during interchange even though Topic path equality ignores versions. |
| DR-2 | Every HCIM Element owns a non-null immutable ElementDigest from construction, empty by default. Digest changes require a successor Element. No automatic child aggregation or separate Element versioning framework. |
| DR-3 | Immutable ElementDigestEntry has `int sequence`, `Topic qualifier`, `Topic structure` and `String value`. TopicMask applies to the two Topics. |
| DR-4 | Use governed Calliope canonical identifiers and version conventions for qualification and structure. Structure identifies a FHIR datatype, HCIM datatype or JSON representation independently of Java class names. |
| DR-5 | [Increment 3](09-readiness.md) begins with ElementDigest and ElementDigestEntry. Increment 2 must first complete corrective implementation, independent review and formal acceptance. |

The HCIM hierarchy, DataConceptAspect responsibilities, native FHIR preservation and IU Digest contracts remain unchanged. Only an explicit governed transformation may project Element information into an IU Digest. This decision neither accepts Increment 2 nor authorises implementation.

## Outstanding boundaries

* D03 retains the [owner evidence](../hcim-iu-boundary.md). Reconcile IU Topic and compressed UUID versus concept name and id, placement of cache and Active Generation, string versions versus numeric revisions, and structure version versus schema Topic and media type before dependent durable integration.
* The five open readings are Basic profile meaning, Device kind, Group membership semantics, Parameters operation context and Substance kind versus instance. Select evidence per supported contract. No catalogue-wide fallback should assert a real-world participant.
* Confirm the narrow spatial subtype, first aspect vocabulary owner, evaluation rules for conditions and the first preservation profile. Exact multi-result binding and retry support require host evidence before live use.
