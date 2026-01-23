package org.javarush.models_entity.organism.animal.herbivore;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Deer extends Herbivore {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    Deer(Gender gender) {
        super(ID_COUNTER.getAndIncrement(), 300, 20, 4, 50.0, gender);
    }

    // статичний метод для заповнення популяціі,використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static Deer createRandomDeer() {
        Gender randomGender = Gender.getRandomGender();
        return new Deer(randomGender);
    }

    // створення оргнізмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Deer createNewOrganism() {
        return createRandomDeer();
    }
}
