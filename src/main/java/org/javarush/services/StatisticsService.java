package org.javarush.services;

import org.javarush.models_entity.map.Island;
import org.javarush.models_entity.organism.animal.Animal;
import org.javarush.models_entity.organism.animal.herbivore.*;
import org.javarush.models_entity.organism.animal.predator.*;
import java.security.cert.Extension;
import java.util.List;
import org.javarush.models_entity.organism.animal.predator.Wolf;
import org.javarush.services.util.DebugLogger;
import static java.lang.String.format;


public class StatisticsService {

    public void printStatistics(Island island, int day) {
        long wolves = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Wolf)
                .count();

        long boas = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Boa)
                .count();

        long foxes = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Fox)
                .count();

        long eagles = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Eagle)
                .count();

        long bears = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Bear)
                .count();

        long horses = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Horse)
                .count();

        long deer = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Deer)
                .count();

        long buffalos = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Buffalo)
                .count();

        long boars = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Boar)
                .count();

        long rabbits = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Rabbit)
                .count();

        long sheep = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Sheep)
                .count();

        long goats = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Goat)
                .count();

        long ducks = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Duck)
                .count();

        long mice = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Mouse)
                .count();

        long caterpillars = island.getAllAnimalsFromIsland().stream()
                .filter(a -> a instanceof Caterpillar)
                .count();

        Extension animal;
        String stats = String.format(
                  "-----------------------------------\n" +
                          "День %d\n" +
                "Вовків: %d\n" +
                "Удавів: %d\n" +
                "Лисиць: %d\n" +
                "Орлів: %d\n" +
                "Ведмедів: %d\n" +
                "Коней: %d\n" +
                "Оленів: %d\n" +
                "Буйволів: %d\n" +
                "Кабанів: %d\n" +
                "Кролів: %d\n" +
                "Овець: %d\n" +
                "Коз: %d\n" +
                "Качок: %d\n" +
                "Мишей: %d\n" +
                "Гусінь: %d\n" +
                  "-----------------------------------\n",
                day,  wolves, boas, foxes, eagles, bears, horses, deer, buffalos, boars, rabbits, sheep, goats, ducks, mice, caterpillars);
        System.out.println(stats);
    }

    public void printAllAnimalIds(Island island) {
        DebugLogger.logf("ID всех животных на острове:"); //DebugLogger.logf-виводить в консоль Id всіх тварюк, що створилися на острові-це багато інформаціі
        //якщо надо подивитися цю інформацію- класс Animal, DEBUG_MODE = true; вся інформація в консолі

        List<Animal> animals = island.getAllAnimalsFromIsland();

        for (Animal animal : animals) {
            DebugLogger.logf(
                    animal.getClass().getSimpleName()
                            + " | ID = " + animal.getId()
            );
        }
        DebugLogger.logf("-----------------------------");
    }
}
