package characters.creatures;

import characters.interfaces.FantasticalBeing;
import enums.Gender;

/**
 * Esprit du Nord, créature et être fantastique.
 */
public class NorthernSpirit extends Creature implements FantasticalBeing {

    /**
     * Initialise un esprit du Nord.
     *
     * @param name   nom de l'esprit
     * @param gender sexe de l'esprit
     * @param age    âge de l'esprit
     * @param hunger niveau initial de faim
     * @param atRest vrai si au repos, faux si en activité
     * @param magic  niveau initial de magie de Noël
     */
    public NorthernSpirit(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        super(name, gender, age, hunger, atRest, magic);
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + " fait souffler un vent glacé.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " glisse silencieusement.");
    }

    @Override
    public void actLikeCreature() {
        System.out.println(getName() + " agit comme un esprit du Nord.");
        addMagic(7);
    }

    @Override
    public void actFantastically() {
        System.out.println(getName() + " manifeste sa nature fantastique.");
        addMagic(7);
    }
}