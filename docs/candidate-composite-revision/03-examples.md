# 3 · Five composite sketches

These candidate Java excerpts use ordinary fields in `net.fhirfactory.harmonia.model.cim`. Constructors, most accessors and unrelated fields are omitted. Singular fields may be absent where the source or projection permits. Lists preserve occurrence order and repetitions. Retain absence reasons, primitive metadata and source grouping under the preservation contract.

Use a typed field for a contained object, a domain `Reference` for an external designation and an `InternalReference` for local navigation or an IU binding. Keep a source Reference even when unresolved. A binding never replaces the original designation. The [Element methods](02-hierarchy.md#element-inspection) inspect the same fields without fetching anything.

## Location

```java
public class Location extends CompositeBusinessElement {
    private net.fhirfactory.harmonia.model.cim.spatial.Location place;
    private List<BusinessActor> operationalUnits;
    private List<BusinessService> services;
    private List<Association> hosting;
    private List<Association> operators;

    public List<BusinessActor> operationalUnits() { return List.copyOf(operationalUnits); }
    public List<BusinessService> services() { return List.copyOf(services); }
}
```

In the separate package `net.fhirfactory.harmonia.model.cim.spatial` the direct place retains its own semantics.

```java
public class Location extends net.fhirfactory.harmonia.model.cim.archimate.Location {
    private Address address;
    private CodeableConcept form;
    private Position position;
}
record Position(Decimal longitude, Decimal latitude, Decimal altitude) {}
```

Ward W contains a place and services S and T. Hosting associations connect each to W. Operator associations connect S to unit U and T to another organisation. S also runs at W2. Keep operationalStatus Coding separate from hosting periods. A virtual place alone needs neither a Facility nor an inferred operator.

**One independent unit.** Suppose W includes an authorised copy of U. The transform receives the established core reference for U revision 3 and includes a Snapshot on that copy through its Element references. The caller can inspect the binding directly.

```java
InformationUnitReference unitRevision = new InformationUnitReference(unitTopic, unitId, 3L);
InternalReference pin = new Snapshot(unitRevision);
// After construction, inspect the supplied pin on the embedded actor.
boolean citesRevision = ward.operationalUnits().get(0).internalReferences().contains(pin);
```

A Local endpoint targets the keyed copy within W. If U advances to revision 4, W still represents revision 3. If only a reference is permitted, omit the copy and use the Snapshot as the operator endpoint. The Java field creates no IU and confers no shared lifecycle.

## Patient

```java
public class Patient extends CompositeBusinessElement {
    private BusinessActor person;
    private BusinessRole patientDisposition;
    private BusinessObject patientDemographics;
    private BusinessObject administration;
    private Assignment registration;
    private List<Reference> generalPractitioners;
    private Reference managingOrganization;

    public BusinessRole patientDisposition() { return patientDisposition; }
}
```

Registration 007 has two HumanName occurrences with distinct use and Period, a year-precision birthDate and an issuer-scoped Identifier. Keep demographics separate from administrative identifiers, active, contacts, communication preferences and Patient.link types. A GP reference can name an organisation, practitioner or practitioner role. Record administration does not establish care delivery, nor contact status guardianship.

The registration Assignment connects a supported person to the local patient role. For a reconciled actor A held only in an independent IU, leave person absent and use Snapshot(A revision 8) as the source endpoint. A can also be practitioner, employee or carer. Neither merge on demographics nor mint people per resource type. Without a match retain the source-scoped registration and supported role. For an animal preserve subject evidence without asserting a human. Record activity and patient disposition remain distinct.

## PractitionerRole

```java
public class PractitionerRole extends CompositeBusinessElement {
    private List<Identifier> identifiers;
    private Reference practitioner;
    private Reference organization;
    private Association affiliation;
    private List<BusinessRole> professionalRoles;
    private List<Assignment> allocations;
    private List<CodeableConcept> codes;
    private List<CodeableConcept> specialties;
    private Period period;
    private List<Availability> availability;
    private List<Reference> services;
    private List<Reference> locations;
}
```

A clinic defines an unfilled sonographer position with Tuesday availability and service S revision 2. Keep the service Reference and exact binding where established. A practitioner is optional. An evidenced engagement between A and clinic O supports affiliation. A roster supports a separate planned Assignment to a role. Neither establishes attendance. When affiliation is managed separately, cite its Snapshot in the inherited references and omit the local edge unless an authorised copy is required.

Read [fulfilment assertions](04-aspects.md) through aspects() on the relevant element. Retain active, characteristic, communication, ExtendedContactDetail and endpoint references. Keep multiple codes for one role where appropriate. Validate service and location target kinds. Preserve source groups without pairing every location, code and service.

## Encounter

```java
record Participation(Reference actor, List<CodeableConcept> types,
                     Period period, InternalReference role) {}
record Stay(Reference location, Code status, Period period) {}

public class Encounter extends CompositeBusinessElement {
    private BusinessObject encounterRecord;
    private Reference subject;
    private Reference serviceProvider;
    private DateTime plannedStartDate;
    private DateTime plannedEndDate;
    private Period actualPeriod;
    private List<Participation> participants;
    private List<BusinessRole> roles;
    private List<Assignment> participantAssignments;
    private List<BusinessProcess> careActivities;
    private List<BusinessEvent> events;
    private List<Stay> locations;
    private List<CodeableConcept> classes;
}
```

Participation and Stay preserve repeated clinical groups. A visit for Patient revision 4 was planned at 09:00. Admission occurred at 09:12. Nurse A participated from 09:15 to 09:40, with an evidenced Assignment to a local triage role. The participant's Local reference identifies that role. Room L was occupied only from 09:20. Associate the activity with L for that interval, preserving any earlier reservation separately. Keep both class codes and the service provider. A plan alone creates no actual event. A group subject cannot establish attendance by every member.

## CarePlan

```java
record Activity(Reference plannedActivityReference,
                List<CodeableReference> performedActivity,
                List<Annotation> progress) {}

public class CarePlan extends CompositeBusinessElement {
    private BusinessObject plan;
    private Reference subject;
    private Reference custodian;
    private List<Reference> goals;
    private List<Activity> activities;
    private List<BusinessRole> careRoles;
    private List<BusinessProcess> intendedWork;
    private List<Reference> supportingInfo;
    private List<Association> goalSupport;
}
```

A rehabilitation plan names a custodian and references mobility Goal revision 5. An activity refers to ServiceRequest revision 2 for three sessions. Preserve the exact bindings alongside the source references when supplied. Record an explicit goal-support Association only where evidenced. One performedActivity points to a completed Procedure and another may be coded only. Retain each CodeableReference, progress and supporting evidence. One report cannot establish three sessions or goal achievement. Preserve intent, status, period, addresses, careTeam and replaces on the plan detail. Superseding a plan leaves prior evidence intact.
