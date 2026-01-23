package org.javarush.services.util;

import org.javarush.models_entity.organism.animal.Animal;
import java.util.Objects;

public class DebugLogger {

    public static void logf(String format, Object... args) {
        if(Animal.DEBUG_MODE) {
            System.out.printf(format + "%n",  args);
        }
    }
}
