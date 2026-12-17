package net.fhirfactory.harmonia.model.cim.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import net.fhirfactory.harmonia.model.cim.ElementValidationException;
import net.fhirfactory.harmonia.model.cim.Encounter;
import net.fhirfactory.harmonia.model.cim.Local;
import net.fhirfactory.harmonia.model.cim.LocalIdentifier;
import net.fhirfactory.harmonia.model.cim.Snapshot;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessRole;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.Assignment;
import net.fhirfactory.harmonia.model.cim.datatypes.FhirDateTime;
import org.junit.jupiter.api.Test;

class EncounterCompositeTest {
    @Test
    void encounterPreservesParticipantIdentitiesTemporalContextAndLocationBindings() {
        HealthcareCompositeFixtures fixture = HealthcareCompositeFixtures.create();
        Encounter encounter = fixture.encounter;
        LocalIdentifier identity = encounter.localIdentifiers().getFirst();
        LocalIdentifier roleKey = HealthcareCompositeFixtures.key("encounter-participant-role", "triage-9021");

        encounter.validate();

        assertEquals("Patient/000104", encounter.subject().orElseThrow().reference());
        assertEquals(new Local(identity), encounter.subjectLink().orElseThrow().source());
        assertSame(fixture.patientRevision,
                ((Snapshot) encounter.subjectLink().orElseThrow().target()).target());
        assertEquals(new FhirDateTime("2026-12-14T09:00:00+11:00"),
                encounter.plannedStartDate().orElseThrow());
        assertEquals(new FhirDateTime("2026-12-14T09:12:00+11:00"),
                encounter.actualPeriod().orElseThrow().start());
        assertEquals(2, encounter.participants().size());
        assertEquals(List.of("PractitionerRole/sonographer-1", "Practitioner/000731"),
                encounter.participants().stream().map(participant -> participant.actor().reference()).toList());
        assertSame(encounter.roles().getFirst(), encounter.resolveLocal(new Local(roleKey)).orElseThrow());
        assertEquals(new Local(roleKey), encounter.participants().getFirst().role());
        assertEquals(2, encounter.locations().size());
        assertSame(fixture.firstLocationRevision,
                ((Snapshot) encounter.locations().getFirst().binding()).target());
        assertSame(fixture.secondLocationRevision,
                ((Snapshot) encounter.locations().getLast().binding()).target());
        assertTrue(encounter.relationships().contains(encounter.participantAssignments().getFirst()));
        Assignment assignment = encounter.participantAssignments().getFirst();
        assertSame(fixture.practitionerRoleRevision, ((Snapshot) assignment.source()).target());
        assertEquals(new Local(roleKey), assignment.target());
        assertFalse(encounter.children().contains(fixture.patient));
        assertFalse(encounter.children().contains(fixture.practitionerRole));
        assertFalse(encounter.children().contains(fixture.firstLocation));
        assertTrue(encounter.referencesInSubtree().contains(new Local(roleKey)));
        assertThrows(UnsupportedOperationException.class, () -> encounter.participants().clear());
    }

    @Test
    void minimalEncounterIsValidAndDoesNotRequireParticipantsOrLocations() {
        Encounter encounter = new Encounter(HealthcareCompositeFixtures.key("encounter", "minimal"));

        encounter.validate();

        assertTrue(encounter.participants().isEmpty());
        assertTrue(encounter.locations().isEmpty());
        assertTrue(encounter.actualPeriod().isEmpty());
    }

    @Test
    void nullIdentityAndDuplicateContainedRoleKeysAreRejected() {
        assertThrows(NullPointerException.class, () -> new Encounter(null));

        Encounter encounter = new Encounter(HealthcareCompositeFixtures.key("encounter", "duplicate"));
        LocalIdentifier duplicate = HealthcareCompositeFixtures.key("role", "duplicate");
        BusinessRole first = new BusinessRole();
        first.addLocalIdentifier(duplicate);
        BusinessRole second = new BusinessRole();
        second.addLocalIdentifier(duplicate);
        encounter.setRoles(List.of(first, second));

        ElementValidationException failure = assertThrows(ElementValidationException.class, encounter::validate);
        assertEquals(ElementValidationException.Reason.DUPLICATE_LOCAL_IDENTIFIER, failure.reason());
        assertThrows(NullPointerException.class, () -> encounter.setLocations(null));
    }
}