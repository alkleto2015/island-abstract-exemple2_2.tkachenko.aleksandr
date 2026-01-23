package org.javarush.models_entity.map;

import lombok.Getter;
import org.javarush.models_entity.organism.Organism;
import org.javarush.models_entity.organism.animal.Animal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class Island {
    private final List<List<Cell>> cells;//колекція вкладених Лістів -
    // -це як-   Список всіх списків-рядочків<Список-рядочок<клітина>> (позначення двомірного масиву)

    public Island(int numRows, int numColumns) {
        cells = new ArrayList<>();
        for(int i = 0; i < numRows; i++) {
            List<Cell> row = new ArrayList<>();
            for(int j = 0; j< numColumns; j++) {
                row.add(new Cell());
            }
            cells.add(row);
        }
    }

    //геттер
    public List<List<Cell>> getCells() {
        return cells;
    }

    //     базові дії - додавання та видалення організмів
    // додавання організма у клітину
    public void addOrganismToCell(int row, int column, Organism organism) {
        if (!isValidCell(row, column)) {
            return;
        }

        Cell cell = cells.get(row).get(column);
        cell.addOrganism(organism);
    }

    //видалення організму з клітини
    public void removeOrganismFromCell(int row, int column, Organism organism) {
        if (!isValidCell(row, column)) {
            return;
        }

        Cell cell = cells.get(row).get(column);
        cell.removeOrganism(organism);
    }

    public synchronized List<Organism> getAllOrganismsFromCell(int row, int column) {
        return cells.get(row).get(column).getOrganisms();
    }

    public void removeOrganism(Organism organism) {
        int[] position = getPositionOfOrganism(organism);

        if (position[0] == -1 || position[1] == -1) {
            return; // организм не найден
        }

        removeOrganismFromCell(position[0], position[1], organism);
    }

    public synchronized boolean isAnimalPopulationValid(Island island) {
        int totalAnimalsCount;
        List<Animal> allAnimals = island.getAllAnimalsFromIsland();
        totalAnimalsCount = allAnimals.size();
        return  totalAnimalsCount > 1;
    }

    public synchronized  int getCountOfOrganismTypeOnCell(int row, int column, Organism organism) {
        List<Organism> organisms = getAllOrganismsFromCell(row, column);
        int count = 0;
        for(Organism org : organisms) {
            if(org != null && org.getClass().equals(organism.getClass())) {
                count++;
            }
        }
        return count;
    }

    public synchronized int[] getPositionOfOrganism(Organism organism) {
        for(int row = 0; row < cells.size(); row++) {
            for(int column =0; column < cells.get(row).size(); column++) {
                List<Organism> organisms =new ArrayList<>(getAllOrganismsFromCell(row, column));
                if(organisms.contains(organism)) {
                    return new int[]{row, column};
                }
            }
        }
        return new int[]{-1, -1};
    }

    //           Animals
    //беремо всіх тих Animal - що в клітині
    public synchronized List<Animal> getAllAnimalsFromCell(int row, int column) {
        List<Organism> organisms = getAllOrganismsFromCell(row, column);
        return organisms.stream()
                .filter(organism -> organism instanceof Animal)  //перевірка-чи всі вони-Animal(чи всі вони- тварина?)
                .map(organism -> (Animal) organism) // кастимо до Animal,бо в нашій сітці зберігаються organisms
                .collect(Collectors.toList());
    }

    // беремо всіх Animal - що на острові
    public synchronized List<Animal> getAllAnimalsFromIsland() {
        List<Animal> animals = new ArrayList<>(); // створюємо загальний масив,та будемо туда записувати по
        // індексам i, j- всі animals,які є в клітинці
        int rows = getRows();
        int columns = getColumns();

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < columns; j++) {
                animals.addAll(getAllAnimalsFromCell(i, j));
            }
        }
        return animals;
    }

    public int getRows() {
        return getCells().size();
    }

    public int getColumns() {
        return getCells().get(0).size();
    }

    public boolean isValidCell(int row, int column) {
        return row >= 0 && row < getRows() && column >= 0 && column < getColumns();
    }
}
