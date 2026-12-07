package buildings;

import characters.Character;
import characters.creatures.Creature;
import characters.creatures.LivingSnowman;
import characters.creatures.lycanthropes.Lycanthrope;
import characters.creatures.lycanthropes.Pack;
import enums.CleanlinessLevel;
import enums.DominanceRank;
import enums.Gender;

import java.util.ArrayList;
import java.util.List;

/**
 * Enclos : accueille un seul type de créature à la fois et permet le repos.
 */
public class Enclosure extends Building {
    private Class<? extends Creature> allowedCreatureType;

    /**
     * Initialise un enclos.
     *
     * @param name        nom de l'enclos
     * @param surface     superficie en m²
     * @param capacity    capacité d'accueil
     * @param cleanliness niveau initial de propreté
     * @param open        vrai si ouvert, faux si fermé
     */
    public Enclosure(
            String name,
            double surface,
            int capacity,
            CleanlinessLevel cleanliness,
            boolean open
    ) {
        super(name, surface, capacity, cleanliness, open);
    }

    @Override
    public boolean canHost(Character character) {
        if (!(character instanceof Creature)) {
            return false;
        }
        if (getPresentCharactersAmount() == 0 || allowedCreatureType == null) {
            return true;
        }
        return allowedCreatureType.isInstance(character);
    }

    @Override
    public boolean hostCharacter(Character character) {
        if (!(character instanceof Creature)) {
            return false;
        }
        if (getPresentCharactersAmount() == 0) {
            this.allowedCreatureType = character.getClass().asSubclass(Creature.class);
        }
        boolean added = super.hostCharacter(character);
        if (!added && getPresentCharactersAmount() == 0) {
            this.allowedCreatureType = null;
        }
        // Tentative de création d'une meute en cas d'arrivée d'un Lycanthrope
        if (added && character instanceof Lycanthrope) {
            checkAndFoundPack("Meute de " + getName());
        }
        return added;
    }

    @Override
    public boolean removeCharacter(Character character) {
        boolean removed = super.removeCharacter(character);
        if (removed && getPresentCharactersAmount() == 0) {
            this.allowedCreatureType = null;
        }
        return removed;
    }

    @Override
    public void executeAutomaticActivities() {
        for (Character c : getPresentCharacters()) {
            if (isOpen()) {
                if (!c.isAtRest()) {
                    c.toggleRest();
                }
            } else if (c instanceof LivingSnowman snowman) {
                snowman.stayIndoors(1);
            }
        }
    }

    /**
     * Créer une nouvelle meute dans l'enclos, si une n'est pas déjà existante,
     * qu'il n'y a pas d'autres personnages que des Lycanthropes
     * et qu'au moins un mâle et une femelle solitaires s'y trouvent.
     * Tous les lycanthropes solitaires présents la rejoigne.
     *
     * @param packName nom de la nouvelle meute
     * @return la nouvelle meute créée ou null si des conditions ne sont pas remplies
     */
    public Pack checkAndFoundPack(String packName) {
        if(getPresentCharacters() == null) {
            return null;
        }
        List<Lycanthrope> loneMales = new ArrayList<>();
        List<Lycanthrope> loneFemales = new ArrayList<>();
        // On regarde tous les personnages présents dans l'enclos
        for (Character c : getPresentCharacters()) {
            // Si c'est un lycanthrope
            if (c instanceof  Lycanthrope lycanthrope) {
                // Si il n'est pas solitaire, on retourne null
                if (!lycanthrope.isAlone()) {
                    return null;
                } else {
                    // Le lycanthrope est solitaire, on l'ajoute dans la liste correspondant à son genre
                    if (lycanthrope.getGender() == Gender.MALE) {
                        loneMales.add(lycanthrope);
                    } else if (lycanthrope.getGender() == Gender.FEMALE){
                        loneFemales.add(lycanthrope);
                    }
                }
            }
        }

        if (loneMales.isEmpty() || loneFemales.isEmpty()){
            return null;
        }

        //On cherche le male et la femelle les plus forts
        Lycanthrope alphaMale = loneMales.get(0);
        for (Lycanthrope male : loneMales) {
            if (male.getStrength() > alphaMale.getStrength()) {
                alphaMale = male;
            }
        }
        Lycanthrope alphaFemale = loneFemales.get(0);
        for (Lycanthrope female : loneFemales) {
            if (female.getStrength() > alphaFemale.getStrength()) {
                alphaFemale = female;
            }
        }
        // Une fois trouvés on leur donne le rang alpha
        alphaMale.setRank(DominanceRank.α);
        alphaFemale.setRank(DominanceRank.α);

        // On créer la nouvelle meute avec ces deux lycanthropes ajoutés d'office
        Pack newPack = new Pack(packName, new ArrayList<>());
        newPack.addMember(alphaMale);
        newPack.addMember(alphaFemale);

        // Ajout des autres lycanthropes à la meute, on descend d'un rang à chaque itération si on arrive à omega on l'assigne une fois puis on assigne uniquement des psi
        DominanceRank nextRank = DominanceRank.β;
        boolean omegaAssigned = false;
        for (Character c : getPresentCharacters()) {
            if (c instanceof  Lycanthrope lycanthrope && lycanthrope != alphaMale && lycanthrope != alphaFemale) {
                if (nextRank == DominanceRank.ω && omegaAssigned) {
                    return null;
                } else {
                    lycanthrope.setRank(DominanceRank.ψ);
                    if (nextRank == DominanceRank.ω) {
                        omegaAssigned = true;
                    } else {
                        nextRank = nextRank.getLowerRank();
                    }
                }
                newPack.addMember(lycanthrope);
            }
        }
        return newPack;
    }

    /**
     * Retourne le type de créature actuellement autorisé dans l'enclos.
     *
     * @return classe de créature autorisée ou null
     */
    public Class<? extends Creature> getAllowedCreatureType() {
        return allowedCreatureType;
    }
}