package org.javarush.models_entity.organism.animal;

import java.util.concurrent.ThreadLocalRandom;

public enum Gender {
    MALE,
    FEMALE;

    // рандомно вибираємо стать тварюки
    public static Gender getRandomGender() {
        return (ThreadLocalRandom.current().nextInt(2) == 1) ? MALE : FEMALE;
    }
}
