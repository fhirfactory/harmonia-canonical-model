package net.fhirfactory.harmonia.model.cim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.OffsetDateTime;
import net.fhirfactory.harmonia.model.cim.datatypes.Coding;
import net.fhirfactory.harmonia.model.cim.datatypes.Period;
import org.junit.jupiter.api.Test;

class DatatypesTest {
    @Test
    void codingRequiresAUsableCodeAndRetainsOtherSuppliedFields() {
        Coding coding = new Coding("urn:example", "2026", "CAN_BE_FULFILLED", "Can be fulfilled");
        assertEquals("urn:example", coding.system());
        assertEquals("2026", coding.version());
        assertEquals("CAN_BE_FULFILLED", coding.code());
        assertEquals("Can be fulfilled", coding.display());
        assertThrows(NullPointerException.class, () -> new Coding(null, null, null, null));
        assertThrows(IllegalArgumentException.class, () -> new Coding(null, null, " ", null));
    }

    @Test
    void periodAllowsOpenBoundsAndRejectsReversedIntervals() {
        OffsetDateTime start = OffsetDateTime.parse("2026-12-13T08:00:00+11:00");
        OffsetDateTime end = OffsetDateTime.parse("2026-12-13T12:00:00+11:00");
        assertEquals(new Period(start, end), new Period(start, end));
        assertEquals(new Period(start, null), new Period(start, null));
        assertThrows(IllegalArgumentException.class, () -> new Period(end, start));
    }
}