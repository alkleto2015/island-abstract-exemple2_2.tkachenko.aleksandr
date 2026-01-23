package org.javarush.models_entity.organism.plant;

import org.javarush.models_entity.organism.Organism;

public abstract class Plant extends Organism {

    public Plant(int id, double weight, int maxCount) {
        super(id, weight, maxCount);
    }
}

