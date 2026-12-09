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
            checkAndFoundPack(this);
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
     * @param enclosure enclos de la nouvelle meute
     * @return la nouvelle meute créée ou null si des conditions ne sont pas remplies
     */
    public Pack checkAndFoundPack(Enclosure enclosure) {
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

        List<Lycanthrope> lycanthropes = new ArrayList<>();
        lycanthropes.addAll(loneMales);
        lycanthropes.addAll(loneFemales);

        Pack newPack = new Pack(enclosure, new ArrayList<>());
        for (Lycanthrope member : lycanthropes) {
            newPack.addMember(member);
            member.setPack(newPack);
        }
        newPack.formAlphaCouple();
        newPack.createNewHierarchy(lycanthropes);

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