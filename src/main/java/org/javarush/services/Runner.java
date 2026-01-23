package org.javarush.services;

public class Runner {

    public static void main( String[] args ) {
        IslandService islandService = new IslandService(
                new PopulationService(),
                new SimulationService(),
                new StatisticsService()
        );
        islandService.start();
    }
}
