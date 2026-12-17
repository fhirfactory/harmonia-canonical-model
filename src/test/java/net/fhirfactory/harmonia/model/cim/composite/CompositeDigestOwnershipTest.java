package net.fhirfactory.harmonia.model.cim.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import net.fhirfactory.harmonia.model.cim.ElementDigest;
import net.fhirfactory.harmonia.model.cim.ElementDigestEntry;
import net.fhirfactory.harmonia.model.cim.LocalIdentifier;
import net.fhirfactory.harmonia.model.cim.Snapshot;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.Association;
import org.junit.jupiter.api.Test;

class CompositeDigestOwnershipTest {
    @Test
    void outerAndContainedElementDigestsRemainIndependentWithExplicitSequenceGaps() {
        HealthcareCompositeFixtures fixture = HealthcareCompositeFixtures.create();
        ElementDigest patientDigest = fixture.patient.digest();
        ElementDigest personDigest = fixture.patient.person().orElseThrow().digest();
        ElementDigest roleDigest = fixture.patient.patientRole().orElseThrow().digest();
        ElementDigest demographicsDigest = fixture.patient.demographics().orElseThrow().digest();

        assertEquals(List.of(11, 40), sequences(patientDigest));
        assertEquals(List.of(3), sequences(personDigest));
        assertEquals(List.of(9), sequences(roleDigest));
        assertEquals(List.of(15), sequences(demographicsDigest));
        assertNotSame(patientDigest, personDigest);
        assertNotSame(patientDigest, roleDigest);
        assertTrue(patientDigest.entries().stream().noneMatch(entry -> entry.value().startsWith("person-")));

        fixture.patient.addName(new net.fhirfactory.harmonia.model.cim.datatypes.HumanName(
                net.fhirfactory.harmonia.model.cim.datatypes.NameUse.NICKNAME,
                "Ari", null, List.of(), List.of(), List.of(), null));

        assertSame(patientDigest, fixture.patient.digest());
        assertSame(personDigest, fixture.patient.person().orElseThrow().digest());
        assertEquals(List.of(11, 40), sequences(fixture.patient.digest()));
    }

    @Test
    void referencedElementsKeepTheirDigestAndExactPinnedRevisionWithoutBecomingChildren() {
        HealthcareCompositeFixtures fixture = HealthcareCompositeFixtures.create();
        ElementDigest practitionerDigest = fixture.practitioner.digest();
        ElementDigest organizationDigest = fixture.organization.digest();
        ElementDigest firstLocationDigest = fixture.firstLocation.digest();
        ElementDigest secondLocationDigest = fixture.secondLocation.digest();
        ElementDigest goalDigest = fixture.goal.digest();
        Association patientOrganizationLink = fixture.patient.managingOrganizationLink().orElseThrow();

        fixture.patient.validate();
        fixture.practitionerRole.validate();
        fixture.encounter.validate();
        fixture.carePlan.validate();

        assertSame(fixture.organizationRevision, ((Snapshot) patientOrganizationLink.target()).target());
        assertSame(practitionerDigest, fixture.practitioner.digest());
        assertSame(organizationDigest, fixture.organization.digest());
        assertSame(firstLocationDigest, fixture.firstLocation.digest());
        assertSame(secondLocationDigest, fixture.secondLocation.digest());
        assertSame(goalDigest, fixture.goal.digest());
        assertEquals(7, fixture.practitionerRevision.managedRevision());
        assertEquals(4, fixture.patientRevision.managedRevision());
        assertEquals(5, fixture.goalRevision.managedRevision());
        assertTrue(fixture.encounter.children().stream().noneMatch(child -> child == fixture.practitioner));
        assertTrue(fixture.carePlan.children().stream().noneMatch(child -> child == fixture.goal));
        assertTrue(fixture.practitionerRole.children().stream().noneMatch(child -> child == fixture.firstLocation));
    }

    @Test
    void elementIdentityExternalIdentifiersAndVersionEvidenceStayDistinct() {
        HealthcareCompositeFixtures fixture = HealthcareCompositeFixtures.create();
        LocalIdentifier elementIdentity = fixture.patient.localIdentifiers().getFirst();

        assertEquals("patient-104", elementIdentity.value());
        assertEquals(List.of("000104", "MR-4104"),
                fixture.patient.identifiers().stream().map(identifier -> identifier.value()).toList());
        assertEquals(4, fixture.patientRevision.managedRevision());
        assertEquals(List.of(11, 40), sequences(fixture.patient.digest()));
        assertTrue(fixture.patient.digest().entries().stream()
                .map(ElementDigestEntry::value).noneMatch(value -> value.contains("revision")));
    }

    @Test
    void digestDefaultsAreEmptyAndIndependentOfSuppliedSequenceNumbers() {
        net.fhirfactory.harmonia.model.cim.Encounter encounter = new net.fhirfactory.harmonia.model.cim.Encounter(
                HealthcareCompositeFixtures.key("encounter", "empty-digest"));
        ElementDigest explicit = HealthcareCompositeFixtures.digest("outer", 2, 19);
        net.fhirfactory.harmonia.model.cim.CarePlan carePlan = new net.fhirfactory.harmonia.model.cim.CarePlan(
                HealthcareCompositeFixtures.key("care-plan", "explicit-digest"), explicit);

        assertTrue(encounter.digest().isEmpty());
        assertSame(explicit, carePlan.digest());
        assertEquals(List.of(2, 19), sequences(carePlan.digest()));
    }

    private static List<Integer> sequences(ElementDigest digest) {
        return digest.entries().stream().map(ElementDigestEntry::sequence).toList();
    }
}