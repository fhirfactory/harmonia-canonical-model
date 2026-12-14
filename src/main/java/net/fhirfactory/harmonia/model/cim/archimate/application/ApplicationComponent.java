package net.fhirfactory.harmonia.model.cim.archimate.application;

import net.fhirfactory.harmonia.model.cim.ElementDigest;

public class ApplicationComponent extends ApplicationElement {
    public ApplicationComponent() {
        this(ElementDigest.empty());
    }

    public ApplicationComponent(ElementDigest digest) {
        super(digest);
    }
}
