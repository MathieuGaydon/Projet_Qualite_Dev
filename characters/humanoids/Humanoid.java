package characters.humanoids;

import characters.Character;
import enums.Gender;

/**
 * Classe abstraite représentant un personnage humanoïde du village du Père Noël.
 */
public abstract class Humanoid extends Character {

    /**
     * Initialise un humanoïde avec ses caractéristiques de base.
     *
     * @param name   nom de l'humanoïde
     * @param gender sexe de l'humanoïde
     * @param age    âge de l'humanoïde
     * @param hunger niveau initial de faim
     * @param atRest vrai si l'humanoïde est au repos, faux s'il est en activité
     * @param magic  niveau initial de magie de Noël
     */
    protected Humanoid(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        super(name, gender, age, hunger, atRest, magic);
    }
}