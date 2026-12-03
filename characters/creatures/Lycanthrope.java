package characters.creatures;

import enums.Gender;
import characters.humanoids.Humanoid;

public class Lycanthrope extends Creature {

    public Lycanthrope(String name, Gender gender, int age, int hunger, boolean atRest, int christmasMagic) {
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

    public void devour(Humanoid target) {
        if (target != null) {
            reevaluateChristmasMagic(5);
        }
    }
}

