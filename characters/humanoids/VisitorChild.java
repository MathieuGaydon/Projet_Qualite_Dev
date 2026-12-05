package characters.humanoids;

import characters.interfaces.Entertainable;
import enums.Gender;

/**
 * Enfant visiteur du village du Père Noël : sa magie de Noël compte double.
 */
public class VisitorChild extends Humanoid implements Entertainable {

    /**
     * Initialise un enfant visiteur.
     *
     * @param name   nom de l'enfant
     * @param gender sexe de l'enfant
     * @param age    âge de l'enfant
     * @param hunger niveau initial de faim
     * @param atRest vrai si au repos, faux si en activité
     * @param magic  niveau initial de magie de Noël
     */
    public VisitorChild(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        super(name, gender, age, hunger, atRest, magic);
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + " rit joyeusement.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " se déplace en explorant le village.");
        entertain();
    }

    @Override
    public void entertain() {
        System.out.println(getName() + " se divertit.");
        addMagic(5);
    }

    @Override
    public int getEffectiveMagic() {
        return getMagic() * 2;
    }
}