package org.javarush.models_entity.organism.animal.herbivore;

import org.javarush.models_entity.organism.animal.Gender;
import lombok.EqualsAndHashCode;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Rabbit extends Herbivore {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    Rabbit(Gender gender) {
        super(ID_COUNTER.getAndIncrement(), 2, 150, 2, 0.45, gender);
    }

    // статичний метод для заповнення популяціі,використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static Rabbit createRandomRabbit() {
        Gender randomGender = Gender.getRandomGender();
        return new Rabbit(randomGender);
    }

    // створення оргнізмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Rabbit createNewOrganism() {
        return createRandomRabbit();
    }
}
