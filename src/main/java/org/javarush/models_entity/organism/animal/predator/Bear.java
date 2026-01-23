package org.javarush.models_entity.organism.animal.predator;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Bear extends Predator {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    Bear(Gender gender) {
        super(ID_COUNTER.getAndIncrement(),  500.0, 5, 2, 80.0, gender);
    }

    // статичний метод для заповнювання популяціі, використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static Bear createRandomBear() {
        Gender randomGender = Gender.getRandomGender();
        return new Bear(randomGender);
    }

    // створення організмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Bear createNewOrganism() {
        return createRandomBear();
    }
}
