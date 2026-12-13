# 1 · EIS-derived class hierarchy

[Architecture](README.md) · [Values](03-datatypes.md) · [Relationships](04-relationships.md)

## Baseline and notation

Inspected working sources under ~/Development/code/scratchpad. In eis-service (HEAD c969426, including local additions) use eis-service-model/src/main/java/net/fhirfactory/eis/model/{archimate,fhir}. In dricats-platform (HEAD 9f26bc4) use model/core/src/main/java/net/fhirfactory/dricats. These are historical design evidence. The [earlier comparison](../hcim-class-model.md) identifies the files.

In EIS, common/ElementBase is abstract, seven abstract layer bases own concrete subclasses and relationship/Relationship is also abstract. Preserve those direct edges below except the connector correction. Rename ElementBase to cim.Element. DRICATS reference/archimate/common places ElementBase and RelationshipBase beside one another under ManagedObject. Retain its useful distinction between identity scope and effective dates. Leave its inherited security labels, metadata and single alternative per URI behind.

Each indented line gives **direct subclasses** of the preceding less-indented parent. A comma separates siblings. Only names with `*` are abstract. Names are relative to cim, with separate layer and fhir packages to avoid collisions. This tree covers the semantic classes, excluding composed datatypes, profile constraints and native library internals. FHIR resource specialisations are marked F. Resource names without F on the strategy and technology branches retain ArchiMate meaning.

~~~text
Element*
  StrategyElement*
    Resource, Capability, CourseOfAction, ValueStream
  MotivationElement*
    Stakeholder, Driver, Assessment, Goal, Outcome, Principle, Requirement, Constraint, Meaning, Value
  BusinessElement*
    BusinessActor
      Person (F)
        Practitioner (F), PatientActor
      Organization (F), RelatedPerson (F)
    BusinessRole, BusinessCollaboration, BusinessInterface
    BusinessProcess, BusinessFunction, BusinessInteraction, BusinessEvent
    BusinessService
      HealthcareService (F)
    BusinessObject, Contract, Representation, Product
  ApplicationElement*
    ApplicationComponent, ApplicationCollaboration, ApplicationInterface
    ApplicationFunction, ApplicationInteraction, ApplicationProcess, ApplicationEvent, ApplicationService
    DataObject
      Responsibility, Twin, MaintenanceReport, LaboratoryReport
      fhir.Resource*   [expanded below]
  TechnologyElement*
    Node, Device, SystemSoftware, TechnologyCollaboration, TechnologyInterface
    Path, CommunicationNetwork, TechnologyFunction, TechnologyProcess, TechnologyInteraction
    TechnologyEvent, TechnologyService, Artifact
  PhysicalElement*
    Equipment
      MedicalDevice
    Facility, DistributionNetwork, Material
  ImplementationElement*
    WorkPackage, Deliverable, ImplementationEvent, Plateau, Gap
  Grouping
  Location
    HealthcareLocation (F)
  Relationship*
    Composition, Aggregation, Assignment, Realization, Serving, Access, Influence
    Association
      RoleAssociation
    Triggering, Flow, Specialization
  Junction*
    AndJunction, OrJunction
~~~

Add ValueStream, Grouping and Location to close the [ArchiMate 3.2 inventory](../hcim-archimate.md). Junction moves up one level because a connector has incident relationships and no single source/target pair. Keep both concrete junctions. See [4](04-relationships.md) for constraints. Do not duplicate BusinessActor.assignedTo as a second editable edge list.

## FHIR placement

One canonical placement per R5 5.0.0 concrete name. The six F classes above use the following mapping. All other names in the expansion are F classes. A mapping defines the canonical meaning offered when its preconditions hold. Native resources stay native under AX-03. No Java multiple inheritance or mandatory HAPI dependency. Use a composed, typed source structure for supported resource fields, including DomainResource rules on the six outside the record branch. The native envelope stays with RAW.

| R5 name | Canonical class and EIS correspondence | Safe interpretation |
|---|---|---|
| Person | Person extends BusinessActor | Human demographic subject. Put Person-specific links and assurance in its resource detail, never require them on a Practitioner. No proof of a logged-in user. |
| Practitioner | Practitioner extends Person | Human with practitioner qualifications. No requirement for a second FHIR Person record or authority to practise at this site. |
| RelatedPerson | RelatedPerson extends BusinessActor | Preserve mandatory patient reference and relationship context. No implied guardianship. |
| Organization | Organization extends BusinessActor | EIS Organisation with FHIR spelling. Preserve partOf independently of service provision. |
| HealthcareService | HealthcareService extends BusinessService | Offered service. No automatic booking or availability guarantee. |
| Location | HealthcareLocation extends Location | A place or kind of place may be virtual. EIS BusinessActor would imply agency. Require separate evidence for a Facility. |

Person carries only common human semantics in inherited state. Constrain the actor projections to applicable participants. If a source supports only a record, preserve it under the native contract and withhold unsupported actor claims. No inference of performed behaviour from class membership.

~~~text
fhir.Resource*
  Binary, Bundle, Parameters
  fhir.DomainResource*
    Account, AdministrableProductDefinition, AdverseEvent, AllergyIntolerance, Appointment,
    AppointmentResponse, ArtifactAssessment, AuditEvent, Basic, BiologicallyDerivedProduct,
    BiologicallyDerivedProductDispense, BodyStructure, CarePlan, CareTeam, ChargeItem, Claim,
    ClaimResponse, ClinicalImpression, ClinicalUseDefinition, Communication, CommunicationRequest,
    Composition, Condition, Consent, Contract, Coverage, CoverageEligibilityRequest,
    CoverageEligibilityResponse, DetectedIssue, Device, DeviceAssociation, DeviceDefinition,
    DeviceDispense, DeviceMetric, DeviceRequest, DeviceUsage, DiagnosticReport, DocumentReference,
    Encounter, EncounterHistory, Endpoint, EnrollmentRequest, EnrollmentResponse, EpisodeOfCare,
    ExplanationOfBenefit, FamilyMemberHistory, Flag, FormularyItem, GenomicStudy, Goal, Group,
    GuidanceResponse, ImagingSelection, ImagingStudy, Immunization, ImmunizationEvaluation,
    ImmunizationRecommendation, Ingredient, InsurancePlan, InventoryItem, InventoryReport, Invoice,
    Linkage, List, ManufacturedItemDefinition, MeasureReport, Medication, MedicationAdministration,
    MedicationDispense, MedicationKnowledge, MedicationRequest, MedicationStatement,
    MedicinalProductDefinition, MessageHeader, MolecularSequence, NutritionIntake, NutritionOrder,
    NutritionProduct, Observation, ObservationDefinition, OperationOutcome, OrganizationAffiliation,
    PackagedProductDefinition, Patient, PaymentNotice, PaymentReconciliation, Permission,
    PractitionerRole, Procedure, Provenance, QuestionnaireResponse, RegulatedAuthorization,
    RequestOrchestration, ResearchStudy, ResearchSubject, RiskAssessment, Schedule, ServiceRequest,
    Slot, Specimen, SpecimenDefinition, Subscription, SubscriptionStatus, Substance,
    SubstanceDefinition, SubstanceNucleicAcid, SubstancePolymer, SubstanceProtein,
    SubstanceReferenceInformation, SubstanceSourceMaterial, SupplyDelivery, SupplyRequest, Task,
    TestReport, Transport, VerificationResult, VisionPrescription
    fhir.CanonicalResource*
      ActorDefinition, CapabilityStatement, CompartmentDefinition, ExampleScenario, GraphDefinition,
      ImplementationGuide, MessageDefinition, OperationDefinition, Requirements, SearchParameter,
      StructureDefinition, StructureMap, SubscriptionTopic, TerminologyCapabilities, TestPlan,
      TestScript
      fhir.MetadataResource*
        ActivityDefinition, ChargeItemDefinition, Citation, CodeSystem, ConceptMap, ConditionDefinition,
        EventDefinition, Evidence, EvidenceReport, EvidenceVariable, Library, Measure, NamingSystem,
        PlanDefinition, Questionnaire, ValueSet
~~~

The 3 + 117 + 16 + 16 record leaves and six specialisations cover all 158 names in the [R5 path and risk matrix](../hcim-fhir-r5.md). Retain its source paths and cautions, replacing its NativeRecord parent and R5 prefixes. Checked record grouping against org.hl7.fhir.r5 6.1.2.2 model sources (ListResource means List, omit the library's BaseBinary). These are structural groupings, subject to the [R5 definitions](https://hl7.org/fhir/R5/resourcelist.html) and exact profiles. They confer no inherited mandatory field beyond the applicable definition. A clinical request is a record of intent, a Procedure documents an event, and a PlanDefinition describes potential behaviour. None executes an ArchiMate process.

### A concrete composite

LaboratoryReport extends DataObject. It owns one fhir.DiagnosticReport and zero or more fhir.Observation snapshots in report order. Keep DiagnosticReport.result references intact, including unresolved references. Link each included result occurrence explicitly to its owned snapshot using Local. Require a unique local target for every included occurrence. Only embed the supported observations. Record the source path and authorisation for each inclusion. This keeps native reference semantics intact and gives the [worked transformation](05-boundary.md) a typed root. A snapshot can also carry an exact managed reference.

### Narrow corrections to EIS FHIR inheritance

* Patient can concern an animal. Keep Patient as a DomainResource record. Retain the EIS Person branch as PatientActor extends Person for evidenced human participation only. A resource link is unnecessary for that subclass to exist. Never coalesce Patient and Practitioner by name.
* EIS PractitionerRole extends Association. R5 allows either practitioner or organization to be absent and several locations and services. Preserve the full PractitionerRole record. Materialise RoleAssociation extends Association only for a supported pair with no stronger standard predicate, citing that record. Use Assignment for actual role allocation. Do not invent missing endpoints or form a Cartesian product.
* A FHIR Device record may concern software. Only independently established physical equipment supports MedicalDevice extends Equipment. Technology Device describes a computing resource. Likewise fhir.Composition is a clinical document structure, distinct from relationship.Composition. Use qualified names in ambiguous contexts.

**Root rule.** DataObject is the concrete ArchiMate application class. “HCIM DataObject” in the management rule also covers information representing any returned Element, including an actor or an edge. Its governed encoding represents that one root. No artificial DataObject superclass above the layers or second wrapping IU. An embedded value or an unconnected junction cannot be promoted merely to fill a list.
