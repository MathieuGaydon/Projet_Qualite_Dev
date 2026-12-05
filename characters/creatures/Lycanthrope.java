package characters.creatures;

import characters.humanoids.Humanoid;
import characters.interfaces.FantasticalBeing;
import enums.Gender;

/**
 * Lycanthrope pouvant agir en être fantastique et dévorer un humanoïde.
 */
public class Lycanthrope extends Creature implements FantasticalBeing {

    /**
     * Initialise un lycanthrope.
     *
     * @param name   nom du lycanthrope
     * @param gender sexe du lycanthrope
     * @param age    âge du lycanthrope
     * @param hunger niveau initial de faim
     * @param atRest vrai si au repos, faux si en activité
     * @param magic  niveau initial de magie de Noël
     */
    public Lycanthrope(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        super(name, gender, age, hunger, atRest, magic);
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + " pousse un grognement sourd.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " se déplace furtivement.");
    }

    @Override
    public void actLikeCreature() {
        System.out.println(getName() + " agit comme un lycanthrope.");
        addMagic(6);
    }

    @Override
    public void actFantastically() {
        System.out.println(getName() + " déploie sa nature fantastique.");
        addMagic(6);
    }

    /**
     * Dévore l'humanoïde cible s'il est présent et met à jour la magie.
     *
     * @param target humanoïde ciblé
     */
    public void devour(Humanoid target) {
        if (target != null) {
            System.out.println(getName() + " dévore " + target.getName() + ".");
            addMagic(5);
        }
    }
}