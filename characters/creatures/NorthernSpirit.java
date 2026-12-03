package characters.creatures;

import enums.Gender;

public class NorthernSpirit extends Creature {

    public NorthernSpirit(String name, Gender gender, int age, int hunger, boolean atRest, int christmasMagic) {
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
        reevaluateChristmasMagic(7);
    }
}
