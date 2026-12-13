package net.fhirfactory.harmonia.model.cim.archimate.relationship;

import net.fhirfactory.harmonia.model.cim.InternalReference;

public class Assignment extends Relationship {
    public Assignment(InternalReference source, InternalReference target) {
        super(source, target);
    }
}