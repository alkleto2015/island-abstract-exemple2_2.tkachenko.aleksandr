package org.javarush.models_entity.organism.animal.predator;

import org.javarush.models_entity.organism.animal.Animal;
import org.javarush.models_entity.organism.animal.Gender;

public class Predator extends Animal {
    public Predator(int id, double weight, int maxCount, int maxSpeed, double saturation, Gender gender) {
        super(id, weight, maxCount, maxSpeed, saturation, gender);
    }
}
