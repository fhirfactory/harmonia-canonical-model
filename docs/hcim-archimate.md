# ArchiMate 3.2 correspondence and deviations

[Candidate architecture](hcim-candidate-architecture.md) · Conceptual review

Reference standard · The Open Group, [ArchiMate 3.2, C226](https://publications.opengroup.org/c226), generic metamodel, relationships, motivation, strategy, business, application, technology including physical, implementation and migration, and Appendix B. The publisher's chapter request led to sign-in. Concrete names cross-checked with [Archi relationships.xml](https://raw.githubusercontent.com/archimatetool/archi/master/com.archimatetool.model/model/relationships.xml), version 3.2, SHA-256 prefix 82cc8d11b174, and Harmonia `docs/archimate/framework/schemas/archimate3_Model.xsd` (3.1 preliminary, supplementary only). This is a semantic assessment. Confirm formal permitted pairs, derivations and specialisations against the licensed edition before claiming exchange compliance.

## Classification policy

An Alignment records the perspective, definition, release and one concrete classification. Only this aligned view exposes `ArchiMateLayer getLayer()`, `ArchiMateAspect getAspect()` and `ArchiMateElementType getElementType()`. Derive all three from one catalogue entry. Several perspectives may describe one subject. An unaligned clinical result needs no fictional layer. Relationship kinds and connector modes have separate lookups. No implicit Java subclasses. See [EIS evidence](hcim-class-model.md).

Layer below means discovery family. Physical refines Technology. Motivation is cross-cutting, Implementation and Migration has its own grouping, and General is layer-independent. These are explicit HCIM lookup values, without asserting all are core layers. Aspect keys A active structure, P passive structure, B behavior, M motivation, C composite. C and M are discovery categories outside the ordinary core triple. Classification of change and strategy concepts is a candidate analogy where the core grid does not suffice.

| Abstract organising concept | Treatment |
|---|---|
| Concept, element, relationship, relationship connector | Metamodel partitions. HCIM Element is broader and includes relationship information. No generic ArchiMate instance from an HCIM Element. |
| Structure element, active structure element, internal active structure, external active structure (interface), collaboration | Classify performers, exposure points and joint performers separately. An interface exposes behavior without inheriting the implementer. |
| Passive structure element | Subject matter acted on. Record, business meaning and physical carrier may differ. |
| Behavior element, internal behavior (process, function, interaction), external behavior (service), event | Order, grouping, collective behavior, exposure and state change are distinct. No scheduler follows. |
| Composite element, motivation element, strategy and layer families | Abstract grouping and intent constrain interpretation. No generic instance for a family. Concrete counterparts below include Grouping, Location and Product. |
| Structural, dependency, dynamic and other relationships | Abstract families only. Junction is a connector with AND/OR variants. Derivation is a reasoning rule, never a new observed fact. |

## Concrete elements

Each row states an eligible perspective and the limit on its use. EIS-style layer grouping is useful for browsing. Include Value Stream, Grouping and Location explicitly even though no same-named ArchiMate classes were found in that model tree.

| Element | Family | Aspect | Candidate interpretation and deviation |
|---|---|---|---|
| Resource | Strategy | A | Controlled asset pool. FHIR Resource has unrelated meaning. |
| Capability | Strategy | B | Ability to deliver remote care. No assertion of today's availability. |
| Value Stream | Strategy | B | Stages delivering patient value. No executable transitions. |
| Course of Action | Strategy | B | Chosen approach to extend rural coverage. Separate implementation plans. |
| Business Actor | Business | A | Organisation or acting person. Patient record alone establishes no performer. |
| Business Role | Business | A | Duty capacity separate from incumbent and policy Role. |
| Business Collaboration | Business | A | Coordinated care team. Mere co-membership is insufficient. |
| Business Interface | Business | A | Referral desk access point, distinct from technical endpoint. |
| Business Process | Business | B | Ordered discharge behavior. Instance trace separate. |
| Business Function | Business | B | Grouped clinical coding work independent of sequence. |
| Business Interaction | Business | B | Joint handover behavior, beyond message carriage. |
| Business Event | Business | B | Admission state change, separate from notification. |
| Business Service | Business | B | Offered consultation, independent of booking. |
| Business Object | Business | P | Clinical order as meaningful business information. Encoding separate. |
| Contract | Business | P | Formal service agreement. A duty assertion alone is insufficient. |
| Representation | Business | P | Perceptible report form. No IU container semantics. |
| Product | Business | C | Governed service package and associated terms. No inference from a drug product name. |
| Application Component | Application | A | Modular scheduling application. Instance reference separately governed. |
| Application Collaboration | Application | A | Cooperating applications with collective behavior. No network inference. |
| Application Interface | Application | A | Service access point in Reference. No authority to call. |
| Application Function | Application | B | Grouped matching behavior, distinct from a match result. |
| Application Interaction | Application | B | Collective application reconciliation, separate from human handover. |
| Application Process | Application | B | Ordered validation behavior. No implied runtime engine. |
| Application Event | Application | B | Record update occurrence. Distinguish clinical onset. |
| Application Service | Application | B | Exposed lookup behavior. Bind interfaces separately. |
| Data Object | Application | P | Structured report view, separate from underlying clinical event. |
| Node | Technology | A | Computational or physical host context. Require deployment evidence. |
| Device | Technology | A | IT processing hardware, possibly the pump controller. Medical use alone is insufficient. |
| System Software | Technology | A | Runtime environment, separate from its installation artifact. |
| Technology Collaboration | Technology | A | Cooperating infrastructure providers. No cluster protocol implied. |
| Technology Interface | Technology | A | Infrastructure access point, distinct from an application API. |
| Path | Technology | A | Connectivity between structures. No proof of delivery. |
| Communication Network | Technology | A | Communications infrastructure realising paths. No implied trust. |
| Technology Function | Technology | B | Grouped storage behavior. No persistence policy. |
| Technology Process | Technology | B | Ordered backup activities. No proof of completion. |
| Technology Interaction | Technology | B | Joint failover behavior. No invented distributed guarantees. |
| Technology Event | Technology | B | Link state change. Distinguish observation time. |
| Technology Service | Technology | B | Exposed hosting behavior, separate from clinical service. |
| Artifact | Technology | P | Deployable file or schema artifact. Distinguish logical definition. |
| Equipment | Physical | A | Pump as equipment acting on material. Separate computing perspective. |
| Facility | Physical | A | Hospital building supporting activity. Address alone insufficient. |
| Distribution Network | Physical | A | Medical gas distribution infrastructure. Separate information paths. |
| Material | Physical | P | Stock or specimen matter. Record is distinct. |
| Stakeholder | Motivation | M | Interest-holder perspective on an actor, no automatic access. |
| Driver | Motivation | M | Pressure for reduced waiting time, separate from target. |
| Assessment | Motivation | M | Evaluation of a driver. Clinical assessments need no such interpretation. |
| Goal | Motivation | M | Intended state. Patient goal needs explicit perspective. |
| Outcome | Motivation | M | End result of change, distinct from Calliope Outcome. |
| Principle | Motivation | M | General intent guiding design. HCIM text cannot amend axioms. |
| Requirement | Motivation | M | Needed property. Separate verification evidence. |
| Constraint | Motivation | M | Limitation on realisation. No runtime enforcement implied. |
| Meaning | Motivation | M | Contextual interpretation. Code overlap is insufficient. |
| Value | Motivation | M | Stakeholder benefit or worth. Distinguish measurement value. |
| Work Package | Implementation and Migration | B | Bounded change effort. A work request need not implement change. |
| Deliverable | Implementation and Migration | P | Defined result of change. Acceptance is another assertion. |
| Implementation Event | Implementation and Migration | B | Cutover milestone. No IU lifecycle transition. |
| Plateau | Implementation and Migration | C | Relatively stable architecture state. No database snapshot semantics. |
| Gap | Implementation and Migration | P | Difference between plateaus. No inference from missing data. |
| Grouping | General | C | Shared characteristic across concepts. No containment ownership. |
| Location | General | C | Place where concepts are situated. No mandatory actor classification. |

## Relationship and connector coverage

The [relationship matrix](hcim-relationships.md) completes this matrix with source and target constraints and deviations per kind. Structural covers Composition, Aggregation, Assignment and Realization. Dependency covers Serving, Access, Influence and Association. Dynamic covers Triggering and Flow. Other covers Specialization. AND Junction and OR Junction group relationships. Responsibility is outside this vocabulary. Diagram nesting, notation arrows, derived links and specialisation never prescribe Java ownership, deletion or runtime authority.
