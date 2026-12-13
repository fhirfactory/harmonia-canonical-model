package net.fhirfactory.harmonia.model.cim.archimate.relationship;

import net.fhirfactory.harmonia.model.cim.InternalReference;

public class Realization extends Relationship {
    public Realization(InternalReference source, InternalReference target) {
        super(source, target);
    }
}