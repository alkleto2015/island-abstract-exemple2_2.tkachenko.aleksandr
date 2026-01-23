package org.javarush.services;

import org.javarush.models_entity.map.Island;
import org.javarush.models_entity.organism.animal.Animal;
import org.javarush.models_entity.organism.plant.Plant;
import org.javarush.models_entity.organism.plant.service.PlantsCreator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class SimulationService {

    // 20% ймовірність виростання рондомної рослини в кожній клітині
    private static final double PLANTS_GROWTH_PROBABILITY = 0.20;

    private static int currentDay = 0;

    public static int getCurrentDay() {
        return currentDay;
    }

    public void simulateDay(Island island) {
        currentDay++;
        plantGrowth(island);
        animalLifeSimulation(island);
    }

/*    public void simulateDay(Island island) { //этот метод рабочий-до класса гусеница(случай чего- его восстановить,а верхние 3 позиции -каррентДэй- убрать
        plantGrowth(island);
        animalLifeSimulation(island);
    }  */

    void animalLifeSimulation(Island island) {
        ExecutorService executorService = Executors.newCachedThreadPool();
        int rows = island.getRows();
        int columns = island.getColumns();

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j< columns; j++ ) {
                int finalI = i;
                int finalJ = j;
                executorService.submit(() -> {
                    List<Animal> animalsInCell = island.getAllAnimalsFromCell(finalI, finalJ);
                    for(Animal animal : animalsInCell) {
                        animal.move(island);
                        animal.findFood(island);
                        animal.reproduce(island);
                        animal.deplete(island);
                    }
                });
            }
        }
        executorService.shutdown();
        try {
            executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    void plantGrowth(Island island) {
        int rows = island.getRows();
        int columns = island.getColumns();

        ExecutorService executorService = Executors.newCachedThreadPool();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                Plant randomPlant = PlantsCreator.createRandomPlant();
                int finalI = i;
                int finalJ = j;
                int plantsCount = island.getCountOfOrganismTypeOnCell(finalI, finalJ, randomPlant);
                int maxCount = randomPlant.getMaxCount();
                executorService.submit(() -> {
                    if (isGrowthProbabilityValid() && plantsCount < maxCount) {
                        island.addOrganismToCell(finalI, finalJ, randomPlant);
                    }

                });
            }
        }
        executorService.shutdown();

        try {
            executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private boolean isGrowthProbabilityValid() {
        return ThreadLocalRandom.current().nextDouble() < PLANTS_GROWTH_PROBABILITY;
    }
}
