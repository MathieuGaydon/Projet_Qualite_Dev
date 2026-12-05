package characters.creatures;

import characters.Character;
import enums.Gender;

/**
 * Classe abstraite représentant une créature fantastique ou animale du village du Père Noël.
 */
public abstract class Creature extends Character {

    /**
     * Initialise une créature avec ses caractéristiques de base.
     *
     * @param name   nom de la créature
     * @param gender sexe de la créature
     * @param age    âge de la créature
     * @param hunger niveau initial de faim
     * @param atRest vrai si la créature est au repos, faux si elle est en activité
     * @param magic  niveau initial de magie de Noël
     */
    protected Creature(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        super(name, gender, age, hunger, atRest, magic);
    }

    /**
     * Fait agir la créature selon sa nature propre.
     */
    public abstract void actLikeCreature();
}