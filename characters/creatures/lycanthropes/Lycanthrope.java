package characters.creatures.lycanthropes;

import characters.creatures.Creature;
import characters.humanoids.Humanoid;
import characters.interfaces.FantasticalBeing;
import enums.Gender;
import enums.AgeCategory;
import enums.DominanceRank;

/**
 * Lycanthrope pouvant agir en être fantastique et dévorer un humanoïde.
 */
public class Lycanthrope extends Creature implements FantasticalBeing {

    private AgeCategory ageCategory;
    private int strength;
    private int dominationFactor;
    private DominanceRank rank;
    private int impetuosity;
    private Pack pack;
    private boolean human;

    /**
     * Initialise un lycanthrope.
     *
     * @param name              nom du lycanthrope
     * @param gender            sexe du lycanthrope
     * @param age               âge du lycanthrope
     * @param hunger            niveau initial de faim
     * @param atRest            vrai si au repos, faux si en activité
     * @param magic             niveau initial de magie de Noël
     */

    public Lycanthrope(String name, Gender gender, int age, int hunger, boolean atRest, int magic, AgeCategory ageCategory, DominanceRank rank, Pack pack, int strength, int impetuosity) {
        super(name, gender, age, hunger, atRest, magic);
        this.ageCategory = ageCategory;
        this.strength = strength;
        this.impetuosity = impetuosity;
        this.dominationFactor = 0;
        this.rank = rank;
        this.pack = pack;
        this.human = false;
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
    public void actLikeFantasticalBeing() {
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

    /**
     * Calcul le niveau du lycanthrope
     *
     * @return le niveau du lycanthrope
     */
    public int getLevel(){
        int rankPenalty = (rank == null) ? 0 : rank.ordinal();
        return  ageCategory.getLevelBonus() + strength + dominationFactor - rankPenalty;
    }

    /**
     * Indique si le lycanthrope est solitaire
     *
     * @return vrai s'il n'appartient a aucune meute
     */
    public boolean isAlone(){
        return pack == null;
    }

    /**
     * *Affiche les caractéristiques du lycanthrope
     */
    public void displayCharacteristics() {
        System.out.println("Lycanthrope " + getName());
        System.out.println(" Sexe : " + getGender());
        System.out.println(" Catégorie d'âge : " + ageCategory);
        System.out.println(" Force : " + strength);
        System.out.println(" Facteur de domination : " + dominationFactor);
        System.out.println(" Rang : " + (rank == null ? "aucun" : rank));
        System.out.println(" Niveau : " + getLevel());
        System.out.println(" Impétuosité : " + impetuosity);
        System.out.println(" Meute : " + (isAlone() ? "solitaire" : "membre d'une meute"));
    }

    public void howl(){
        System.out.println(getName() + " hurle");
    }

    /**
    * Fait entendre un hurlement (impossible s'il est devenu humain)
     */
    public void hear(){
        if (human){
            return;
        }
        System.out.println(getName() + " entend un hurlement.");
    }

    /**
     * Sépare le lycanthrope de sa meute : il devient solitaire et perd son rang
     */

    public void leavePack() {
        pack = null;
        rank = null;
    }

    /**
     * Transforme le lycanthrope en humain
     */

    public void transformIntoHuman(){
        human = true;
    }

    public AgeCategory getAgeCategory() {
        return ageCategory;
    }

    public int getStrength() {
        return strength;
    }

    public int getDominationFactor(){
        return dominationFactor;
    }

    public void setDominationFactor(int dominationFactor){
        this.dominationFactor = dominationFactor;
    }

    /**
     * Retourne le rang du lycanthrope.
     *
     * @return rang du lycanthrope
     */
    public DominanceRank getRank() {
        return rank;
    }

    public void setRank(DominanceRank rank){
        this.rank = rank;
    }

   public int getImpetuosity(){
        return impetuosity;
   }

    /**
     * Retourne la meute du lycanthrope.
     *
     * @return meute du lycanthrope
     */
    public Pack getPack() {
        return pack;
    }

    /**
     * Définit la meute du lycanthrope.
     *
     * @param pack nouvelle meute du lycanthrope
     */
    public void setPack(Pack pack){
        this.pack = pack;
    }

    public boolean isHuman() {
        return human;
    }
}