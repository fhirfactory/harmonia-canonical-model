package net.fhirfactory.harmonia.model.cim.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import net.fhirfactory.harmonia.model.cim.ElementValidationException;
import net.fhirfactory.harmonia.model.cim.Local;
import net.fhirfactory.harmonia.model.cim.LocalIdentifier;
import net.fhirfactory.harmonia.model.cim.Patient;
import net.fhirfactory.harmonia.model.cim.Snapshot;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessRole;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.Assignment;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.Association;
import net.fhirfactory.harmonia.model.cim.datatypes.FhirDate;
import org.junit.jupiter.api.Test;

class PatientCompositeTest {
    @Test
    void representativePatientPreservesIdentityExternalIdentifiersAndContainedElements() {
        HealthcareCompositeFixtures fixture = HealthcareCompositeFixtures.create();
        Patient patient = fixture.patient;
        LocalIdentifier patientKey = patient.localIdentifiers().getFirst();
        LocalIdentifier personKey = HealthcareCompositeFixtures.key("person", "person-104");
        LocalIdentifier roleKey = HealthcareCompositeFixtures.key("patient-role", "role-104");

        patient.validate();

        assertEquals(2, patient.identifiers().size());
        assertEquals(List.of("000104", "MR-4104"),
                patient.identifiers().stream().map(identifier -> identifier.value()).toList());
        assertNotEquals(patientKey.value(), patient.identifiers().getFirst().value());
        assertEquals(2, patient.names().size());
        assertEquals(List.of("Ari", "Lee"), patient.names().getFirst().given());
        assertEquals(2, patient.telecom().size());
        assertEquals("Melbourne", patient.addresses().getFirst().city());
        assertEquals(new FhirDate("1988"), patient.birthDate().orElseThrow());
        assertEquals("female", patient.gender().orElseThrow().code());
        assertTrue(patient.active().orElseThrow());
        assertSame(fixture.patient.person().orElseThrow(), patient.resolveLocal(new Local(personKey)).orElseThrow());
        assertSame(fixture.patient.patientRole().orElseThrow(), patient.resolveLocal(new Local(roleKey)).orElseThrow());
        assertTrue(patient.children().containsAll(List.of(patient.person().orElseThrow(),
                patient.patientRole().orElseThrow(), patient.demographics().orElseThrow(),
                patient.registration().orElseThrow(), patient.managingOrganizationLink().orElseThrow())));

        Assignment registration = patient.registration().orElseThrow();
        assertEquals(new Local(personKey), registration.source());
        assertEquals(new Local(roleKey), registration.target());
        Association organizationLink = patient.managingOrganizationLink().orElseThrow();
        assertTrue(organizationLink.directed());
        assertEquals(new Local(patientKey), organizationLink.source());
        assertSame(fixture.organizationRevision,
                ((Snapshot) organizationLink.target()).target());
        assertFalse(patient.children().contains(fixture.organization));
        assertThrows(UnsupportedOperationException.class, () -> patient.identifiers().clear());
    }

    @Test
    void registrationCanReferenceAnIndependentPersonWhenNoPersonElementIsOwned() {
        LocalIdentifier patientKey = HealthcareCompositeFixtures.key("patient", "unmatched-person-patient");
        LocalIdentifier roleKey = HealthcareCompositeFixtures.key("patient-role", "unmatched-person-role");
        Patient patient = new Patient(patientKey);
        BusinessRole role = new BusinessRole();
        role.addLocalIdentifier(roleKey);
        Snapshot person = new Snapshot(HealthcareCompositeFixtures.reference("Person", 8));
        patient.setPatientRole(role);
        patient.setRegistration(new Assignment(person, new Local(roleKey)));

        patient.validate();

        assertTrue(patient.person().isEmpty());
        assertSame(role, patient.resolveLocal(new Local(roleKey)).orElseThrow());
        assertSame(person, patient.registration().orElseThrow().source());
        assertTrue(patient.children().contains(role));
        assertFalse(patient.children().contains(person));
    }

    @Test
    void requiredIdentityAndRootWideDuplicateIdentityAreRejected() {
        assertThrows(NullPointerException.class, () -> new Patient(null));

        LocalIdentifier repeated = HealthcareCompositeFixtures.key("patient", "same-key");
        Patient patient = new Patient(repeated);
        BusinessRole role = new BusinessRole();
        role.addLocalIdentifier(repeated);
        patient.setPatientRole(role);

        ElementValidationException failure = assertThrows(ElementValidationException.class, patient::validate);
        assertEquals(ElementValidationException.Reason.DUPLICATE_LOCAL_IDENTIFIER, failure.reason());
        assertThrows(NullPointerException.class, () -> patient.setNames(null));
    }
}