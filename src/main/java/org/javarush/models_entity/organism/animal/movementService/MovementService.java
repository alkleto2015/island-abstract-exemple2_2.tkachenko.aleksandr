package org.javarush.models_entity.organism.animal.movementService;

import org.javarush.models_entity.map.Island;
import org.javarush.models_entity.organism.animal.Animal;

public class MovementService {
    // Перевірка можливості переміщення- межі острова.та ліміт данного виду в клітинці
    //перед тим,як кудись перейти- викликається цей метод
    public boolean isValidPlacing(Island island, int[] newPosition, Animal animal) {
        int row = newPosition[0];
        int column = newPosition[1];
        int maxCount = animal.getMaxCount();
        return island.isValidCell(row, column)
                && island.getCountOfOrganismTypeOnCell(row, column, animal) < maxCount;
    }

    public void performMove(Island island, int[] currentPos, int[] newPos, Animal animal) {
        island.addOrganismToCell(newPos[0], newPos[1], animal); // додаємо тварюку в нову клітинку
        island.removeOrganismFromCell(currentPos[0], currentPos[1], animal); // видаляємо зі старої
    }
}
