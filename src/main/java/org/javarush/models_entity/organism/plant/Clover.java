package org.javarush.models_entity.organism.plant;

import lombok.EqualsAndHashCode;
import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(callSuper = true)
public class Clover extends Plant {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    public Clover() {
        super(ID_COUNTER.getAndIncrement(), 0.3, 200);
    }

    public static Clover createRandomClover() {
        return new Clover();
    }

    @Override  // это под вопросом
    public Clover createNewOrganism() {
        return createRandomClover();
    }
}
