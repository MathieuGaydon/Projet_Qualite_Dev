package characters.creatures;

import enums.Gender;

public class Reindeer extends Creature {

    public Reindeer(String name, int age, Gender gender, int hunger, boolean atRest, int christmasMagic) {
        super(name, gender, age, hunger, atRest, christmasMagic);
    }
    @Override
    public void emitSound() {
        System.out.println(getName() + ".");
    }

    @Override
    public void move() {
        System.out.println(getName() + ".");
    }

    @Override
    public void actLikeACreature() {
        reevaluateChristmasMagic(6);
    }
}
