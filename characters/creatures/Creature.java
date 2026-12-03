package characters.creatures;

import characters.Character;
import enums.Gender;

public abstract class Creature extends Character {

    protected Creature(String name, Gender gender, int age, int hunger, boolean atRest, int christmasMagic) { // protected ?
        super(name, gender, age, hunger, atRest, christmasMagic);
    }

    public abstract void actLikeACreature();
}
