package characters.humanoids;

import characters.Character;
import enums.Gender;

public abstract class Humanoid extends Character {

    protected Humanoid(String name, Gender gender, int age, int hunger, boolean atRest, int christmasMagic) {
        super(name, gender, age, hunger, atRest, christmasMagic);
    }

    public abstract void entertain();

    public abstract void work();
}
