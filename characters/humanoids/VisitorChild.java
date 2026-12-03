package characters.humanoids;

import enums.Gender;

public class VisitorChild extends Humanoid {

    public VisitorChild(String name, Gender gender, int age, int hunger, boolean atRest, int christmasMagic) {
        super(name, gender, age, hunger, atRest, christmasMagic);
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + ".");
    }

    @Override
    public void move() {
        entertain();
    }

    @Override
    public void entertain() {
        reevaluateChristmasMagic(5);
    }

    @Override
    public void work() {
        // l'enfant visiteur ne travaille pas ici
    }

    @Override
    public void reevaluateChristmasMagic(int delta) {
        super.reevaluateChristmasMagic(delta * 2);
    }
}
