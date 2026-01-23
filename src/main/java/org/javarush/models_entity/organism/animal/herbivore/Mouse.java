package org.javarush.models_entity.organism.animal.herbivore;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Mouse extends Herbivore {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    Mouse(Gender gender) {
        super(ID_COUNTER.getAndIncrement(), 0.05, 500, 1, 0.01, gender);
    }

    // статичний метод для заповнення популяціі,використовується для заповнення
    // популяціі виду на острові під час ініціалізаціі
    public static Mouse createRandomMouse() {
        Gender randomGender = Gender.getRandomGender();
        return new Mouse(randomGender);
    }

    // створення оргнізмів,- використовується в тих методах,які приймають організм певного виду
    // і повертають організми того ж самого виду
    @Override
    public Mouse createNewOrganism() {
        return createRandomMouse();
    }
}
