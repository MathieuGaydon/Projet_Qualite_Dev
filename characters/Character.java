package characters;

import enums.Food;
import enums.Gender;

/**
 * Classe abstraite représentant un personnage générique du village du Père Noël.
 */
public abstract class Character {
    private final String name;
    private final Gender gender;
    private int age;
    private int hunger;
    private boolean atRest;
    private int magic;

    /**
     * Initialise un personnage avec ses caractéristiques de base.
     *
     * @param name   nom du personnage
     * @param gender sexe du personnage
     * @param age    âge du personnage
     * @param hunger niveau initial de faim (borné à 0 minimum)
     * @param atRest vrai si le personnage est au repos, faux s'il est en activité
     * @param magic  niveau initial de magie de Noël
     */
    protected Character(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.hunger = Math.max(0, hunger);
        this.atRest = atRest;
        this.magic = magic;
    }

    /**
     * Fait émettre un son propre au personnage.
     */
    public abstract void emitSound();

    /**
     * Déplace le personnage selon son comportement propre.
     */
    public abstract void move();

    /**
     * Réduit la faim du personnage selon la valeur nutritive de l'aliment,
     * uniquement s'il n'est pas au repos.
     *
     * @param food nourriture consommée
     */
    public void restore(Food food) {
        if (!atRest && food != null) {
            int foodValue = food.getNutritionalValue();
            this.hunger = Math.max(0, this.hunger - foodValue);
        }
    }

    /**
     * Augmente le niveau de faim du personnage de la quantité indiquée.
     *
     * @param amount quantité à ajouter à la faim (ignorée si négative ou nulle)
     */
    public void increaseHunger(int amount) {
        if (amount > 0) {
            this.hunger += amount;
        }
    }

    /**
     * Définit explicitement si le personnage est au repos ou en activité.
     *
     * @param atRest vrai pour mettre au repos, faux pour mettre en activité
     */
    public void setAtRest(boolean atRest) {
        this.atRest = atRest;
    }

    /**
     * Met le personnage au repos.
     */
    public void rest() {
        this.atRest = true;
    }

    /**
     * Met le personnage en activité.
     */
    public void wakeUp() {
        this.atRest = false;
    }

    /**
     * Bascule le personnage entre l'état de repos et l'état d'activité.
     */
    public void toggleRest() {
        this.atRest = !this.atRest;
    }

    /**
     * Modifie le niveau de magie de Noël du personnage.
     *
     * @param delta variation de magie (positive pour augmenter, négative pour diminuer)
     */
    public void addMagic(int delta) {
        this.magic += delta;
    }

    /**
     * Retourne la valeur de magie de Noël prise en compte dans la simulation.
     *
     * @return magie effective du personnage
     */
    public int getEffectiveMagic() {
        return magic;
    }

    /**
     * Retourne le nom du personnage.
     *
     * @return nom du personnage
     */
    public String getName() {
        return name;
    }

    /**
     * Retourne le sexe du personnage.
     *
     * @return sexe du personnage
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * Retourne l'âge du personnage.
     *
     * @return âge du personnage
     */
    public int getAge() {
        return age;
    }

    /**
     * Modifie l'âge du personnage.
     *
     * @param age âge du personnage
     */
    public void setAge(int age) {
        this.age=age;
    }

    /**
     * Retourne l'indicateur de faim du personnage.
     *
     * @return niveau de faim
     */
    public int getHunger() {
        return hunger;
    }

    /**
     * Indique si le personnage est actuellement au repos.
     *
     * @return vrai si au repos, faux sinon
     */
    public boolean isAtRest() {
        return atRest;
    }

    /**
     * Retourne le niveau brut de magie de Noël du personnage.
     *
     * @return magie de Noël
     */
    public int getMagic() {
        return magic;
    }
}