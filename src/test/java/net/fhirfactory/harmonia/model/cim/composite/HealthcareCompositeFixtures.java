package net.fhirfactory.harmonia.model.cim.composite;

import java.nio.charset.StandardCharsets;
import java.time.DayOfWeek;
import java.util.List;
import java.util.UUID;
import net.fhirfactory.harmonia.model.cim.CarePlan;
import net.fhirfactory.harmonia.model.cim.DataConceptAspect;
import net.fhirfactory.harmonia.model.cim.ElementDigest;
import net.fhirfactory.harmonia.model.cim.ElementDigestEntry;
import net.fhirfactory.harmonia.model.cim.Encounter;
import net.fhirfactory.harmonia.model.cim.Local;
import net.fhirfactory.harmonia.model.cim.LocalIdentifier;
import net.fhirfactory.harmonia.model.cim.Patient;
import net.fhirfactory.harmonia.model.cim.PractitionerRole;
import net.fhirfactory.harmonia.model.cim.Snapshot;
import net.fhirfactory.harmonia.model.cim.archimate.Location;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessActor;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessEvent;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessObject;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessProcess;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessRole;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.Assignment;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.Association;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.Composition;
import net.fhirfactory.harmonia.model.cim.datatypes.Address;
import net.fhirfactory.harmonia.model.cim.datatypes.AddressType;
import net.fhirfactory.harmonia.model.cim.datatypes.AddressUse;
import net.fhirfactory.harmonia.model.cim.datatypes.Availability;
import net.fhirfactory.harmonia.model.cim.datatypes.CodeableConcept;
import net.fhirfactory.harmonia.model.cim.datatypes.Coding;
import net.fhirfactory.harmonia.model.cim.datatypes.ContactPoint;
import net.fhirfactory.harmonia.model.cim.datatypes.ContactPointSystem;
import net.fhirfactory.harmonia.model.cim.datatypes.ContactPointUse;
import net.fhirfactory.harmonia.model.cim.datatypes.ExtendedContactDetail;
import net.fhirfactory.harmonia.model.cim.datatypes.FhirDate;
import net.fhirfactory.harmonia.model.cim.datatypes.FhirDateTime;
import net.fhirfactory.harmonia.model.cim.datatypes.FhirTime;
import net.fhirfactory.harmonia.model.cim.datatypes.HumanName;
import net.fhirfactory.harmonia.model.cim.datatypes.Identifier;
import net.fhirfactory.harmonia.model.cim.datatypes.IdentifierUse;
import net.fhirfactory.harmonia.model.cim.datatypes.NameUse;
import net.fhirfactory.harmonia.model.cim.datatypes.Period;
import net.fhirfactory.harmonia.model.cim.datatypes.Reference;
import net.fhirfactory.harmonia.model.core.naming.Topic;
import net.fhirfactory.harmonia.model.core.operations.entity.datatypes.InformationUnitReference;

final class HealthcareCompositeFixtures {
    final Patient patient;
    final PractitionerRole practitionerRole;
    final Encounter encounter;
    final CarePlan carePlan;
    final BusinessActor practitioner;
    final BusinessActor organization;
    final Location firstLocation;
    final Location secondLocation;
    final BusinessObject goal;
    final InformationUnitReference patientRevision;
    final InformationUnitReference practitionerRevision;
    final InformationUnitReference organizationRevision;
    final InformationUnitReference practitionerRoleRevision;
    final InformationUnitReference firstLocationRevision;
    final InformationUnitReference secondLocationRevision;
    final InformationUnitReference goalRevision;

    static HealthcareCompositeFixtures create() {
        return new HealthcareCompositeFixtures();
    }

    private HealthcareCompositeFixtures() {
        patientRevision = reference("Patient", 4);
        practitionerRevision = reference("Practitioner", 7);
        organizationRevision = reference("Organization", 2);
        practitionerRoleRevision = reference("PractitionerRole", 3);
        firstLocationRevision = reference("Location-East", 6);
        secondLocationRevision = reference("Location-West", 5);
        goalRevision = reference("Goal-Mobility", 5);

        practitioner = new BusinessActor(digest("practitioner", 8));
        practitioner.addLocalIdentifier(key("practitioner", "practitioner-731"));
        organization = new BusinessActor(digest("organization", 12));
        organization.addLocalIdentifier(key("organization", "organization-204"));
        firstLocation = new Location();
        firstLocation.addLocalIdentifier(key("location", "location-east"));
        secondLocation = new Location();
        secondLocation.addLocalIdentifier(key("location", "location-west"));

        patient = patient();
        practitionerRole = practitionerRole();
        encounter = encounter();
        goal = goal();
        carePlan = carePlan();
    }

    private Patient patient() {
        LocalIdentifier identity = key("patient", "patient-104");
        Patient value = new Patient(identity, digest("patient", 11, 40));
        BusinessActor person = new BusinessActor(digest("person", 3));
        LocalIdentifier personKey = key("person", "person-104");
        person.addLocalIdentifier(personKey);
        BusinessRole patientRole = new BusinessRole(digest("patient-role", 9));
        LocalIdentifier patientRoleKey = key("patient-role", "role-104");
        patientRole.addLocalIdentifier(patientRoleKey);
        BusinessObject demographics = new BusinessObject(digest("demographics", 15));
        demographics.addLocalIdentifier(key("demographics", "demographics-104"));
        DataConceptAspect demographicAssertion = new DataConceptAspect(coding("demographic-record"));
        demographicAssertion.setContext(new Local(identity));
        demographics.addAspect(demographicAssertion);

        value.setPerson(person);
        value.setPatientRole(patientRole);
        value.setDemographics(demographics);
        Assignment registration = new Assignment(new Local(personKey), new Local(patientRoleKey));
        registration.setMeaning(coding("registered-as-patient"));
        value.setRegistration(registration);
        value.addIdentifier(identifier("https://id.example.test/patient", "000104", IdentifierUse.OFFICIAL));
        value.addIdentifier(identifier("https://clinic.example.test/medical-record", "MR-4104",
                IdentifierUse.SECONDARY));
        value.setActive(true);
        value.addName(new HumanName(NameUse.OFFICIAL, null, "Tan", List.of("Ari", "Lee"),
                List.of(), List.of(), Period.of(new FhirDateTime("2024"), new FhirDateTime("2028"))));
        value.addName(new HumanName(NameUse.USUAL, "Ari Tan", null, List.of(), List.of(), List.of(), null));
        value.addTelecom(new ContactPoint(ContactPointSystem.EMAIL, "ari.tan@example.test",
                ContactPointUse.HOME, 1, null));
        value.addTelecom(new ContactPoint(ContactPointSystem.PHONE, "+61-3-5550-0104",
                ContactPointUse.MOBILE, 2, null));
        value.setGender(coding("female"));
        value.setBirthDate(new FhirDate("1988"));
        value.addAddress(new Address(AddressUse.HOME, AddressType.BOTH, null,
                List.of("12 Health Street"), "Melbourne", "Central", "VIC", "3000", "AU", null));
        value.addGeneralPractitioner(new Reference("PractitionerRole/sonographer-1", null, null,
                "Clinic sonographer"));
        value.setManagingOrganization(new Reference("Organization/204", null, null, "North Clinic"));
        value.setManagingOrganizationLink(new Association(new Local(identity), new Snapshot(organizationRevision), true));
        DataConceptAspect roleActive = new DataConceptAspect(coding("active-patient-role"));
        roleActive.setContext(new Local(identity));
        roleActive.setEffective(Period.of(new FhirDateTime("2026-01-01"), new FhirDateTime("2027-12-31")));
        patientRole.addAspect(roleActive);
        return value;
    }

    private PractitionerRole practitionerRole() {
        LocalIdentifier identity = key("practitioner-role", "role-sonographer-1");
        PractitionerRole value = new PractitionerRole(identity, digest("practitioner-role", 6, 25));
        BusinessRole role = new BusinessRole(digest("professional-role", 13));
        LocalIdentifier roleKey = key("professional-role", "sonographer");
        role.addLocalIdentifier(roleKey);
        role.addAspect(new DataConceptAspect(coding("sonographer-capability")));
        value.addProfessionalRole(role);
        value.addAllocation(new Assignment(new Snapshot(practitionerRevision), new Local(roleKey)));
        value.setAffiliation(new Association(new Snapshot(practitionerRevision),
                new Snapshot(organizationRevision), true));
        value.setOrganizationLink(new Association(new Local(identity), new Snapshot(organizationRevision), true));
        value.addLocationLink(new Association(new Local(identity), new Snapshot(firstLocationRevision), true));
        value.addLocationLink(new Association(new Local(identity), new Snapshot(secondLocationRevision), true));
        value.addIdentifier(identifier("https://directory.example.test/practitioner-role", "000731-204",
                IdentifierUse.OFFICIAL));
        value.setActive(true);
        value.setPeriod(Period.of(new FhirDateTime("2024"), new FhirDateTime("2028")));
        value.setPractitioner(new Reference("Practitioner/000731", null, null, "Dr Ari Tan"));
        value.setOrganization(new Reference("Organization/204", null, null, "North Clinic"));
        value.addCode(concept("sonographer"));
        value.addSpecialty(concept("diagnostic-imaging"));
        value.addLocation(new Reference("Location/east", null, null, "North Clinic Imaging"));
        value.addLocation(new Reference("Location/west", null, null, "West Clinic Imaging"));
        value.addAvailability(new Availability(List.of(new Availability.AvailableTime(
                        List.of(DayOfWeek.TUESDAY), false, new FhirTime("09:00:00"), new FhirTime("17:00:00"))),
                List.of(new Availability.NotAvailableTime("Annual closure",
                        Period.of(new FhirDateTime("2026-12-24"), new FhirDateTime("2026-12-26"))))));
        value.addContact(new ExtendedContactDetail(null,
                List.of(new HumanName(NameUse.OFFICIAL, null, "Tan", List.of("Ari"), List.of(), List.of(), null)),
                List.of(new ContactPoint(ContactPointSystem.EMAIL, "ari.tan@example.test",
                        ContactPointUse.WORK, 1, null)), null, null, null));
        DataConceptAspect active = new DataConceptAspect(coding("active-directory-role"));
        active.setEvidence(new Snapshot(practitionerRevision));
        value.addAspect(active);
        return value;
    }

    private Encounter encounter() {
        LocalIdentifier identity = key("encounter", "encounter-9021");
        Encounter value = new Encounter(identity, digest("encounter", 5, 18));
        value.addIdentifier(identifier("https://hospital.example.test/encounter", "E-9021",
                IdentifierUse.OFFICIAL));
        value.setStatus(coding("in-progress"));
        value.addClass(concept("ambulatory"));
        value.addClass(concept("outpatient-imaging"));
        value.setSubject(new Reference("Patient/000104", null, null, "Ari Tan"));
        value.setServiceProvider(new Reference("Organization/204", null, null, "North Clinic"));
        value.setSubjectLink(new Association(new Local(identity), new Snapshot(patientRevision), true));
        value.setServiceProviderLink(new Association(new Local(identity), new Snapshot(organizationRevision), true));
        value.setPlannedStartDate(new FhirDateTime("2026-12-14T09:00:00+11:00"));
        value.setPlannedEndDate(new FhirDateTime("2026-12-14T10:00:00+11:00"));
        value.setActualPeriod(Period.of(new FhirDateTime("2026-12-14T09:12:00+11:00"),
                new FhirDateTime("2026-12-14T09:52:00+11:00")));

        BusinessRole triageRole = new BusinessRole(digest("encounter-participant-role", 21));
        LocalIdentifier triageKey = key("encounter-participant-role", "triage-9021");
        triageRole.addLocalIdentifier(triageKey);
        value.addRole(triageRole);
        Assignment participation = new Assignment(new Snapshot(practitionerRoleRevision), new Local(triageKey));
        participation.setMeaning(coding("participated-in-encounter"));
        DataConceptAspect participationEvidence = new DataConceptAspect(coding("participant-evidence"));
        participationEvidence.setContext(new Local(triageKey));
        participationEvidence.setEvidence(new Snapshot(practitionerRoleRevision));
        participation.addAspect(participationEvidence);
        value.addParticipantAssignment(participation);
        BusinessEvent admission = new BusinessEvent(digest("encounter-event", 26));
        admission.addLocalIdentifier(key("encounter-event", "admission-9021"));
        value.addEvent(admission);
        value.addParticipant(new Encounter.Participation(
                new Reference("PractitionerRole/sonographer-1", null, null, "North Clinic sonographer"),
                List.of(concept("performer")),
                Period.of(new FhirDateTime("2026-12-14T09:15:00+11:00"),
                        new FhirDateTime("2026-12-14T09:40:00+11:00")), new Local(triageKey)));
        value.addParticipant(new Encounter.Participation(
                new Reference("Practitioner/000731", null, null, "Dr Ari Tan"), List.of(concept("attender")),
                Period.of(new FhirDateTime("2026-12-14T09:12:00+11:00"),
                        new FhirDateTime("2026-12-14T09:52:00+11:00")), null));
        value.addLocation(new Encounter.Stay(new Reference("Location/east", null, null, "Imaging Room 2"),
                new Snapshot(firstLocationRevision), coding("active"),
                Period.of(new FhirDateTime("2026-12-14T09:20:00+11:00"),
                        new FhirDateTime("2026-12-14T09:52:00+11:00"))));
        value.addLocation(new Encounter.Stay(new Reference("Location/west", null, null, "Recovery Bay 1"),
                new Snapshot(secondLocationRevision), coding("completed"),
                Period.of(new FhirDateTime("2026-12-14T09:52:00+11:00"),
                        new FhirDateTime("2026-12-14T10:05:00+11:00"))));
        return value;
    }

    private BusinessObject goal() {
        BusinessObject value = new BusinessObject(digest("goal", 17));
        value.addLocalIdentifier(key("goal", "mobility-goal-1"));
        value.addAspect(new DataConceptAspect(coding("improve-independent-mobility")));
        return value;
    }

    private CarePlan carePlan() {
        LocalIdentifier identity = key("care-plan", "rehabilitation-104");
        CarePlan value = new CarePlan(identity, digest("care-plan", 2, 19));
        value.addIdentifier(identifier("https://clinic.example.test/care-plan", "CP-104",
                IdentifierUse.OFFICIAL));
        value.setStatus(coding("active"));
        value.setIntent(coding("plan"));
        value.addCategory(concept("rehabilitation"));
        value.setTitle("Mobility rehabilitation plan");
        value.setPeriod(Period.of(new FhirDateTime("2026-12-01"), new FhirDateTime("2027-03-31")));
        value.setCreated(new FhirDateTime("2026-12-14T08:30:00+11:00"));
        value.setSubject(new Reference("Patient/000104", null, null, "Ari Tan"));
        value.setCustodian(new Reference("Organization/204", null, null, "North Clinic"));
        value.setSubjectLink(new Association(new Local(identity), new Snapshot(patientRevision), true));
        value.setCustodianLink(new Association(new Local(identity), new Snapshot(organizationRevision), true));
        value.addGoal(new Reference("Goal/mobility-1", null, null, "Improve independent mobility"));
        value.addGoalLink(new Association(new Local(identity), new Snapshot(goalRevision), true));

        BusinessProcess exercise = plannedWork("exercise-session-1", identity);
        BusinessProcess assessment = plannedWork("mobility-assessment-1", identity);
        Reference exerciseReference = new Reference("ServiceRequest/SR-104-1", null, null,
                "Supervised mobility exercises");
        Reference assessmentReference = new Reference("ServiceRequest/SR-104-2", null, null,
                "Mobility assessment");
        value.addActivity(new CarePlan.Activity(exercise, exerciseReference));
        value.addActivity(new CarePlan.Activity(assessment, assessmentReference));
        LocalIdentifier exerciseKey = exercise.localIdentifiers().getFirst();
        LocalIdentifier assessmentKey = assessment.localIdentifiers().getFirst();
        value.addActivityComposition(new Composition(new Local(identity), new Local(exerciseKey)));
        value.addActivityComposition(new Composition(new Local(identity), new Local(assessmentKey)));
        value.addGoalSupport(new Association(new Local(exerciseKey), new Snapshot(goalRevision), true));
        return value;
    }

    private BusinessProcess plannedWork(String value, LocalIdentifier planIdentity) {
        BusinessProcess work = new BusinessProcess(digest("planned-work-" + value, 7));
        work.addLocalIdentifier(key("planned-work", value));
        DataConceptAspect intent = new DataConceptAspect(coding("planned-activity"));
        intent.setContext(new Local(planIdentity));
        work.addAspect(intent);
        DataConceptAspect responsibleRole = new DataConceptAspect(coding("responsible-role"));
        responsibleRole.setEvidence(new Snapshot(practitionerRoleRevision));
        work.addAspect(responsibleRole);
        return work;
    }

    static LocalIdentifier key(String qualifier, String value) {
        return new LocalIdentifier("hcim-composite-fixture", qualifier, value);
    }

    static InformationUnitReference reference(String concept, long revision) {
        Topic topic = Topic.builder().addEntry("FixtureResource", concept).build();
        UUID id = UUID.nameUUIDFromBytes(concept.getBytes(StandardCharsets.UTF_8));
        return new InformationUnitReference(topic, id, revision);
    }

    static ElementDigest digest(String qualifier, int... sequences) {
        List<ElementDigestEntry> entries = java.util.Arrays.stream(sequences)
                .mapToObj(sequence -> new ElementDigestEntry(sequence,
                        Topic.builder().addEntry("FixtureQualifier", qualifier).build(),
                        Topic.builder().addEntry("FixtureStructure", "FHIR-R5-Example").build(),
                        qualifier + "-value-" + sequence))
                .toList();
        return ElementDigest.of(entries);
    }

    static Coding coding(String code) {
        return new Coding("https://terminology.example.test/healthcare", "1.0", code, code);
    }

    static CodeableConcept concept(String code) {
        return new CodeableConcept(List.of(coding(code)), code);
    }

    private static Identifier identifier(String system, String value, IdentifierUse use) {
        return new Identifier(use, null, system, value, null, null);
    }
}