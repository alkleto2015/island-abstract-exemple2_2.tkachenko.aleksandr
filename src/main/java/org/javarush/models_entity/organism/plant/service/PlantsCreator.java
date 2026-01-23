package org.javarush.models_entity.organism.plant.service;

import org.javarush.models_entity.organism.plant.Plant;
import org.javarush.models_entity.organism.plant.Clover;
import org.javarush.models_entity.organism.plant.Licorice;
import org.javarush.models_entity.organism.plant.Alfalfagrass;
import java.util.concurrent.ThreadLocalRandom;

public class PlantsCreator {
    public static Plant createRandomPlant() {
        int randomType = ThreadLocalRandom.current().nextInt(4);
        return switch (randomType) {
            case 0 -> new Clover();
            case 1 -> new Alfalfagrass();
            case 2 -> new Licorice();
            default -> new Clover();
        };
    }
}
