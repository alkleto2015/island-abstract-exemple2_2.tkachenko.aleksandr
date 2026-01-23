package org.javarush.models_entity.organism.animal;
import lombok.Getter;
import lombok.EqualsAndHashCode;
import lombok.Setter;
import org.javarush.abstraction.models_entity.interfaces.Depletion;
import org.javarush.abstraction.models_entity.interfaces.Movable;
import org.javarush.abstraction.models_entity.interfaces.Reproducible;
import org.javarush.models_entity.map.Island;
import org.javarush.models_entity.organism.Organism;
import org.javarush.models_entity.organism.animal.movementService.MovementService;
import org.javarush.models_entity.probability.ProbabilityMatrix;
import org.javarush.services.util.DebugLogger;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@EqualsAndHashCode
@Getter
@Setter
public class Animal extends Organism implements Movable, Reproducible, Depletion {
    private static final int DIRECTIONS_COUNT = 8;
    private final int maxSpeed;
    private final Gender gender;
    private final double saturation;
    private final ProbabilityMatrix probabilityMatrix = new ProbabilityMatrix();
    private final MovementService movementService = new MovementService();
    public static final boolean DEBUG_MODE = false; // виводить переміщення та ID тварин в консоль.дуже багато інформаціі-не треба її в консолі.
    //якщо змінити false на true -інформація виведеться в консоль

    //перевірка тварини,яка розмножилась,щоб одна пара розмножувалась лише один раз
    @Setter
    private boolean hasReproduced = false;//відноситься до методу isValidReproduce

    public Animal(int id, double weight, int maxCount, int maxSpeed, double saturation, Gender gender) {
        super(id, weight, maxCount);
        this.maxSpeed = maxSpeed;
        this.saturation = saturation;
        this.gender = gender;
    }

    @Override
    public void move(Island island) {
        int[] position = island.getPositionOfOrganism(this);
        if (position == null) return;

        int attempt = 0;
        //цикл на випадок,якщо не вийшло переміститися з першого разу
        while (attempt < DIRECTIONS_COUNT) {
            int[] newPosition = calculateNewPosition(position);
            if (movementService.isValidPlacing(island, newPosition, this)) {
                movementService.performMove(island, position, newPosition, this);
                return;
            }
            attempt++;
        }
        DebugLogger.logf("%s залишився на місці [%d, %d]%n",this.getClass().getSimpleName(), position[0], position[1]);
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    // вычисляем новое положение в пределах maxSpeed
    private int[] calculateNewPosition(int[] currentPosition) {
        int maxSpeed = this.getMaxSpeed();
        int direction = ThreadLocalRandom.current().nextInt(DIRECTIONS_COUNT);//обираємо один з 8 напрямків руху
        int steps = ThreadLocalRandom.current().nextInt(maxSpeed) + 1;

        int row = currentPosition[0];
        int column = currentPosition[1];
        switch (direction) {
            case 0 -> row -= steps; // вверх
            case 1 -> row += steps; // вниз
            case 2 -> column += steps; // вправо
            case 3 -> column -= steps; // влево
            case 4 -> { row -= steps; column += steps; } // вверх-вправо
            case 5 -> { row += steps; column += steps; } // вниз-вправо
            case 6 -> { row -= steps; column -= steps; } // вверх-влево
            case 7 -> { row += steps; column -= steps; } // вниз-влево
        }
        return new int[]{row, column};
    }

    // пошук правильного їдла - відповідного до класу тварини
    public synchronized void findFood(Island island) {
        int[] position = island.getPositionOfOrganism(this);
        List<Organism> organisms = island.getAllOrganismsFromCell(position[0], position[1]);
        double weightFood = 0;
        double probability;
        double random;
        for (Organism food : organisms) {
            probability = probabilityMatrix.getProbability(this.getClass(), food.getClass());
            random = ThreadLocalRandom.current().nextDouble();
            if (random <= probability && probability > 0) {
                weightFood = food.getWeight();         //-тоді хижак їсть травоїдного, або травоїдний їсть траву
                island.removeOrganismFromCell(position[0], position[1], food); // видаляємо з клітини того-кого з*їли
                break;
            }
        }

        // якщо вага спійманої тварюки більша за насиченість,то додаємо насиченість.
        // якщо вага менша- додаємо вагу спійманої тварюки
        if (weightFood >= this.saturation) {
            setWeight(getWeight() + this.saturation);
        } else {
            setWeight(getWeight() + weightFood);
        }
    }

    //пишу геттер для saturation самостійно - Ломбок не завжди їх генерує
    public double getSaturation() {
        return saturation;
    }

    @Override
    public void deplete(Island island) { //при переміщенні тварюка тратить силу,енергію,вагу -треба віднімати насищеність та вагу
        //тварина повинна постійно щось їсти:- від ваги віднімається насиченість,
        //і коли вага дійде до нуля,тварюка помре
        this.setWeight(this.getWeight() - this.getSaturation());
        int[] position = island.getPositionOfOrganism(this);
        int row = position[0];
        int column = position[1];
        if(this.getWeight() <= 0) {
            island.removeOrganismFromCell(row, column, this);
        }
    }

    @Override
    public synchronized void reproduce(Island island) {
        int[] position = island.getPositionOfOrganism(this);
        int row = position[0];
        int column = position[1];
        Animal firstAnimal = this;
        Animal newAnimal; //це та нова тварюка,яка може з'явитися,якщо всі перевірки будуть валідними

        List<Animal> animals = island.getAllAnimalsFromCell(row, column);
        for(Animal secondAnimal : animals) {
            if(isValidReproduce(firstAnimal, secondAnimal)
                    &&  movementService.isValidPlacing(island, position, this)) {
                newAnimal = (Animal) this.createNewOrganism();
                island.addOrganismToCell(row, column, newAnimal);
                firstAnimal.setHasReproduced(true);
                secondAnimal.setHasReproduced(true);
                break;
            }
        }
    }

    //пишу геттер самостійно, бо Ломбок- не завжди їх генерує(якась геть не сильно порядна бібліотека)
    public boolean hasReproduced() {
        return hasReproduced;
    }

    //перед розмноженням виконується - перевірка можливості розмноження
    private boolean isValidReproduce(Animal firstAnimal, Animal secondAnimal) {
        return firstAnimal.getClass().equals(secondAnimal.getClass())
                && !firstAnimal.hasReproduced()
                && !secondAnimal.hasReproduced()
                && ((firstAnimal.gender.equals(Gender.MALE) && secondAnimal.gender.equals(Gender.FEMALE)
                || firstAnimal.gender.equals(Gender.FEMALE) && secondAnimal.gender.equals(Gender.MALE)));
    }

    @Override
    public Organism createNewOrganism() {
        return null;
    }
}
