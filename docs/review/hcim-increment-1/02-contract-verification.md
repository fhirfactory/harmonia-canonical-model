# Contract verification

Paths below are relative to [CIM production](../../../src/main/java/net/fhirfactory/harmonia/model/cim/) and [CIM tests](../../../src/test/java/net/fhirfactory/harmonia/model/cim/). Section numbers refer to the [composite revision](../../candidate-composite-revision/README.md). P1–P4 are [independent probes](03-test-assessment.md).

## A · Hierarchy — PASS

I parsed the indented [§02 tree](../../candidate-composite-revision/02-hierarchy.md), excluded the deferred healthcare examples per §09, and compared package, immediate parent and abstract status to javap output. Element directly extends Object. Every row below the root names the immediate parent of all listed types. The seven layer packages and relationship package are under `cim.archimate`. The layer and relationship bases are abstract. All listed leaves are concrete except the explicitly abstract composite.

| Parent | Direct children | Count |
|---|---|---:|
| cim.Element | StrategyElement, MotivationElement, BusinessElement, ApplicationElement, TechnologyElement, PhysicalElement, ImplementationElement, Relationship, archimate.Grouping, archimate.Location | 10 |
| strategy.StrategyElement | Resource, Capability, CourseOfAction, ValueStream | 4 |
| motivation.MotivationElement | Stakeholder, Driver, Assessment, Goal, Outcome, Principle, Requirement, Constraint, Meaning, Value | 10 |
| business.BusinessElement | BusinessActor, BusinessRole, BusinessCollaboration, BusinessInterface, BusinessProcess, BusinessFunction, BusinessInteraction, BusinessEvent, BusinessService, BusinessObject, Contract, Representation, Product, abstract cim.CompositeBusinessElement | 14 |
| application.ApplicationElement | ApplicationComponent, ApplicationCollaboration, ApplicationInterface, ApplicationFunction, ApplicationInteraction, ApplicationProcess, ApplicationEvent, ApplicationService, DataObject | 9 |
| technology.TechnologyElement | Node, Device, SystemSoftware, TechnologyCollaboration, TechnologyInterface, Path, CommunicationNetwork, TechnologyFunction, TechnologyProcess, TechnologyInteraction, TechnologyEvent, TechnologyService, Artifact | 13 |
| physical.PhysicalElement | Equipment, Facility, DistributionNetwork, Material | 4 |
| implementation.ImplementationElement | WorkPackage, Deliverable, ImplementationEvent, Plateau, Gap | 5 |
| relationship.Relationship | Composition, Aggregation, Assignment, Realization, Serving, Access, Influence, Association, Triggering, Flow, Specialization | 11 |

HierarchyTest independently asserts immediate parents, abstract flags, zero composite fields and the exact 79-class archimate package inventory. Across CIM there is no Junction, AndJunction, OrJunction or substitute connector. Physical remains its own direct branch. No specialised reports, spatial.Location or production §03 composites are due.

**Primary evidence.** The [earlier source pointer](../../candidate-revision/01-hierarchy.md) led to the local working sources at `~/Development/code/scratchpad/eis-service/eis-service-model/src/main/java/net/fhirfactory/eis/model/archimate`, HEAD `c969426cb4ea19130b983e09d4827380c130b951`. ElementBase.java had a local modification. This comparison concerns the working files, without certifying a pristine release. The root is abstract. Of 81 Java files, exclude the root itself, the separate ElementReference helper and three connector classes. All remaining 76 class names, immediate parent names and abstract flags match after renaming ElementBase to Element. The four additions are ValueStream, Grouping, Location and CompositeBusinessElement. This checks inheritance only. EIS serialisation and management mechanics were outside that comparison, as was formal ArchiMate exchange compliance.

## Functional traceability

| Contract | Java evidence | Tests and result |
|---|---|---|
| B · §02 and retained local rules, D07 | LocalIdentifier requires three nonblank strings. Record equality compares the exact tuple. Element:21–44,60–76,119–140 checks root uniqueness and local existence. | ElementInspectionTest, P1 · PASS. Same key across roots is legal. Duplicate on one element or across siblings fails. No conversion to UUID, Topic or IU. |
| B · §02 containment and subtree scope | Element:47–76,110–118,150 onward. Iterative frames, active and completed identity maps. findLocal checks self and descendants only. | ElementInspectionTest, P1 · PASS. Cross-sibling link resolves from root. Detached subtree alone fails if target absent. Reuse across roots never writes a parent. |
| B · §02, §03 ordered field inspection | Element:79–107,143–148. Direct added references, then field hook, then each aspect's context and evidence. Self precedes descendants. Lists are unmodifiable shallow copies. | ElementInspectionTest, DataConceptAspectTest, P2 · PASS. Named fields rely on correct hooks. Mixed-category precedence is an implementation choice. |
| C · §02, §07, D03 | Sealed InternalReference. Local(target), Snapshot(target), Current(anchor) reject null. Core operations.entity.datatypes.InformationUnitReference checks Topic, UUID and positive revision. Equality includes Topic entry versions. | InternalReferenceTest, P3 · PASS. Same revision object retained. Revision 8 does not change 7. resolveLocal ignores both managed cases. Authoritative existence, currency and permission remain host responsibilities. |
| D · §04, D01/D15 | DataConceptAspect:12–79 and Element.addAspect/aspects. Required Coding, optional context, evidence, effective Period, assertedAt and assessedAt. No enum, deduplication, lifecycle, provenance ledger, dispatch or access decision. | DataConceptAspectTest, DatatypesTest, P2/P4 · PASS WITH QUALIFICATION. Meaning alone works. Historical support is unchecked (F02). |
| D · §09 minimum values | datatypes.Coding requires nonblank code. Period preserves OffsetDateTime bounds and rejects reversed instants. | DatatypesTest, P2 · PASS for the subset. System/version governance, partial precision and interval conventions remain deferred. |
| E · §06, D05/D16 | Relationship:12–69 stores final source and target once, emits both in order. Subtypes forward both. Association preserves directed flag, default false. Element.relationships filters direct children only. | RelationshipTest, P3 · PASS for navigation. External pins stay references. Independent edges imply no Boolean operator. No domain inference from containment. |
| E · §06 qualifications vs §09 | Relationship:15–62 has nullable role, meaning and effective fields. Element.validate checks local targets only after tree and key checks. | RelationshipTest, P4 · PASS WITH QUALIFICATION for construction. The full qualified-edge requirement remains unenforced (F01–F02). |
| F · §01, §03, §09 | Instantiate BusinessActor or BusinessRole, addLocalIdentifier, addAspect, create Assignment with two Local values, expose through collectChildren, inspect relationships and resolveLocal on root. | P2 · PASS. Abstract Element is intentional. No registration, graph engine, service, persistence or dependency injection. |
| Compatibility · D11, §09 | Unchanged pom.xml and core. Only direct CIM dependency on core is InformationUnitReference. | HierarchyTest, two builds, jdeps and recursive byte comparison · PASS within standalone boundary. |
