package org.javarush.models_entity.organism.animal.predator;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Wolf extends Predator {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    Wolf(Gender gender) {
        super(ID_COUNTER.getAndIncrement(),  50.0, 30, 3, 8.0, gender);
    }

    // статичний метод для заповнювання популяціі, використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static Wolf createRandomWolf() {
        Gender randomGender = Gender.getRandomGender();
        return new Wolf(randomGender);
    }

    // створення організмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Wolf createNewOrganism() {
        return createRandomWolf();
    }
}
