package org.javarush.models_entity.organism.animal.herbivore;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Buffalo extends Herbivore {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    Buffalo(Gender gender) {
        super(ID_COUNTER.getAndIncrement(), 700, 10, 3, 100.0, gender);
    }

    // статичний метод для заповнення популяціі,використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static  Buffalo createRandomBuffalo() {
        Gender randomGender = Gender.getRandomGender();
        return new Buffalo(randomGender);
    }

    // створення оргнізмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Buffalo createNewOrganism() {
        return createRandomBuffalo();
    }
}
