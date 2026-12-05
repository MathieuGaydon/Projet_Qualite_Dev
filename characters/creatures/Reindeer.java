package characters.creatures;

import enums.Gender;

/**
 * Renne du village du Père Noël.
 */
public class Reindeer extends Creature {

    /**
     * Initialise un renne.
     *
     * @param name   nom du renne
     * @param gender sexe du renne
     * @param age    âge du renne
     * @param hunger niveau initial de faim
     * @param atRest vrai si au repos, faux si en activité
     * @param magic  niveau initial de magie de Noël
     */
    public Reindeer(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        super(name, gender, age, hunger, atRest, magic);
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + " renifle et fait tinter son grelot.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " trotte ou galope dans la neige.");
    }

    @Override
    public void actLikeCreature() {
        System.out.println(getName() + " se comporte comme un renne.");
        addMagic(6);
    }
}