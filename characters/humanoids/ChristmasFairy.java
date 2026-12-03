package characters.humanoids;

import enums.Gender;

public class ChristmasFairy extends Humanoid {
    public ChristmasFairy(String name, Gender gender, int age, int hunger, boolean atRest, int christmasMagic) {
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
    public void entertain() {
        reevaluateChristmasMagic(5);
    }

    @Override
    public void work() {
        reevaluateChristmasMagic(8);
    }

    public void actAsFantasticalBeing() {
        reevaluateChristmasMagic(7);
    }
}
