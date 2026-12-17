# Participant and the Digital Twin operational model

**Candidate for Harmonia Solution Architect review · 15 December 2026 · Design only**

Give each logical Digital Twin one **Participant**. It describes the actor that coordinates work for one represented entity within an explicit remit. Use the logical Twin's identity for that actor. Keep the HCIM entity, its source assertions, the people who do the work and the software that runs each step independently identifiable.

The smallest useful contract answers three questions.

| A designer asks | The Participant exposes |
| --- | --- |
| What can I ask this Twin to achieve? | A catalogue of versioned **Action definitions**. Each describes a form of actionable work, its inputs, constraints, responsibilities and expected results. |
| What is understood here, and what is underway? | An authorised **ParticipantView** with a **ConceptView** for each relevant subject and concern. It relates evidence about the entity to intentions, outstanding work, actual undertakings and independent findings. |
| Can it undertake *this* request now? | An **ActionAssessment** for the exact definition, arguments and observation context. The answer can change before an effect. It confers no authority or reservation. |

For example, a destination Bed can support `Prepare` while a particular request to `Reserve` is blocked. A previous clean finding may satisfy the cleanliness condition. A required inspection for this installation still needs evidence of that inspection. A late report about a replaced device cannot certify the new one. The designer requests the outcome and handles the disclosed impediments. The Bed's definitions and Behaviours own the detailed interpretation.

`Participant extends BusinessActor` in a separate Calliope Digital Twin model. It has no queue, execution methods or private copy of task state. Use the established **ActionableTask** for the particular work and **FulfillmentTask** for each undertaking. A Participant may have several open obligations while its Twin processes one input at a time.

## Review path

| Paper | Question for review |
| --- | --- |
| [A · Architectural assessment](01-architectural-assessment.md) | Which decisions control, what already exists, and where do the sources differ? |
| [B · Participant and responsibility](02-participant-model.md) | What does one actor identify, which roles and duties apply, and how is a historical claim addressed? |
| [C · Actions and operational state](03-actions-and-state.md) | How do definitions, admissibility, concurrent work and observations fit together? |
| [D · Scenario validation](04-scenario-validation.md) | Can a designer prepare a Bed, preserve a CareTeam obligation and coordinate a transfer using the same model? |
| [E · Decisions for the Architect](05-decisions.md) | Which choices define the foundation, and which contracts can follow? |
| [F · Implications for HCIM](06-hcim-implications.md) | What stays in static information and what leaves the composite design problem? |

The Java illustrations in B and C describe one model. The examples in D are synthetic tests of its meaning. All new profiles, names, cardinalities and example policies are proposals. The [earlier investigations](../hcim-participant/01-participant-concept-assessment.md), architecture, implementation and acceptance records retain their original standing. Disposition and any later implementation belong to the Solution Architect.
