package org.javarush.services;

import org.javarush.models_entity.map.Island;
import java.util.Map;

public class IslandService {

    private final PopulationService populationService;
    private final SimulationService simulationService;
    private final StatisticsService statisticsService;

    public IslandService(PopulationService populationService,
                         SimulationService simulationService,
                         StatisticsService statisticsService) {
        this.populationService = populationService;
        this.simulationService = simulationService;
        this.statisticsService = statisticsService;
    }

    public void start() {
        // Загружаємо конфігурацію симуляції
        SimulationCLI config = SimulationCLI.defaultConfig();

        //  Создаємо острів
        Island island = createIsland(config);

        // Заселяємо острів
        populateIsland(island, config.getAnimalsCount());

        // Запускаємо симуляцію
        if (config.getSimulationMode() == SimulationMode.UNTIL_EXTINCTION) {
            runUntilExtinction(island);
        } else {
            runFixedDays(island, config.getDaysCount());
        }
    }

    // создаємо острів
    private Island createIsland(SimulationCLI config) {
        return new Island(config.getRows(), config.getColumns());
    }

    // заселення острова єнімалами
    private void populateIsland(Island island, Map<AnimalType, Integer> animals) {
        populationService.populate(island, animals);
        statisticsService.printAllAnimalIds(island);
    }
    //-------------------------------------------------------------------------
    // СИМУЛЯЦІЯ ДО ВИМИРАННЯ ВСІХ ТВАРИН
    private void runUntilExtinction(Island island) {
        int day = 0;
        while (island.isAnimalPopulationValid(island)) {
            day++;
            simulationService.simulateDay(island);
            statisticsService.printStatistics(island, day);
        }

        System.out.println(
                "\nУсі тварини вимерли. Симуляція завершена на: " + day + " день"
        );
    }

    //---------------------------------------------------------------------------
    // СИМУЛЯЦІЯ  НА ФІКСОВАНЕ ЧИСЛО ДНІВ
    private void runFixedDays(Island island, int days) {

        for (int day = 1; day <= days; day++) {
            simulationService.simulateDay(island);
            statisticsService.printStatistics(island, day);
        }

        System.out.println(
                "\n Симуляція завершена. Кількість днів: " + days
        );
    }
}
