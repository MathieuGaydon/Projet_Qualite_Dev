package characters.humanoids;

import enums.Gender;

public class PostalElf extends Humanoid {
    public PostalElf(String name, Gender gender, int age, int hunger, boolean atRest, int christmasMagic) {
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
        reevaluateChristmasMagic(4);
    }

    @Override
    public void work() {
        reevaluateChristmasMagic(8);
    }
}
