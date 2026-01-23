package org.javarush.services;

import org.javarush.models_entity.map.Island;
import org.javarush.models_entity.organism.Organism;
import org.javarush.models_entity.organism.animal.herbivore.*;
import org.javarush.models_entity.organism.animal.predator.*;

import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class PopulationService {

    //   метод
    public void populate(Island island, Map<AnimalType, Integer> animals) {
        for (Map.Entry<AnimalType, Integer> entry : animals.entrySet()) {
            AnimalType type = entry.getKey();
            int count = entry.getValue();

            switch (type) {
                case WOLF -> createWolves(count, island);
                case HORSE -> createHorses(count, island);
                case RABBIT -> createRabbits(count, island);
                case DUCK -> createDucks(count, island);
                case FOX -> createFoxes(count, island);
                case EAGLE -> createEagles(count, island);
                case SHEEP -> createSheep(count, island);
                case MOUSE -> createMice(count, island);
                case BOA -> createBoas(count, island);
                case GOAT -> createGoats(count, island);
                case BEAR -> createBears(count, island);
                case DEER -> createDeer(count, island);
                case BUFFALO -> createBuffalos(count, island);
                case BOAR -> createBoars(count, island);
                case CATERPILLAR -> createCaterpillars(count, island);
            }
        }
    }


    public void createWolves(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Wolf.createRandomWolf());
        }
    }

    public void createFoxes(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Fox.createRandomFox());
        }
    }

    public void createEagles(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Eagle.createRandomEagle());
        }
    }

    private void createBoas(int count, Island island) {
        for(int i = 0; i < count; i++) {
            placeRandom(island, Boa.createRandomBoa());
        }
    }

    public void createBears(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Bear.createRandomBear());
        }
    }

    public void createHorses(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Horse.createRandomHorse());
        }
    }

    public void createRabbits(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Rabbit.createRandomRabbit());
        }
    }

    public void createSheep(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Sheep.createRandomSheep());
        }
    }

    public void createGoats(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Goat.createRandomGoat());
        }
    }

    public void createDucks(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Duck.createRandomDuck());
        }
    }

    public void createMice(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Mouse.createRandomMouse());
        }
    }

    public void createDeer(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Deer.createRandomDeer());
        }
    }

    public void createBuffalos(int count, Island island) {
        for (int i = 0; i < count; i++) {
            placeRandom(island, Buffalo.createRandomBuffalo());
        }
    }

    public void createBoars(int count, Island island) {
        for(int i = 0; i < count; i++) {
            placeRandom(island, Boar.createRandomBoar());
        }
    }

    public void createCaterpillars(int count, Island island) {
        for(int i = 0; i < count; i++) {
            placeRandom(island, Caterpillar.createRandomCaterpillar());
        }
    }

    private void placeRandom(Island island, Organism organism) {
        for (int attempts = 0; attempts < 100; attempts++) {
            int row = ThreadLocalRandom.current().nextInt(island.getRows());
            int col = ThreadLocalRandom.current().nextInt(island.getColumns());

            if (island.getCountOfOrganismTypeOnCell(row, col, organism) < organism.getMaxCount()) {
                island.addOrganismToCell(row, col, organism);
                return;
            }
        }
    }
}
