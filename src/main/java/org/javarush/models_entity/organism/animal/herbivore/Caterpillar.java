package org.javarush.models_entity.organism.animal.herbivore;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Caterpillar extends Herbivore {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    Caterpillar(Gender gender) {
        super(ID_COUNTER.getAndIncrement(), 0.01, 500, 0, 0.00, gender);
    }

    // статичний метод для заповнення популяціі,використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static  Caterpillar createRandomCaterpillar() {
        Gender randomGender = Gender.getRandomGender();
        return new Caterpillar(randomGender);
    }

    // створення оргнізмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Caterpillar createNewOrganism() {
        return createRandomCaterpillar();
    }
}
