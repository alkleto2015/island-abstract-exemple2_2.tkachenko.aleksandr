package org.javarush.services;

import java.util.EnumMap;
import java.util.Map;

public class SimulationCLI {

    // РОЗМІР ОСТРОВА
    private int rows;
    private int columns;

    // кількість тварин
    private final Map<AnimalType, Integer> animalsCount = new EnumMap<>(AnimalType.class);

    // режими симуляції
    private SimulationMode simulationMode;
    private int daysCount;

    // конструктор
    private SimulationCLI() {
    }

    // ГОТОВА КОНФІГУРАЦІЯ (ВВОДИМО ДАНІ РУКАМИ)
    public static SimulationCLI defaultConfig() {
        SimulationCLI config = new SimulationCLI();

        // розміри острова - вводимо самостійно
        config.rows = 100;
        config.columns = 20;

        // тварюки - кількість вводимо самостійно - на свій розсуд
        config.animalsCount.put(AnimalType.WOLF, 120);
        config.animalsCount.put(AnimalType.BOA, 200);
        config.animalsCount.put(AnimalType.FOX, 320);
        config.animalsCount.put(AnimalType.EAGLE, 150);
        config.animalsCount.put(AnimalType.BEAR, 100);
        config.animalsCount.put(AnimalType.HORSE, 120);
        config.animalsCount.put(AnimalType.DEER, 180);
        config.animalsCount.put(AnimalType.BUFFALO, 150);
        config.animalsCount.put(AnimalType.BOAR, 100);
        config.animalsCount.put(AnimalType.RABBIT,390);
        config.animalsCount.put(AnimalType.SHEEP, 290);
        config.animalsCount.put(AnimalType.GOAT, 270);
        config.animalsCount.put(AnimalType.DUCK, 150);
        config.animalsCount.put(AnimalType.MOUSE, 380);
        //режим симуляції- ДО ВИМИРАННЯ.рекомендована чисельність CATERPILLAR- або 0; або 1;
        //читати коментар в класі Caterpillar
        config.animalsCount.put(AnimalType.CATERPILLAR, 1);

        // РЕЖИМИ СИМУЛЯЦІЇ- (1- ДО ВИМИРАННЯ;  2- ФІКСОВАНІ ДНІ)
        config.simulationMode = SimulationMode.UNTIL_EXTINCTION;
        // config.simulationMode = SimulationMode.FIXED_DAYS;
        // config.daysCount = 50;

        return config;
    }

    // гетери (більше не довіряю Ломбок...якось ця бібліотека підводить інколи)
    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public Map<AnimalType, Integer> getAnimalsCount() {
        return animalsCount;
    }

    public SimulationMode getSimulationMode() {
        return simulationMode;
    }

    public int getDaysCount() {
        return daysCount;
    }
}
