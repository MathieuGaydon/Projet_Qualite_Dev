package characters.creatures.lycanthropes;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import buildings.Enclosure;
import enums.Gender;
import enums.DominanceRank;
import enums.AgeCategory;

public class Pack {
    private final Enclosure enclosure;
    private final List<Lycanthrope> members;
    private AlphaCouple alphaCouple;
    private boolean inColony;

    private static final Set<String> OCCUPIED_LOCATIONS = new HashSet<>();

    public Pack(Enclosure enclosure, List<Lycanthrope> members) {
        this(enclosure, members, false);
    }

    public Pack(Enclosure enclosure, List<Lycanthrope> members, boolean inColony) {
        if (!inColony) {
            registerEnclosure(enclosure);
        }
        this.enclosure = enclosure;
        this.members = members;
        this.inColony = inColony;
    }

    /**
     * Retourne l'enclos de la meute.
     *
     * @return enclos de la meute
     */
    public Enclosure getEnclosure() {
        return enclosure;
    }

    /**
     * Retourne la liste des membres de la meute.
     *
     * @return liste des membres de la meute
     */
    public List<Lycanthrope> getMembers() {
        return members;
    }

    /**
     * Affiche les caractéristiques de la meute et du couple alpha.
     */
    public void displayCharacteristics(){
        System.out.println("Meute situé dans l'enclos " + enclosure.getName());
        System.out.println("Nombre de membres :" + members.size());
        if(alphaCouple==null) {
            System.out.println("Aucun couple alpha.");
        } else {
            System.out.println("Mâle alpha : " + alphaCouple.getMale().getName());
            System.out.println("Femelle alpha : " + alphaCouple.getFemale().getName());
        }
    }

    /**
     * Affiche les caractéristiques de tous les lycanthropes.
     */
    public void displayMembersCharacteristics(){
        System.out.println("Membres de la meute située dans l'enclos " + enclosure.getName() + " :");
        for (Lycanthrope member : members){
            System.out.println(member);
        }
    }

    /**
     * Ajout des autres lycanthropes à la meute, on descend d'un rang à chaque itération si on arrive à omega on l'assigne une fois puis on assigne uniquement des psi
     *
     * @param lycanthropes liste des lycanthropes à ajouter à la hiérarchie
     */
    public void createNewHierarchy(List<Lycanthrope> lycanthropes){
        DominanceRank nextRank = DominanceRank.β;
        boolean omegaAssigned = false;
        for(Lycanthrope lycanthrope : lycanthropes){
            if (lycanthrope != alphaCouple.getMale() && lycanthrope != alphaCouple.getFemale()) {
                if (nextRank == DominanceRank.ω && omegaAssigned) {
                    lycanthrope.setRank(DominanceRank.ψ);
                } else {
                    lycanthrope.setRank(nextRank);
                    if (nextRank == DominanceRank.ω) {
                        omegaAssigned = true;
                    } else {
                        nextRank = nextRank.getLowerRank();
                    }
                }
                addMember(lycanthrope);
            }
        }
    }

    /**
     * Affiche les caractéristiques de la meute et du couple alpha.
     */
    public AlphaCouple getAlphaCouple() {
        return alphaCouple;
    }

    /**
     * Cherche l'adulte le plus fort d'un genre.
     *
     * @param gender genre recherché
     * @return l'adulte le plus fort ou null s'il n'y en a pas
     * Cherche l'adulte le plus fort d'un genre.
     *
     * @param gender genre recherché
     * @return l'adulte le plus fort ou null s'il n'y en a pas
     */

    private Lycanthrope findStrongestAdult(Gender gender) {
        Lycanthrope strongest = null;
        for(Lycanthrope member : members){
            if (member.getGender() == gender && member.getAgeCategory() == AgeCategory.ADULT
                    && (strongest == null || member.getStrength() > strongest.getStrength())) {
                strongest = member;
            }
        }
        return strongest;
    }

    /**
     * Retourne si un groupe de lycanthropes solitaires peut former un couple alpha.
     * Vérifie si il y a bien au moins un mâle et une femelle dans le groupe.
     *
     * @param solitaries liste de lycanthropes solitaires.
     * @return vrai si il y a bien au moins un mâle et une femelle dans le groupe sinon faux
     */
    public static boolean canFormAlphaCouple(Set<Lycanthrope> solitaries) {
        boolean hasAdultMale = false;
        boolean hasAdultFemale = false;
        for (Lycanthrope lycanthrope : solitaries) {
            if (lycanthrope.isAlone() && lycanthrope.getAgeCategory()==enums.AgeCategory.ADULT){
                if (lycanthrope.getGender() == enums.Gender.MALE){
                    hasAdultMale = true;
                } else if (lycanthrope.getGender() == enums.Gender.FEMALE) {
                    hasAdultFemale = true;
                }
            }
        }
        return hasAdultFemale && hasAdultMale;
    }

    /**
     * Constitue le couple alpha : le mâle adulte et la femelle adulte les plus forts de la meute.
     * Les deux prennent le rang alpha.
     */
    public void formAlphaCouple() {
        Lycanthrope male = findStrongestAdult(Gender.MALE);
        Lycanthrope female = findStrongestAdult(Gender.FEMALE);
        if (male == null || female == null) {
            System.out.println("Impossible de former un couple, il manque un mâle ou une femelle adulte.");
            return;
        }
        male.setRank(DominanceRank.α);
        female.setRank(DominanceRank.α);
        alphaCouple = new AlphaCouple(male, female);
    }

    /**
     * Cherche l'adulte de plus haut niveau d'un genre.
     *
     * @param gender genre recherché
     * @return l'adulte de plus haut niveau, ou null s'il n'y en a pas
     */
    private Lycanthrope findHighestLevelAdult(Gender gender) {
        Lycanthrope best = null;
        for (Lycanthrope member : members) {
            if (member.getGender() == gender && member.getAgeCategory() == AgeCategory.ADULT
                    && (best == null || member.getLevel() > best.getLevel())){
                best = member;
            }
        }
        return best;
    }

    /**
     * Constitue un nouveau couple alpha après la chute de l'ancien mâle alpha.
     * La nouvelle femelle alpha est la femelle adulte de plus haut niveau (cela peut être l'ancienne).
     * Une femelle déchue prend le rang de son ancien conjoint.
     *
     * @param newMale nouveau mâle alpha
     * @param oldMale ancien mâle alpha
     */
    private void renewAlphaCouple(Lycanthrope newMale, Lycanthrope oldMale) {
        Lycanthrope oldFemale = alphaCouple.getFemale();
        Lycanthrope newFemale = findHighestLevelAdult(Gender.FEMALE);
        if(newFemale == null) {
            System.out.println("Plus de femelle adulte : la meute n'a plus de couple alpha.");
            alphaCouple = null;
            return;
        }
        if (newFemale != oldFemale){
            oldFemale.setRank(oldMale.getRank());
            newFemale.setRank(DominanceRank.α);
        }
        alphaCouple = new AlphaCouple(newMale, newFemale);
    }

    /**
     * Un mâle adulte de la meute tente de dominer le mâle alpha.
     * Si le mâle est dominé, un nouveau couple alpha est constitué.
     *
     * @param challenger mâle qui défie le mâle alpha
     */
    public void challengeMaleAlpha(Lycanthrope challenger) {
        if (alphaCouple == null || !members.contains(challenger) || challenger.getGender() != Gender.MALE
                || challenger.getAgeCategory() != AgeCategory.ADULT || challenger == alphaCouple.getMale()){
            return;
        }
        Lycanthrope oldMale = alphaCouple.getMale();
        challenger.tryToDominate(oldMale);
        if (oldMale.getRank() != DominanceRank.α) {
            renewAlphaCouple(challenger, oldMale);
        }
    }

    /**
     * Décroit les rangs de domination des lycanthropes de la meute ayant un facteur de domination inférieur à -5
     */
    public void decreaseDominationRanksNaturally() {
        for(Lycanthrope lycanthrope : members) {
            if(lycanthrope != alphaCouple.getMale() && lycanthrope != alphaCouple.getFemale() && lycanthrope.getRank() != DominanceRank.ω) {
                lycanthrope.adjustDominationFactor(-1);
                if (lycanthrope.getDominationFactor() < -5 && !isLastOfGenderAtRank(lycanthrope, lycanthrope.getRank())){
                    lycanthrope.setRank(lycanthrope.getRank().getLowerRank());
                    lycanthrope.setDominationFactor(0);
                }
            }
        }
    }

    public void declareOmegaMembers() {
        int minDominationFactor = members.getFirst().getDominationFactor();
        for (Lycanthrope lycanthrope : members) {
            if (lycanthrope.getDominationFactor() < minDominationFactor) {
                minDominationFactor = lycanthrope.getDominationFactor();
            }
        }

        for (Lycanthrope lycanthrope : members){
            if (lycanthrope.getDominationFactor() == minDominationFactor){
                lycanthrope.setRank(DominanceRank.ω);
            }
        }
    }

    /**
     * Retourne si le lycanthrope qui doit baisser en rang est le dernier de son rang dans son genre.
     *
     * @param lycanthrope   lycanthrope susceptible de baisser de rang
     * @param rank          rang dans la meute
     * @return true si le lycanthrope devant baisser en rang est le dernier de celui-ci dans son genre, sinon false
     */
    public boolean isLastOfGenderAtRank(Lycanthrope lycanthrope, DominanceRank rank) {
        for (Lycanthrope member : members){
            if (member != lycanthrope && member.getGender() == lycanthrope.getGender() && member.getRank() == rank){
                return false;
            }
        }
        return true;
    }

    /**
     * Ajoute un lycanthrope de la meute
     *
     * @param lycanthrope   lycanthrope à ajouter
     */
    public void addMember(Lycanthrope lycanthrope) {
        if (!members.contains(lycanthrope)){
            members.add(lycanthrope);
        }
    }

    /**
     * Retire un lycanthrope de la meute
     *
     * @param lycanthrope   lycanthrope à retirer
     */
    public void removeMember(Lycanthrope lycanthrope) {
        members.remove(lycanthrope);
    }

    /**
     * Indique si au moins un membre de la meute a le rang donné.
     *
     * @param rank rang recherché
     * @return true si un membre a ce rang, sinon false
     */
    private boolean hasMemberAtRank(DominanceRank rank) {
        for (Lycanthrope member : members) {
            if (member.getRank() == rank) {
                return true;
            }
        }
        return false;
    }

    /**
     * Lance une reproduction du couple alpha, seulement pendant la saison des amours.
     * les jeunes sont β s'il n'y a pas déjà de β dans la meute, sinon ils sont γ
     *
     * @param breedingSeason vrai si c'est la saison des amours;
     */

    public void launchReproduction(boolean breedingSeason) {
        if (!breedingSeason) {
            System.out.println("Ce n'est pas la saison des amours.");
            return;
        }
        if (alphaCouple == null) {
            System.out.println("Pas de couple alpha : aucune reproduction possible.");
            return;
        }
        DominanceRank youngRank = hasMemberAtRank(DominanceRank.β) ? DominanceRank.γ : DominanceRank.β;
        List<Lycanthrope> youngs = alphaCouple.reproduce(this, youngRank);
        for (Lycanthrope young : youngs) {
            addMember(young);
        }
        System.out.println("Il y a " + youngs.size() + " jeune(s) nouveau(x) née dans la meute de l'enclos " + enclosure.getName() + ".");
    }

    /**
     * Gère le départ d'un lycanthrope, réorganise la meute si un membre du couple alpha part.
     *
     * @param departing lycanthrope quittant la meute;
     */
    public void handleMemberDeparture(Lycanthrope departing) {
        removeMember(departing);
        if(departing == alphaCouple.getMale()){
            Lycanthrope newMale = findHighestLevelAdult(Gender.MALE);
            if (newMale == null){
                System.out.println("Il n'y a plus de mâles, la meute n'a plus de couple alpha.");
                if (alphaCouple.getFemale() != null){
                    alphaCouple.getFemale().setRank(DominanceRank.β);
                }
                alphaCouple = null;
                return;
            }
            newMale.setRank(DominanceRank.α);
            renewAlphaCouple(newMale, departing);
        } else if (departing == alphaCouple.getFemale()){
            Lycanthrope newFemale = findHighestLevelAdult(Gender.FEMALE);
            if (newFemale == null){
                System.out.println("Il n'y a plus de femelles, la meute n'a plus de couple alpha.");
                alphaCouple.getMale().setRank(DominanceRank.β);
                alphaCouple = null;
                return;
            }
            newFemale.setRank(DominanceRank.α);
            alphaCouple = new AlphaCouple(alphaCouple.getMale(), newFemale);
        }
    }

    public static void registerEnclosure(Enclosure enclosure) {
        if(OCCUPIED_LOCATIONS.contains(enclosure.getName())){
            throw new IllegalArgumentException("Une meute ou une colonie occupe déjà cette localisation.");
        }
        OCCUPIED_LOCATIONS.add(enclosure.getName());
    }

    public boolean isInColony() {
        return inColony;
    }

    public void setInColony(boolean inColony) {
        this.inColony = inColony;
    }
}