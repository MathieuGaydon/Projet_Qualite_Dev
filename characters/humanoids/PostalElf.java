package characters.humanoids;

import characters.interfaces.Workable;
import enums.Gender;

/**
 * Elfe postier chargé du courrier et de la poste.
 */
public class PostalElf extends Humanoid implements Workable {

    /**
     * Initialise un elfe postier.
     *
     * @param name   nom de l'elfe postier
     * @param gender sexe de l'elfe postier
     * @param age    âge de l'elfe postier
     * @param hunger niveau initial de faim
     * @param atRest vrai si au repos, faux si en activité
     * @param magic  niveau initial de magie de Noël
     */
    public PostalElf(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        super(name, gender, age, hunger, atRest, magic);
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + " fredonne en triant le courrier.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " avance avec sa sacoche postale.");
    }

    @Override
    public void work() {
        System.out.println(getName() + " trie les lettres destinées au Père Noël.");
        addMagic(8);
    }
}