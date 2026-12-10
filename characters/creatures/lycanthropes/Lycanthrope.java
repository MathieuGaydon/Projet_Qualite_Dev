package characters.creatures.lycanthropes;

import buildings.Enclosure;
import characters.creatures.Creature;
import characters.humanoids.Humanoid;
import characters.interfaces.FantasticalBeing;
import enums.Gender;
import enums.AgeCategory;
import enums.DominanceRank;
import enums.HowlType;

import java.util.List;
import java.util.Random;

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
    private boolean failedAlphaChallenge = false;

    /**
     * Initialise un lycanthrope.
     *
     * @param name          nom du lycanthrope
     * @param gender        sexe du lycanthrope
     * @param age           âge du lycanthrope
     * @param hunger        niveau initial de faim
     * @param atRest        vrai si au repos, faux si en activité
     * @param magic         niveau initial de magie de Noël
     * @param ageCategory   catégorie d'âge du lycanthrope
     * @param rank          rang du lycanthrope
     * @param pack          meute du lycanthrope
     * @param strength      force du lycanthrope
     * @param impetuosity   impétuosité du lycanthrope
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

    public Lycanthrope(String name, Gender gender, int age, int hunger, boolean atRest, int magic) {
        this(name, gender, age, hunger, atRest, magic, (age>=60) ? AgeCategory.OLD : (age >= 18 ? AgeCategory.ADULT : AgeCategory.YOUNG), null, null, 10, 5);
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

    /**
     * Fait hurler le lycanthrope : tous les auditeurs entendent le hurlement
     *
     * @param howl hurlement émis
     * @param listeners lycanthrope qui peuvent l'entendre
     */
    public void howl(Howl howl, List<Lycanthrope> listeners){
        System.out.println(getName() + " hurle");
        howl.displayHowlCharacteristics();
        for (Lycanthrope listener : listeners) {
            if (listener !=this){
                listener.hear(howl);
            }
        }
    }

    /**
     * Fait entendre un hurlement (impossible s'il est devenu humain)
     * Sa réponse est seulement affichée : elle n'appelle pas d'autre réponse
     *
     * @param howl hurlement entendu
     */
    public void hear(Howl howl){
        if (human){
            return;
        }
        System.out.println(getName() + " entend un hurlement de " + howl.getEmitter().getName());
        Howl answer = chooseAnswer(howl);
        if (answer != null){
            System.out.println(getName() + " répond :");
            answer.displayHowlCharacteristics();
        }
    }

    /**
     * Choisit la réponse à un hurlement entendu
     *
     * @param howl hurlement entendu
     * @return le hurlement de réponse, ou null s'il ne répond pas
     */
    private Howl chooseAnswer(Howl howl) {
        Lycanthrope emitter = howl.getEmitter();
        if (howl.getType() == HowlType.PACK) {
            if (isAlone() || emitter.isAlone()) {
                return null;
            }
            boolean samePack = pack == emitter.getPack();
            if (samePack || Math.random() < 0.5) {
                return new Howl(HowlType.PACK, this, null);
            }
        } else if (howl.getType() == HowlType.DOMINATION && howl.getTarget() == this) {
            if(emitter.getLevel() > getLevel()) {
                return new Howl(HowlType.SUBMISSION, this, emitter);
            }
            return new Howl(HowlType.AGGRESSION, this, emitter);
        }
        return null;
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
     * Selon son niveau, il peut quitter sa meute et son enclos
     *
     * @param enclosure enclos du lycanthrope (null possible)
     * @return true en cas de départ de la meute et de l'enclos sinon false
     */
    public boolean transformIntoHuman(Enclosure enclosure){
        this.human = true;
        // Calcul probabilité de quitter la meute et l'enclos (bornée entre 15 et 85%)
        int probability = Math.min(85, Math.max(15, getLevel() * 2));
        Random random = new Random();
        // Nombre aléatoire entre 0 et 99
        int draw = random.nextInt(100);

        if (draw < probability) {
            System.out.println(getName() + " quitte la meute et l'enclos.");
            if (this.pack != null) {
                this.pack.handleMemberDeparture(this);
                leavePack();
            }
            if (enclosure != null) {
                enclosure.removeCharacter(this);
            }
            return true;
        }
        return false;
    }

    /**
     * Faire vieillir le lycanthrope d'un an
     * et mettre à jour sa catégorie d'âge si besoin.
     */
    public void growOlder(){
        setAge(getAge()+1);
        AgeCategory previousCategory = this.ageCategory;
        if (getAge() >= 60) {
            this.ageCategory = AgeCategory.OLD;
        } else if (getAge() >= 18) {
            this.ageCategory = AgeCategory.ADULT;
        } else {
            this.ageCategory = AgeCategory.YOUNG;
        }
        if (previousCategory != this.ageCategory) {
            System.out.println(getName() + " devient " + this.ageCategory);
        }
    }

    /**
     * Retourne la catégorie d'âge du lycanthrope.
     *
     * @return catégorie d'âge du lycanthrope
     */
    public AgeCategory getAgeCategory() {
        return ageCategory;
    }

    /**
     * Retourne la force du lycanthrope.
     *
     * @return force du lycanthrope
     */
    public int getStrength() {
        return strength;
    }

    /**
     * Retourne le facteur de domination du lycanthrope.
     *
     * @return facteur de domination du lycanthrope
     */
    public int getDominationFactor(){
        return dominationFactor;
    }

    /**
     * Définit le facteur de domination du lycanthrope.
     *
     * @param dominationFactor nouveau facteur de domination du lycanthrope
     */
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

    /**
     * Définit le rang du lycanthrope.
     *
     * @param rank nouveau rang du lycanthrope
     */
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

    /**
     * Retourne si le lycanthrope est humain ou non.
     *
     * @return true si lycanthrope est humain, sinon false
     */
    public boolean isHuman() {
        return human;
    }

    /**
     * Retourne si le lycanthrope se sent supérieur à sa cible ou non.
     *
     * @return true si lycanthrope se considère supérieur à sa cible, sinon false
     */
    private boolean considersTargetDominable(Lycanthrope target){
        return this.strength + this.impetuosity >= target.getStrength();
    }

    /**
     * Retourne si le lycanthrope est une femelle alpha ou non.
     *
     * @return true si lycanthrope est une femelle alpha, sinon false
     */
    private boolean isFemaleAlpha(Lycanthrope target){
        return target.getGender() == Gender.FEMALE && target.getRank() == DominanceRank.α;
    }

    /**
     * Ajuste le facteur de domination du lycanthrope.
     *
     * @param number nouveau facteur de domination du lycanthrope
     */
    public void adjustDominationFactor(int number){
        this.dominationFactor += number;
    }

    /**
     * Tente de dominer une cible, celle-ci ne doit pas être une femelle alpha et doit être jugé dominable selon la force et l'impétuosité.
     * En cas de réussite, les facteurs de domination sont mis à jour et les rangs échangés.
     * Sinon la cible se montre agressive et son facteur de domination diminue.
     *
     * @param target cible de la tentative de domination
     */
    public void tryToDominate(Lycanthrope target){
        if (isAlone() || target.isAlone() || isFemaleAlpha(target) || !considersTargetDominable(target)){
            return;
        }
        if(this.getLevel() > target.getLevel() || target.getRank() == DominanceRank.ω){
            this.adjustDominationFactor(1);
            target.adjustDominationFactor(-1);
            if (this.rank.ordinal() > target.getRank().ordinal()) {
                DominanceRank previousRank = this.rank;
                this.rank = target.getRank();
                target.setRank(previousRank);
            }
        } else {
            target.adjustDominationFactor(-1);
            if (target.getGender() == Gender.MALE && target.getRank() == DominanceRank.α) {
                this.failedAlphaChallenge = true;
            }
            System.out.println(target.getName() + " se montre agressif envers "+  this.getName() + ".");
        }
    }

    /**
     * Permet à un lycanthrope de quitter la meute
     * s'il est de rang oméga ou s'il a échoué à dominer le mâle alpha.
     *
     */
    public void disperse() {
        if(!isAlone() && (rank == DominanceRank.ω || failedAlphaChallenge)){
            System.out.println(getName() + " quitte la meute.");
            this.pack.handleMemberDeparture(this);
            leavePack();
            failedAlphaChallenge = false;
        }
    }
}