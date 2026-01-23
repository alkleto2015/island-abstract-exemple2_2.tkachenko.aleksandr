package org.javarush.models_entity.organism.animal.predator;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode
public class Eagle extends Predator {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    Eagle(Gender gender) {
        super(ID_COUNTER.getAndIncrement(),  6.0, 20, 3, 1.0, gender);
    }

    // статичний метод для заповнювання популяціі, використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static Eagle createRandomEagle() {
        Gender randomGender = Gender.getRandomGender();
        return new Eagle(randomGender);
    }

    // створення організмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Eagle createNewOrganism() {
        return createRandomEagle();
    }
}
