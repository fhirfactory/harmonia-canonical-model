package net.fhirfactory.harmonia.model.cim.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import net.fhirfactory.harmonia.model.cim.CarePlan;
import net.fhirfactory.harmonia.model.cim.DataConceptAspect;
import net.fhirfactory.harmonia.model.cim.ElementValidationException;
import net.fhirfactory.harmonia.model.cim.Local;
import net.fhirfactory.harmonia.model.cim.LocalIdentifier;
import net.fhirfactory.harmonia.model.cim.Snapshot;
import net.fhirfactory.harmonia.model.cim.archimate.business.BusinessProcess;
import net.fhirfactory.harmonia.model.cim.datatypes.Reference;
import org.junit.jupiter.api.Test;

class CarePlanCompositeTest {
    @Test
    void carePlanComposesKeyedActivitiesAndReferencesIndependentGoalsAndResponsibleRole() {
        HealthcareCompositeFixtures fixture = HealthcareCompositeFixtures.create();
        CarePlan carePlan = fixture.carePlan;
        LocalIdentifier identity = carePlan.localIdentifiers().getFirst();

        carePlan.validate();

        assertEquals("Patient/000104", carePlan.subject().orElseThrow().reference());
        assertSame(fixture.patientRevision,
                ((Snapshot) carePlan.subjectLink().orElseThrow().target()).target());
        assertEquals("Mobility rehabilitation plan", carePlan.title().orElseThrow());
        assertEquals(2, carePlan.activities().size());
        assertEquals(List.of("ServiceRequest/SR-104-1", "ServiceRequest/SR-104-2"),
                carePlan.activities().stream().map(activity -> activity.plannedActivityReference().reference()).toList());
        assertEquals(2, carePlan.activityCompositions().size());
        assertEquals(2, carePlan.activities().stream().map(CarePlan.Activity::work).count());
        for (int index = 0; index < carePlan.activities().size(); index++) {
            BusinessProcess work = carePlan.activities().get(index).work();
            LocalIdentifier workKey = work.localIdentifiers().getFirst();
            assertSame(work, carePlan.resolveLocal(new Local(workKey)).orElseThrow());
            assertEquals(new Local(identity), carePlan.activityCompositions().get(index).source());
            assertEquals(new Local(workKey), carePlan.activityCompositions().get(index).target());
            DataConceptAspect responsibleRole = work.aspects().stream()
                    .filter(aspect -> aspect.meaning().code().equals("responsible-role"))
                    .findFirst().orElseThrow();
            assertSame(fixture.practitionerRoleRevision,
                    ((Snapshot) responsibleRole.evidence().orElseThrow()).target());
        }
        assertEquals(1, carePlan.goalSupport().size());
        assertEquals(new Local(carePlan.activities().getFirst().work().localIdentifiers().getFirst()),
                carePlan.goalSupport().getFirst().source());
        assertSame(fixture.goalRevision, ((Snapshot) carePlan.goalSupport().getFirst().target()).target());
        assertFalse(carePlan.children().contains(fixture.patient));
        assertFalse(carePlan.children().contains(fixture.practitionerRole));
        assertFalse(carePlan.children().contains(fixture.goal));
        assertEquals(List.of(new Reference("Goal/mobility-1", null, null, "Improve independent mobility")),
                carePlan.goals());
        assertThrows(UnsupportedOperationException.class, () -> carePlan.activities().clear());
    }

    @Test
    void minimalCarePlanIsInformationalAndCanOmitOptionalActivities() {
        CarePlan carePlan = new CarePlan(HealthcareCompositeFixtures.key("care-plan", "minimal"));

        carePlan.validate();

        assertTrue(carePlan.activities().isEmpty());
        assertTrue(carePlan.goals().isEmpty());
        assertTrue(carePlan.subject().isEmpty());
    }

    @Test
    void nullIdentityAndDuplicateActivityKeysAreRejected() {
        assertThrows(NullPointerException.class, () -> new CarePlan(null));

        CarePlan carePlan = new CarePlan(HealthcareCompositeFixtures.key("care-plan", "duplicate"));
        LocalIdentifier repeated = HealthcareCompositeFixtures.key("activity", "same-work");
        BusinessProcess first = new BusinessProcess();
        first.addLocalIdentifier(repeated);
        BusinessProcess second = new BusinessProcess();
        second.addLocalIdentifier(repeated);
        carePlan.setActivities(List.of(new CarePlan.Activity(first, null), new CarePlan.Activity(second, null)));

        ElementValidationException failure = assertThrows(ElementValidationException.class, carePlan::validate);
        assertEquals(ElementValidationException.Reason.DUPLICATE_LOCAL_IDENTIFIER, failure.reason());
        assertThrows(NullPointerException.class, () -> carePlan.setGoals(null));
    }
}