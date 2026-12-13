# 2 · Candidate inheritance

EIS source at `eis-service-model/src/main/java/net/fhirfactory/eis/model/archimate` places abstract `business.BusinessElement` directly under abstract `common.ElementBase`. See [baseline evidence](../candidate-revision/01-hierarchy.md). Preserve its seven layer branches and the separate abstract Relationship branch. Carry forward the root rename and the [3.2 additions](../hcim-archimate.md) ValueStream, Grouping and spatial Location. This is a semantic hierarchy, independent of formal diagram exchange.

Proposed packages relative to `net.fhirfactory.harmonia.model.cim` put Element at the root, layer types under `archimate.<layer>`, edges under `archimate.relationship` and general spatial and grouping types under `archimate`. The HCIM extension sits beside healthcare classes in `cim` to distinguish it from standard business types.

```java
package net.fhirfactory.harmonia.model.cim;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessElement;

public abstract class CompositeBusinessElement extends BusinessElement {
}
```

Indentation denotes immediate parent, commas separate siblings and * marks abstract types. The five expanded business composites illustrate the pattern. Other C candidates in the [matrix](05-correspondence.md) would use the same direct parent if adopted. D entries select existing elements by default. Their resource names can label typed views without adding subclasses.

```text
Element*
  StrategyElement*
    Resource, Capability, CourseOfAction, ValueStream
  MotivationElement*
    Stakeholder, Driver, Assessment, Goal, Outcome, Principle, Requirement, Constraint, Meaning, Value
  BusinessElement*
    BusinessActor, BusinessRole, BusinessCollaboration, BusinessInterface
    BusinessProcess, BusinessFunction, BusinessInteraction, BusinessEvent, BusinessService
    BusinessObject, Contract, Representation, Product
    CompositeBusinessElement*
      Location, Patient, PractitionerRole, Encounter, CarePlan
  ApplicationElement*
    ApplicationComponent, ApplicationCollaboration, ApplicationInterface
    ApplicationFunction, ApplicationInteraction, ApplicationProcess, ApplicationEvent, ApplicationService
    DataObject
      Responsibility, Twin, MaintenanceReport, LaboratoryReport
  TechnologyElement*
    Node, Device, SystemSoftware, TechnologyCollaboration, TechnologyInterface
    Path, CommunicationNetwork, TechnologyFunction, TechnologyProcess, TechnologyInteraction
    TechnologyEvent, TechnologyService, Artifact
  PhysicalElement*
    Equipment, Facility, DistributionNetwork, Material
  ImplementationElement*
    WorkPackage, Deliverable, ImplementationEvent, Plateau, Gap
  Grouping
  archimate.Location
    spatial.Location
  Relationship*
    Composition, Aggregation, Assignment, Realization, Serving, Access, Influence
    Association, Triggering, Flow, Specialization
```

Only `archimate.Location` parents `spatial.Location`. The latter is a proposed direct healthcare place with typed position, address and form where needed. Use the former with classification when sufficient. `net.fhirfactory.harmonia.model.cim.Location` names the composite. No dedicated actor or service subclasses for a site.

Direct record specialisations below DataObject retain the prior citable information examples where their own structure matters. A report containing a panel can still be one information concept. Classify actors and services directly where possible. Use ordinary Association for the EIS practitioner–organisation meaning. Preserve clinical Composition separately from the edge type and technology Device separately from equipment.

The former resource tree supplies source constraints only. For example `net.fhirfactory.harmonia.model.cim.Patient` and a possible external `net.fhirfactory.harmonia.model.fhir.Patient` have separate contracts. The latter illustrates naming only. No external resource library is proposed. Relationship and composite classes inherit ordinary Element inspection without a second management layer.

## Element inspection

Keep the [local key and reference rules](../candidate-revision/02-element.md). The following inspection surface and [lightweight aspects](04-aspects.md) supersede the earlier enum and set. These are method signatures on Element, with bodies omitted.

```java
List<LocalIdentifier> localIdentifiers();
List<LocalIdentifier> identifiersIn(String scope, String qualifier);
List<Element> children();
List<Element> descendants();
Optional<Element> findLocal(LocalIdentifier key);
List<InternalReference> internalReferences();
List<InternalReference> referencesInSubtree();
List<Relationship> relationships();
List<DataConceptAspect> aspects();
```

* A LocalIdentifier is the exact, root-scoped tuple of scope, qualifier and value. Validate uniqueness across the root. A Local target must resolve exactly once there. findLocal inspects self and contained descendants only, returning empty outside the searched subtree.
* Derive children from contained fields in declared field and occurrence order. Containment is finite, single-parent and acyclic. Descendants use depth-first pre-order excluding self. Never follow links during traversal. A cycle of links is safe.
* Expose read-only lists. Inspect references on the element, including its value fields and aspect qualifications, once per occurrence. referencesInSubtree includes self then descendants. Named fields contribute directly to these views without a second editable list. relationships filters direct children for Relationship instances. A reference to an outside edge remains visible as a reference only.
* Snapshot binds an exact core InformationUnitReference. Current carries an exact anchor for a separately authorised request for current state. Inspection returns the supplied values unchanged. Only the host can obtain a newer revision or report it unavailable. No persistence, lookup service, parent pointer or lifecycle code belongs in Element.
