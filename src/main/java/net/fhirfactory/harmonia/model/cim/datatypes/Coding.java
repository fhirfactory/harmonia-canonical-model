package net.fhirfactory.harmonia.model.cim.datatypes;

import java.util.Objects;

/** A minimal coded meaning; terminology interpretation remains external. */
public record Coding(String system, String version, String code, String display) {
    public Coding {
        Objects.requireNonNull(code, "code");
        if (code.isBlank()) {
            throw new IllegalArgumentException("code must not be blank");
        }
    }
}