package org.javarush.models_entity.organism.animal.herbivore;

import org.javarush.models_entity.organism.animal.Animal;
import org.javarush.models_entity.organism.animal.Gender;

public class Herbivore extends Animal {

    public Herbivore (int id, double weight, int maxCount, int maxSpeed, double saturation, Gender gender) {
        super(id, weight, maxCount, maxSpeed, saturation, gender);
    }
}
