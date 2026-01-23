package org.javarush.models_entity.organism.plant;

import lombok.EqualsAndHashCode;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Licorice extends Plant {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    public Licorice() {
        super(ID_COUNTER.getAndIncrement(), 0.3, 200);
    }

    public static Licorice createRandomLicorice() {
        return new Licorice();
    }

    @Override  // это под вопросом
    public Licorice createNewOrganism() {
        return createRandomLicorice();
    }
}
