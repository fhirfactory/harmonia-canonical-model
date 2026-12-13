package net.fhirfactory.harmonia.model.cim.archimate.relationship;

import net.fhirfactory.harmonia.model.cim.InternalReference;

public class Association extends Relationship {
    private final boolean directed;

    public Association(InternalReference source, InternalReference target) {
        this(source, target, false);
    }

    public Association(InternalReference source, InternalReference target, boolean directed) {
        super(source, target);
        this.directed = directed;
    }

    public boolean directed() {
        return directed;
    }
}