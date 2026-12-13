package net.fhirfactory.harmonia.model.cim.datatypes;

import java.time.OffsetDateTime;

/** A temporal interval with optional, offset-preserving bounds. */
public record Period(OffsetDateTime start, OffsetDateTime end) {
    public Period {
        if (start != null && end != null && start.isAfter(end)) {
            throw new IllegalArgumentException("start must not be after end");
        }
    }
}