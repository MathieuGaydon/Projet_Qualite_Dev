package buildings;

import characters.Character;
import characters.creatures.Creature;
import characters.creatures.LivingSnowman;
import enums.CleanlinessLevel;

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
                c.rest();
            } else if (c instanceof LivingSnowman snowman) {
                snowman.stayIndoors(1);
            }
        }
    }

    /**
     * Retourne le type de créature actuellement autorisé dans l'enclos.
     *
     * @return classe de créature autorisée ou null
     */
    public Class<? extends Creature> getAllowedCreatureType() {
        return allowedCreatureType;
    }

    @Override
    protected boolean isIndoor() {
        return !isOpen();
    }
}