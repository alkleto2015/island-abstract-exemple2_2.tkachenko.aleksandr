package org.javarush.models_entity.organism.plant;

import lombok.EqualsAndHashCode;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Alfalfagrass extends Plant {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    public Alfalfagrass() {
        super(ID_COUNTER.getAndIncrement(), 0.3, 200);    // может быть понадобится?- может - нет -maxCount
    }

    public static Alfalfagrass createRandomAlfalfagrass() {
        return new Alfalfagrass();
    }

    @Override  // это под вопросом
    public Alfalfagrass createNewOrganism() { //может быть,что надо написать public Organism createNewOrganism()
        return createRandomAlfalfagrass();
    }
}
