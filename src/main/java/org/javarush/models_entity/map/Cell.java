package org.javarush.models_entity.map;

import org.javarush.models_entity.organism.Organism;

import java.util.ArrayList;
import java.util.List;

public class Cell {
    // в клітинці може бути перелік організмів
    public final List<Organism> organisms;

    public Cell() {
        this.organisms = new ArrayList<>();
    }

    //getter
    public List<Organism> getOrganisms() {
        return organisms;
    }

    // логіка клітини
    public boolean containsOrganism(Organism organism) {
        return organisms.contains(organism);
    }

    public void addOrganism(Organism organism) {
        if (!organisms.contains(organism)) {
            organisms.add(organism);
        }
    }

    public void removeOrganism(Organism organism) {
        organisms.remove(organism);
    }
}
