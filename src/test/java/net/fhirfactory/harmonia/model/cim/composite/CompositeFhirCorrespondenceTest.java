package net.fhirfactory.harmonia.model.cim.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class CompositeFhirCorrespondenceTest {
    private static final List<Correspondence> CORRESPONDENCE = List.of(
            qualified("Patient.id", "Patient.localIdentifiers; mapping policy is external"),
            supported("Patient.identifier", "Patient.identifiers"),
            supported("Patient.active", "Patient.active"),
            supported("Patient.name", "Patient.names"),
            supported("Patient.telecom", "Patient.telecom"),
            qualified("Patient.gender", "Patient.gender Coding and patient-role aspect"),
            supported("Patient.birthDate", "Patient.birthDate FhirDate"),
            supported("Patient.address", "Patient.addresses"),
            qualified("Patient.generalPractitioner", "Patient.generalPractitioners Reference"),
            qualified("Patient.managingOrganization", "Patient.managingOrganization Reference and Association"),
            deferred("Patient.contact", "Not separately represented as a contact person group"),
            deferred("Patient.link", "No patient-link group or link-type semantics"),
            deferred("Patient.communication", "No communication preference structure"),
            deferred("Patient.meta.versionId", "Composite has no structural source-version field"),
            unsupported("Patient.multipleBirth[x]", "No multiple-birth choice is included in this slice"),
            supported("PractitionerRole.identifier", "PractitionerRole.identifiers"),
            supported("PractitionerRole.active", "PractitionerRole.active"),
            supported("PractitionerRole.period", "PractitionerRole.period Period"),
            qualified("PractitionerRole.practitioner", "Practitioner Reference and Snapshot affiliation"),
            qualified("PractitionerRole.organization", "Organization Reference and Snapshot association"),
            supported("PractitionerRole.code", "PractitionerRole.codes CodeableConcept occurrences"),
            supported("PractitionerRole.specialty", "PractitionerRole.specialties CodeableConcept occurrences"),
            qualified("PractitionerRole.location", "Location References and directed Association links"),
            supported("PractitionerRole.availability", "PractitionerRole.availability Availability"),
            supported("PractitionerRole.contact", "PractitionerRole.contacts ExtendedContactDetail"),
            supported("Encounter.identifier", "Encounter.identifiers"),
            supported("Encounter.status", "Encounter.status Coding"),
            supported("Encounter.class", "Encounter.classes CodeableConcept occurrences"),
            qualified("Encounter.subject", "Subject Reference and Snapshot Association"),
            qualified("Encounter.serviceProvider", "Service-provider Reference and Snapshot Association"),
            qualified("Encounter.participant", "Participation groups and Assignment relationships"),
            qualified("Encounter.location", "Stay groups with source Reference and Snapshot binding"),
            supported("Encounter.plannedStartDate", "Encounter.plannedStartDate FhirDateTime"),
            supported("Encounter.plannedEndDate", "Encounter.plannedEndDate FhirDateTime"),
            supported("Encounter.actualPeriod", "Encounter.actualPeriod Period"),
            deferred("Encounter.reason", "No reason-code or reason-reference group"),
            deferred("Encounter.diagnosis", "No diagnosis group"),
            supported("CarePlan.identifier", "CarePlan.identifiers"),
            supported("CarePlan.status", "CarePlan.status Coding"),
            supported("CarePlan.intent", "CarePlan.intent Coding"),
            supported("CarePlan.category", "CarePlan.categories CodeableConcept occurrences"),
            supported("CarePlan.title", "CarePlan.title"),
            qualified("CarePlan.subject", "Subject Reference and Snapshot Association"),
            qualified("CarePlan.custodian", "Custodian Reference and Snapshot Association"),
            qualified("CarePlan.goal", "Source Reference and independent Goal Snapshot Association"),
            qualified("CarePlan.activity", "Contained BusinessProcess and Composition with plannedActivityReference"),
            supported("CarePlan.period", "CarePlan.period Period"),
            supported("CarePlan.created", "CarePlan.created FhirDateTime"),
            deferred("CarePlan.activity.performedActivity", "No performed-activity CodeableReference values"),
            deferred("CarePlan.activity.progress", "No progress Annotation occurrences"),
            deferred("CarePlan.careTeam", "Responsible role is only aspect-qualified; no careTeam group"),
            deferred("CarePlan.addresses", "No plan-address group or semantics"));

    @Test
    void correspondenceTableCoversAllFourResourcesAndLabelsEveryMappingDisposition() {
        Map<String, Correspondence> byPath = CORRESPONDENCE.stream().collect(
                Collectors.toMap(Correspondence::fhirPath, Function.identity()));

        assertEquals(CORRESPONDENCE.size(), byPath.size());
        assertEquals(EnumSet.allOf(Status.class), CORRESPONDENCE.stream()
                .map(Correspondence::status).collect(Collectors.toCollection(() -> EnumSet.noneOf(Status.class))));
        assertTrue(byPath.keySet().stream().anyMatch(path -> path.startsWith("Patient.")));
        assertTrue(byPath.keySet().stream().anyMatch(path -> path.startsWith("PractitionerRole.")));
        assertTrue(byPath.keySet().stream().anyMatch(path -> path.startsWith("Encounter.")));
        assertTrue(byPath.keySet().stream().anyMatch(path -> path.startsWith("CarePlan.")));
        assertEquals(Status.DEFERRED, byPath.get("Patient.contact").status());
        assertEquals(Status.UNSUPPORTED, byPath.get("Patient.multipleBirth[x]").status());
        assertEquals(Status.DEFERRED, byPath.get("CarePlan.activity.performedActivity").status());
        assertTrue(byPath.values().stream().allMatch(mapping -> !mapping.hcimLocation().isBlank()
                && !mapping.disposition().isBlank()));
    }

    @Test
    void representativeFixtureValuesRemainAvailableAtTheirNativeHcimLocations() {
        HealthcareCompositeFixtures fixture = HealthcareCompositeFixtures.create();

        assertEquals("000104", fixture.patient.identifiers().getFirst().value());
        assertEquals("1988", fixture.patient.birthDate().orElseThrow().value());
        assertEquals("sonographer", fixture.practitionerRole.codes().getFirst().coding().getFirst().code());
        assertEquals("2026-12-14T09:00:00+11:00", fixture.encounter.plannedStartDate().orElseThrow().value());
        assertEquals("in-progress", fixture.encounter.status().orElseThrow().code());
        assertEquals("Goal/mobility-1", fixture.carePlan.goals().getFirst().reference());
        assertEquals("ServiceRequest/SR-104-1",
                fixture.carePlan.activities().getFirst().plannedActivityReference().reference());
    }

    private static Correspondence supported(String path, String location) {
        return new Correspondence(path, location, Status.SUPPORTED, "Selected value has a direct native representation");
    }

    private static Correspondence qualified(String path, String location) {
        return new Correspondence(path, location, Status.QUALIFIED,
                "A source designation is retained with HCIM relationship or semantic qualification");
    }

    private static Correspondence deferred(String path, String reason) {
        return new Correspondence(path, "No current field", Status.DEFERRED, reason);
    }

    private static Correspondence unsupported(String path, String reason) {
        return new Correspondence(path, "No current field", Status.UNSUPPORTED, reason);
    }

    private record Correspondence(String fhirPath, String hcimLocation, Status status, String disposition) {
    }

    private enum Status {
        SUPPORTED,
        QUALIFIED,
        DEFERRED,
        UNSUPPORTED
    }
}