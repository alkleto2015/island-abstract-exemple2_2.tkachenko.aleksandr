package org.javarush.models_entity.probability;

import org.javarush.models_entity.organism.Organism;
import org.javarush.models_entity.organism.animal.Animal;
import org.javarush.models_entity.organism.plant.Plant;
import org.javarush.models_entity.organism.animal.herbivore.*;
import org.javarush.models_entity.organism.animal.predator.*;
import org.javarush.models_entity.organism.plant.Clover;
import org.javarush.models_entity.organism.plant.Licorice;
import org.javarush.models_entity.organism.plant.Alfalfagrass;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

public class ProbabilityMatrix {
       /*      Основна таблиця ймовірностей:
      ключ 1 — клас тварини (наприклад, Wolf.class),
      ключ 2 — клас їжі (наприклад, Rabbit.class або Plant.class),
      значення — ймовірність (0.0–1.0).*/

    private final Map<Class<? extends Animal>, Map<Class<? extends Organism>, Double>> matrix = new HashMap<>();

    public ProbabilityMatrix() {
        initializeMatrix();
    }

    /* Повертає ймовірність того, що певна тварюка може зжерти певний організм. Враховує спадкування
     (наприклад, Clover.class успадковує Plant.class). animalClass-це клас тварини (хижака або травоїдного)
     foodClass- це клас їдла (організму) */
    public double getProbability(Class<? extends Animal> animalClass, Class<? extends Organism> foodClass) {
        // 1 Отримуємо карту ймовірностей для конкретної тварюки
        Map<Class<? extends Organism>, Double> foodProbabilities = matrix.get(animalClass);
        if (foodProbabilities == null) {
            return 0.0; //якщо немає такого виду в матриці
        }
        // Шукаємо точне співпадіння класів
        Double probability = foodProbabilities.get(foodClass);
        if (probability != null) {
            return probability;
        }
        /*  Перевіряємо спадковані класи:Якщо у матриці задано Plant.class, а організм — Clover.class,
            метод знайде Plant.class як батьківський тип. */
        for (Map.Entry<Class<? extends Organism>, Double> entry : foodProbabilities.entrySet()) {
            if (entry.getKey().isAssignableFrom(foodClass)) {   // -в циклі isAssignableFrom()- опреділяє батьківський клас,
                return entry.getValue();                     //і повертає ймовірність поїдання-саме батьківського класу
            }
        }
        //  Якщо нічого не знайдено — повертаємо 0
        return 0.0;
    }

    /*      Встановлює ймовірність для пари (тварина -> їжа). animalClass клас тварини (хижака або травоїдного)
           foodClass   клас організму, який може бути їдлом probability ймовірність (0.0–1.0) */
    public void setProbability(Class<? extends Animal> animalClass,Class<? extends Organism> foodClass, double probability) {
        // Отримуємо підтаблицю для конкретної тварюки
        matrix.computeIfAbsent(animalClass, k -> new HashMap<>()).put(foodClass, probability);
    }

    public void initializeMatrix() {
        // Вовк може з’їсти коня або кролика
        setProbability(Wolf.class, Horse.class, 0.10);
        setProbability(Wolf.class, Rabbit.class, 0.60);
        setProbability(Wolf.class, Duck.class, 0.40);
        setProbability(Wolf.class, Sheep.class, 0.70);
        setProbability(Wolf.class, Mouse.class, 0.80);
        setProbability(Wolf.class, Goat.class, 0.60);
        setProbability(Wolf.class, Deer.class, 0.40);
        setProbability(Wolf.class, Buffalo.class, 0.10);
        setProbability(Wolf.class, Boar.class, 0.15);

        // Удав може з'їсти кролика.качку,мишу
        setProbability(Boa.class, Rabbit.class, 0.20);
        setProbability(Boa.class, Duck.class, 0.10);
        setProbability(Boa.class, Mouse.class, 0.40);

        //Лисиця може з'їсти кролика або качку
        setProbability(Fox.class, Rabbit.class, 0.70);
        setProbability(Fox.class, Duck.class, 0.60);
        setProbability(Fox.class, Mouse.class, 0.90);
        setProbability(Fox.class, Caterpillar.class, 0.40);

        //Орел може з'їсти кролика або качку
        setProbability(Eagle.class, Rabbit.class, 0.90);
        setProbability(Eagle.class, Duck.class, 0.80);
        setProbability(Eagle.class, Fox.class, 0.10);
        setProbability(Eagle.class, Mouse.class, 0.90);

        //ведмідь
        setProbability(Bear.class, Horse.class, 0.40);
        setProbability(Bear.class, Rabbit.class, 0.80);
        setProbability(Bear.class, Sheep.class, 0.70);
        setProbability(Bear.class, Duck.class, 0.10);
        setProbability(Bear.class, Goat.class, 0.70);
        setProbability(Bear.class, Mouse.class, 0.90);
        setProbability(Bear.class, Boa.class, 0.8);
        setProbability(Bear.class, Deer.class, 0.80);
        setProbability(Bear.class, Buffalo.class, 0.20);
        setProbability(Bear.class, Boar.class, 0.50);

        // Кінь може їсти рослини
        setProbability(Horse.class, Plant.class, 1.00);
        setProbability(Horse.class, Clover.class, 1.00);
        setProbability(Horse.class, Alfalfagrass.class, 1.00);
        setProbability(Horse.class, Licorice.class, 1.00);

        // Кролик може їсти рослини
        setProbability(Rabbit.class, Plant.class, 1.00);
        setProbability(Rabbit.class, Clover.class, 1.00);
        setProbability(Rabbit.class, Alfalfagrass.class, 1.00);
        setProbability(Rabbit.class, Licorice.class, 1.00);

        // вівця може їсти рослини
        setProbability(Sheep.class, Plant.class, 1.00);
        setProbability(Sheep.class, Clover.class, 1.00);
        setProbability(Sheep.class, Alfalfagrass.class, 1.00);
        setProbability(Sheep.class, Licorice.class, 1.00);

        //Коза може їсти рослини
        setProbability(Goat.class, Plant.class, 1.00);
        setProbability(Goat.class, Clover.class, 1.00);
        setProbability(Goat.class, Alfalfagrass.class, 1.00);
        setProbability(Goat.class, Licorice.class, 1.00);

        // Качка може їсти рослини
        setProbability(Duck.class, Plant.class, 0.50);
        setProbability(Duck.class, Clover.class, 0.50);
        setProbability(Duck.class, Alfalfagrass.class, 0.50);
        setProbability(Duck.class, Licorice.class, 0.50);
        setProbability(Duck.class, Caterpillar.class, 0.90);

        //миша може їсти рослини
        setProbability(Mouse.class, Plant.class, 0.70);
        setProbability(Mouse.class, Clover.class, 0.70);
        setProbability(Mouse.class, Alfalfagrass.class, 0.70);
        setProbability(Mouse.class, Licorice.class, 0.70);
        setProbability(Mouse.class, Caterpillar.class, 0.90);

        // Олень може їсти рослини
        setProbability(Deer.class, Plant.class, 1.00);
        setProbability(Deer.class, Clover.class, 1.00);
        setProbability(Deer.class, Alfalfagrass.class, 1.00);
        setProbability(Deer.class, Licorice.class, 1.00);

        // Буйвол
        setProbability(Buffalo.class, Plant.class, 1.00);
        setProbability(Buffalo.class, Clover.class, 1.00);
        setProbability(Buffalo.class, Alfalfagrass.class, 1.00);
        setProbability(Buffalo.class, Licorice.class, 1.00);

        // Кабан
        setProbability(Boar.class, Plant.class, 1.00);
        setProbability(Boar.class, Clover.class, 1.00);
        setProbability(Boar.class, Alfalfagrass.class, 1.00);
        setProbability(Boar.class, Licorice.class, 1.00);
        setProbability(Boar.class, Mouse.class, 0.50);
        setProbability(Boar.class, Caterpillar.class, 1.00);

        //гусінь може їсти рослини
        setProbability(Caterpillar.class, Plant.class, 1.00);
        setProbability(Caterpillar.class, Clover.class, 1.00);
        setProbability(Caterpillar.class, Alfalfagrass.class, 1.00);
        setProbability(Caterpillar.class, Licorice.class, 1.00);

    }
}
