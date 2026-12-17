# D · Proposed architectural amendment

**Draft for decision · No acceptance or implementation authority**

[Concept](01-participant-concept-assessment.md) · [3B findings](02-increment-3b-composite-reassessment.md) · [Attribute matrix](03-attribute-disposition-matrix.md) · [Decision register](05-open-decisions.md)

## Recommended minimum

Establish **one reusable Participant contract** in the healthcare domain above the accepted business foundation. Bind each complete instance to an identifiable Actor-to-Role Assignment, keep personal information reusable across contexts and make every downstream reference explicit about which context it concerns. Keep the existing semantic relationships and reference mechanisms. The proposal leaves the accepted 1–3A sources, hierarchy, closures and qualifications intact.

### 1 · Express the contextual identity once

The following is a proposed conceptual placement. It records specialisation, without prescribing Java declarations or adding a graph edge per subtype.

```text
Element
  BusinessElement
    BusinessActor
      Person                       proposed typed human actor
    BusinessRole
    CompositeBusinessElement
      Participant                  common participation semantics
        Patient
        Practitioner
        User, RelatedPerson        conceptual applicability only
      PractitionerRole             practice arrangement
      Encounter                    occurrence
      CarePlan                     information about intended care
  Relationship
    Assignment                     existing Actor → Role instance
```

| Option | Merits and costs | Recommendation |
| --- | --- | --- |
| Shared Participant base under CompositeBusinessElement | Expresses substitutability directly, allows a single defining binding and shared identity rules. Requires inherited inspection hooks to cooperate and changes Patient's immediate parent. | Preferred if concrete healthcare types should be usable wherever Participant is expected. Keep role-specific data on the specialisations. |
| Shared contract with a grouped binding value on the existing composites | Retains direct parents. The host composite supplies the sole Participant identity. A shared value can group binding data but has no independent Element identity. Each host must expose owned children and references consistently. | Viable if preserving direct parents matters. Require equivalent semantics, discoverability and validation. |
| Patient contains a second, independently keyed Participant solely for reuse | Introduces two contextual identities, digests and possible Twin targets for one participation. | Avoid unless the separate object represents an independently evidenced concept, such as an administrative record about a Participant. |

A Java interface alone cannot establish the three constituent identities. Either of the first two options leaves Role and Assignment independent of the composite's type. The choice can follow disposition of the semantics.

### 2 · Define the minimum binding and its verification

1. **Complete participation.** Supply one contextual identity and one defining Assignment occurrence with a distinct identity. Take exactly one BusinessActor source and one BusinessRole target from that edge. Verify compatibility with the specialised context. For the human Patient and Practitioner cases the source identifies the Person. A separate business number, if issued, keeps its own scope and period.
2. **Containment.** Prefer one locally keyed defining Assignment and independently referenced Person. Use a keyed local Role for a genuinely local capacity or reference the shared definition. A separate managed edge may be cited instead when independent custody is justified. Store an assertion once. Avoid duplicate editable actor, role or registration bindings. Derive navigation from the actual endpoints.
3. **Inspection.** Expose only owned Elements as children. Contribute each named internal reference once, preserving inherited contributions and declaration and occurrence order. For a contained edge, its endpoints are already collected by Relationship. A reference to a managed edge belongs in the reference view. The relationships view filters directly owned edges. Validate the complete root. Keep `CompositeBusinessElement` field-free.
4. **Meaning.** Require appropriate roles at both ends, explicit meaning, correct orientation, compatible target kinds, evidence, temporal scope and cardinality before relying on a verified assertion. The current `validate()` checks containment, key uniqueness and Local resolution. Maintain the distinction between structural construction and verified business use. Respect [F01 and F02](../../review/hcim-increment-1/04-findings.md). Require fixed evidence for reproducible claims, with actual IU revisions where necessary.
5. **Uncertainty.** Retain incomplete and disputed source statements and their native designations, separately from established participation. A known local role and an unresolved Person are insufficient to assert an Assignment. A completed model must distinguish this state from a verified Passive Participant.
6. **Continuity.** Preserve prior revisions, assertion and effective times, including corrections. Treat a genuinely new appointment or registration as distinguishable even for the same endpoints. Decide separately whether it continues an existing Participant identity. No new global key service, automatic IU per part or Element version field is needed.

### 3 · Place facts by referent

* Provide a single typed home for general personal information. Prefer a Person specialisation of BusinessActor. An independently attributed demographic description about a classified BusinessActor is viable if it identifies the subject explicitly and has a clear authority. Keep reported variants traceable. Avoid multiple mutable masters and a mandatory empty demographic object.
* Keep capacity semantics on BusinessRole. Keep scope of appointment, applicable dates and occurrence-specific assertions on Assignment or its cited terms. The accepted Assignment has no typed field for an externally issued registration number. Where needed, an attributed administrative record can carry it and identify the relevant allocation. Do not overload `LocalIdentifier`, `meaning` or Digest.
* Keep care-specific identifiers, communication choices and associations in the Patient context when they apply to that context. Keep active use of a source record distinct from assignment validity, operational management, professional fulfilment and condition history.
* Allow a governed statement of management responsibility, scoped to Participant, authority and time. Reuse an aspect or a reference to the governing decision. Do not add management behaviour to HCIM. The Participant Twin retains Assurance, Tasking and Concept. Governed interactions including Omilia cite the applicable Participant and relevant evidence. Each related information object keeps its own custody.

### 4 · Qualify existing relationships in the four slices

Use the [field dispositions](03-attribute-disposition-matrix.md) as proposals about semantic ownership. Retain each native designation even where HCIM carries an established link. Associate the exact source occurrence with its binding, including repeated or identical designations. Use existing grouped values, named bindings or governed correspondence evidence where sufficient. A discrepancy remains visible and blocks that verified inference. An edge can exist without a native Reference if independently supported. A source designation can remain without an edge.

| Slice | Proposed change | What stays separate |
| --- | --- | --- |
| Patient | Use the common binding for an evidenced patient registration. Reassign demographics and distinguish custody, nomination, delivery and eligibility by predicate. | Independent Person, Condition, service, place, episode, encounter and referral. No mandatory collection of inverse links. |
| PractitionerRole | Identify the arrangement and optional Practitioner, distinguish roles and evidenced allocations, preserve organisation, service, site and time scope. | Professional participation, eligibility, affiliation, roster and observed performance. No compulsory incumbent. |
| Encounter | Qualify the applicable Patient subject. Bind each evidenced involvement to its participant and exact allocation where applicable. Check the location for each stay. | Subject, presence, professional context, visit role, events, clinical assertions and their respective periods. |
| CarePlan | Qualify Patient subject, plan custodian and any distinct practitioner responsibility at the correct plan or work scope. Check work and goal endpoints by identity. | Independent objectives, external requests, local descriptions, actual performance, tasking and evaluation. |

A qualified Association suffices for many scoped connections. Use Assignment only for supported allocation semantics and Composition only for an integral part. Explicit service provision can justify Serving under a compatible contract. Neither a new relationship family nor a relationship-to-relationship convention for every claim is needed. [A](01-participant-concept-assessment.md) documents when the Assignment itself could be the subject.

## Changes in interpretation of prior design material

| Historical material retained | Proposed interpretation for a future authorised revision |
| --- | --- |
| [Hierarchy](../../candidate-composite-revision/02-hierarchy.md) and [D13](../../candidate-composite-revision/08-decisions.md) | Keep the composite base directly under BusinessElement. Permit Participant to mediate Patient and Practitioner if the base-class option is chosen. |
| [Correspondence inventory](../../candidate-composite-revision/05-correspondence.md) | Revisit the direct Actor reading of Practitioner and the Patient, Person, RelatedPerson and PractitionerRole rows. No new output count or full inventory reclassification follows. |
| [Examples](../../candidate-composite-revision/03-examples.md) and [worked ingress](../../candidate-composite-revision/07-transformations.md) | Preserve unresolved registration evidence and independent Actor reuse. Interpret retained demographics as source assertions. Separate a professional Participant from the Actor behind an allocation. |
| [Aspect examples](../../candidate-composite-revision/04-aspects.md) and [qualified relationships](../../candidate-composite-revision/06-relationships.md) | Apply qualifications to the actual subject. Retain capability, intention, current and historical fulfilment as distinct claims. Keep the binary edge and no-Junction constraints. |

## Evidence to request only after separate authorisation

These examples describe the proposed semantics for disposition. They are neither executed tests nor an Increment 3B acceptance checklist.

| Example | Distinction that must survive |
| --- | --- |
| Same Person, simultaneous Patient, Practitioner, User and RelatedPerson, including two registrations with the same Role | One Actor, distinct keyed Assignments, unambiguous Participant bindings and no cross-context transfer of authority. |
| Person correction, unknown match and a Condition predating and outlasting care | Original source statement remains attributable. Unresolved records create no false match. Ending an Assignment cannot abate the Condition. |
| Swapped endpoints, two role occupants, one missing meaning, stale evidence or a Local targeting another root | Reject the affected inference. Separate structural errors from semantic failures and preserve the reported evidence. |
| Independent practitioner, unfilled position and planned shift at one of two sites | Preserve the offer and selected site without proving employment, attendance, management or the other site. |
| Case conference without patient attendance and repeated visits to the same room | Preserve subject, practitioner involvement and each stay independently even if lists are reordered. |
| Plan with two activities, one supported goal and a change of responsible practitioner | Retain old and new responsibilities and their scopes. Leave execution, goal achievement and late responses attributable to their original context. |
| Active Patient and Passive Practitioner for one Person, followed by a change of management | Keep management history and Twin context distinct. No implicit Behaviour, disclosure or task transfer. |

Any future entity JavaDoc should specify the claim, owner, cardinality, identity and identifier scope, timing, containment, orientation, absence, ordering and R5 limits for each occurrence and binding. The Solution Architect waived the 500-line limit for HCIM entities. Keep cohesive definitions and complete documentation together.

Increment 1 F03–F05, [Increment 2 qualifications](../../review/hcim-increment-2/18-acceptance-closure.md) and [Increment 3A Q2 and O1–O4](../../review/hcim-increment-3a/04-acceptance-closure.md) remain in force. Preserve datatype fidelity, governed vocabulary, digest disclosure controls and separate projection authority. This proposal adds no dependencies, lifecycle framework, runtime redesign, transformation or representation work. It does not start Increment 4 or 5.
