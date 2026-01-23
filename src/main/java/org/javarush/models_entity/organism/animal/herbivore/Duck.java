package org.javarush.models_entity.organism.animal.herbivore;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Duck extends Herbivore {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    Duck(Gender gender) {
        super(ID_COUNTER.getAndIncrement(), 1, 200, 4, 0.15, gender);
    }

    // статичний метод для заповнення популяціі,використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static Duck createRandomDuck() {
        Gender randomGender = Gender.getRandomGender();
        return new Duck(randomGender);
    }

    // створення оргнізмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Duck createNewOrganism() {
        return createRandomDuck();
    }
}
