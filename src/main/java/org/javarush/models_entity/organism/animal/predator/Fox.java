package org.javarush.models_entity.organism.animal.predator;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Fox extends Predator {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);
    Fox(Gender gender) {
        super(ID_COUNTER.getAndIncrement(),  8.0, 30, 2, 2.0, gender);
    }

    // статичний метод для заповнювання популяціі, використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static Fox createRandomFox() {
        Gender randomGender = Gender.getRandomGender();
        return new Fox(randomGender);
    }

    // створення організмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Fox createNewOrganism() {
        return createRandomFox();
    }
}
