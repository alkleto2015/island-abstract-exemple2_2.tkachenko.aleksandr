package org.javarush.models_entity.organism.animal.herbivore;

import lombok.EqualsAndHashCode;
import org.javarush.models_entity.organism.animal.Gender;
import java.util.concurrent.atomic.AtomicInteger;

/* Цей класс має невелику пастку,яка несе в собі загрозу коректної та відлагодженної роботи всього проекту.
   за умовою завдання,Гусінь має насиченість(saturation = 0).це означає,що вона буде насиченою завжди,і не помре
   від голоду- не залежно-чи знайде їду,чи не знайде.Її можуть з'їсти інші тварини(котрі можуть її їсти за умовою
   завдання),але ці тварини- теж помирають,або їх їдять інші тварини(за умовами завдання).І ми отримали ситуацію
   коли гусінь завжди насичена,гусінь має дуже велику чисельну кількість і не має ворогів,щоб її з'їли.
   і вона,щє й розмножується-це призводить до некоректної роботи всього проекту і всіх існуючих класів.
   щоб запобігти цьому треба в класі SimulationCLI- вводити кількість Гусені(Caterpillar): або 0; або 1; або 2;
   щоб вона загинула в перших днях симуляціі,і це не буде заважати корректно відпрацьовувати всім іншим классам.
   якщо ввести чисельність Гусені(Caterpillar)- від 3,та більше-це призводить до різних варіантів роботи симуляціі.
   симуляція може затягнутися на невизначений час.тому тоді,щоб подивитися результати симуляціі- треба змінити
   режим симуляціі- з режиму -ДО ВИМИРАННЯ- на режим ФІКСОВАНІ ДНІ.для цього треба
   перейти в класс SimulationCLI, в розділ-РЕЖИМИ СИМУЛЯЦІІ,і вручну- змінити симуляцію
   з режиму- config.simulationMode = SimulationMode.UNTIL_EXTINCTION; - ДО ВИМИРАННЯ(закоментувати її)
   - на режим- config.simulationMode = SimulationMode.FIXED_DAYS;- ФІКСОВАНІ ДНІ-(вона зараз закоментована,її треба розкоментувати)
   зараз працює симуляція - ДО ВИМИРАННЯ - UNTIL_EXTINCTION.
*/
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
