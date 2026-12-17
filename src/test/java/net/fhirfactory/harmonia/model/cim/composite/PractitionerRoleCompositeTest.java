package net.fhirfactory.harmonia.model.cim.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import net.fhirfactory.harmonia.model.cim.ElementValidationException;
import net.fhirfactory.harmonia.model.cim.Local;
import net.fhirfactory.harmonia.model.cim.LocalIdentifier;
import net.fhirfactory.harmonia.model.cim.PractitionerRole;
import net.fhirfactory.harmonia.model.cim.Snapshot;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessRole;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.Assignment;
import net.fhirfactory.harmonia.model.cim.archimate.relationship.Association;
import org.junit.jupiter.api.Test;

class PractitionerRoleCompositeTest {
    @Test
    void practitionerRoleKeepsActorsLocationsAndRoleQualificationsIndependent() {
        HealthcareCompositeFixtures fixture = HealthcareCompositeFixtures.create();
        PractitionerRole role = fixture.practitionerRole;
        LocalIdentifier identity = role.localIdentifiers().getFirst();
        LocalIdentifier professionalRoleKey = HealthcareCompositeFixtures.key("professional-role", "sonographer");

        role.validate();

        assertEquals("Practitioner/000731", role.practitioner().orElseThrow().reference());
        assertEquals("Organization/204", role.organization().orElseThrow().reference());
        assertEquals(1, role.professionalRoles().size());
        assertSame(role.professionalRoles().getFirst(),
                role.resolveLocal(new Local(professionalRoleKey)).orElseThrow());
        Assignment allocation = role.allocations().getFirst();
        assertSame(fixture.practitionerRevision, ((Snapshot) allocation.source()).target());
        assertEquals(new Local(professionalRoleKey), allocation.target());
        assertTrue(role.affiliation().orElseThrow().directed());
        assertSame(fixture.practitionerRevision,
                ((Snapshot) role.affiliation().orElseThrow().source()).target());
        assertSame(fixture.organizationRevision,
                ((Snapshot) role.affiliation().orElseThrow().target()).target());

        Association organizationLink = role.organizationLink().orElseThrow();
        assertEquals(new Local(identity), organizationLink.source());
        assertSame(fixture.organizationRevision, ((Snapshot) organizationLink.target()).target());
        assertEquals(2, role.locationLinks().size());
        assertSame(fixture.firstLocationRevision,
                ((Snapshot) role.locationLinks().getFirst().target()).target());
        assertSame(fixture.secondLocationRevision,
                ((Snapshot) role.locationLinks().getLast().target()).target());
        assertEquals(2, role.locations().size());
        assertEquals(1, role.availability().size());
        assertEquals(1, role.contacts().size());
        assertEquals(List.of(allocation, role.affiliation().orElseThrow(), organizationLink),
                role.relationships().subList(0, 3));
        assertFalse(role.children().contains(fixture.practitioner));
        assertFalse(role.children().contains(fixture.organization));
        assertFalse(role.children().contains(fixture.firstLocation));
        assertSame(role, role.resolveLocal(new Local(identity)).orElseThrow());
        assertThrows(UnsupportedOperationException.class, () -> role.locationLinks().clear());
        assertInstanceOf(net.fhirfactory.harmonia.model.cim.DataConceptAspect.class, role.aspects().getFirst());
    }

    @Test
    void unfilledDirectoryRoleIsValidAndListsRejectNullValues() {
        PractitionerRole unfilled = new PractitionerRole(HealthcareCompositeFixtures.key("role", "unfilled"));

        unfilled.validate();

        assertTrue(unfilled.practitioner().isEmpty());
        assertTrue(unfilled.allocations().isEmpty());
        assertTrue(unfilled.professionalRoles().isEmpty());
        assertThrows(NullPointerException.class, () -> unfilled.setAvailability(null));
    }

    @Test
    void nullIdentityAndDuplicateRoleKeysFailWithoutInventingEndpointRules() {
        assertThrows(NullPointerException.class, () -> new PractitionerRole(null));

        PractitionerRole role = new PractitionerRole(HealthcareCompositeFixtures.key("role", "duplicate-root"));
        LocalIdentifier duplicate = HealthcareCompositeFixtures.key("professional-role", "duplicate");
        BusinessRole first = new BusinessRole();
        first.addLocalIdentifier(duplicate);
        BusinessRole second = new BusinessRole();
        second.addLocalIdentifier(duplicate);
        role.setProfessionalRoles(List.of(first, second));

        ElementValidationException failure = assertThrows(ElementValidationException.class, role::validate);
        assertEquals(ElementValidationException.Reason.DUPLICATE_LOCAL_IDENTIFIER, failure.reason());
    }

    @Test
    void repeatedContainmentOfOneElementIsRejected() {
        PractitionerRole role = new PractitionerRole(HealthcareCompositeFixtures.key("role", "shared-child"));
        BusinessRole shared = new BusinessRole();
        shared.addLocalIdentifier(HealthcareCompositeFixtures.key("professional-role", "shared-child"));
        role.setProfessionalRoles(List.of(shared, shared));

        ElementValidationException failure = assertThrows(ElementValidationException.class, role::validate);
        assertEquals(ElementValidationException.Reason.SHARED_CONTAINMENT, failure.reason());
    }
}