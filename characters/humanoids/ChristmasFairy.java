package characters.humanoids;

import characters.interfaces.FantasticalBeing;
import characters.interfaces.Workable;
import enums.Gender;

/**
 * Fée de Noël capable de travailler et d'agir comme un être fantastique.
 */
public class ChristmasFairy extends Humanoid implements Workable, FantasticalBeing {

    /**
     * Initialise une fée de Noël.
     *
     * @param name   nom de la fée
     * @param gender sexe de la fée
     * @param age    âge de la fée
     * @param hunger niveau initial de faim
     * @param atRest vrai si au repos, faux si en activité
     * @param magic  niveau initial de magie de Noël
     */
    public ChristmasFairy(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        super(name, gender, age, hunger, atRest, magic);
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + " émet un tintement cristallin.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " volette légèrement dans les airs.");
    }

    @Override
    public void work() {
        System.out.println(getName() + " enchante les créations du village.");
        addMagic(8);
    }

    @Override
    public void actFantastically() {
        System.out.println(getName() + " accomplit un geste féerique.");
        addMagic(7);
    }
}