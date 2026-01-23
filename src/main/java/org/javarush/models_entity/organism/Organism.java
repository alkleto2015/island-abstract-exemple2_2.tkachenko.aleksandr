package org.javarush.models_entity.organism;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.javarush.services.SimulationService;

@EqualsAndHashCode
@Getter
@Setter
public abstract class Organism {
    private final int id;
    private volatile double weight;
    private final int maxCount;
    private final int birthDay;

    public Organism(int id, double weight, int maxCount) {
        this.id = id;
        this.weight = weight;
        this.maxCount = maxCount;
        this.birthDay = SimulationService.getCurrentDay();
    }

    public int getId() {
        return id;
    }

    public double getWeight() {
        return weight;
    }


    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getMaxCount() {
        return maxCount;
    }

    public int getBirthDay() {
        return birthDay;
    }

    /* створення організмів;використовується в тих методах,які приймають організми певного виду
        і повертають нові організми того ж виду*/
    public abstract Organism createNewOrganism();
}
