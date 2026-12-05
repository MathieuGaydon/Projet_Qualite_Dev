package characters.humanoids;

import characters.interfaces.Entertainable;
import characters.interfaces.FantasticalBeing;
import characters.interfaces.Workable;
import enums.Gender;

/**
 * Lutin du village, pouvant travailler, se divertir, agir en être fantastique
 * et effectuer des farces lorsqu'il est farceur.
 */
public class Elf extends Humanoid implements Workable, Entertainable, FantasticalBeing {
    private boolean mischievous;

    /**
     * Initialise un lutin.
     *
     * @param name        nom du lutin
     * @param gender      sexe du lutin
     * @param age         âge du lutin
     * @param hunger      niveau initial de faim
     * @param atRest      vrai si au repos, faux si en activité
     * @param magic       niveau initial de magie de Noël
     * @param mischievous vrai si le lutin est temporairement farceur
     */
    public Elf(String name, Gender gender, int age, int hunger, boolean atRest, int magic, boolean mischievous) {
        super(name, gender, age, hunger, atRest, magic);
        this.mischievous = mischievous;
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + " pousse un petit rire espiègle.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " trottine avec vivacité.");
    }

    @Override
    public void entertain() {
        System.out.println(getName() + " se divertit.");
        addMagic(5);
    }

    @Override
    public void work() {
        System.out.println(getName() + " fabrique des jouets.");
        addMagic(8);
    }

    @Override
    public void actFantastically() {
        System.out.println(getName() + " fait preuve de magie de lutin.");
        addMagic(6);
    }

    /**
     * Tire et exécute une farce aléatoire parmi celles disponibles.
     *
     * @return nom de la farce réalisée
     */
    public String pullPrank() {
        String[] pranks = {
                "lait magique",
                "soupe au bas",
                "papier toilette roulé",
                "yeux remuants",
                "tyrolienne"
        };
        String prank = pranks[(int) (Math.random() * pranks.length)];
        System.out.println(getName() + " réalise une farce : " + prank + ".");
        return prank;
    }

    /**
     * Indique si le lutin est actuellement farceur.
     *
     * @return vrai si farceur, faux sinon
     */
    public boolean isMischievous() {
        return mischievous;
    }

    /**
     * Définit si le lutin est farceur.
     *
     * @param mischievous nouvel état farceur
     */
    public void setMischievous(boolean mischievous) {
        this.mischievous = mischievous;
    }
}