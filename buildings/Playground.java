package buildings;

import characters.Character;
import characters.creatures.Creature;
import characters.creatures.LivingSnowman;
import characters.interfaces.Entertainable;
import characters.interfaces.FantasticalBeing;
import enums.CleanlinessLevel;

/**
 * Aire de jeux : lieu de divertissement ouvert, permettant de se comporter
 * librement en créature fantastique et nécessitant un entretien fréquent.
 */
public class Playground extends Building {

    /**
     * Initialise une aire de jeux ouverte.
     *
     * @param name        nom de l'aire de jeux
     * @param surface     superficie en m²
     * @param capacity    capacité d'accueil
     * @param cleanliness niveau initial de propreté
     */
    public Playground(
            String name,
            double surface,
            int capacity,
            CleanlinessLevel cleanliness
    ) {
        super(name, surface, capacity, cleanliness, true);
    }

    @Override
    public boolean canHost(Character character) {
        return character instanceof FantasticalBeing;
    }

    @Override
    public boolean canMaintain() {
        return getCleanliness() != CleanlinessLevel.BON && getPresentCharactersAmount() == 0;
    }

    @Override
    public void executeAutomaticActivities() {
        for (Character c : getPresentCharacters()) {
            if (c instanceof LivingSnowman snowman) {
                snowman.resetIndoorTime();
            }
            if (c.isAtRest()) {
                continue;
            }
            if (c instanceof Entertainable entertainable) {
                entertainable.entertain();
            }
            if (c instanceof FantasticalBeing fantasticalBeing) {
                fantasticalBeing.actLikeFantasticalBeing();
            }
            if (c instanceof Creature creature) {
                creature.actLikeCreature();
            }
        }
        updateCleanlinessAfterUse();
    }

    /**
     * Dégrade d'un cran la propreté de l'aire de jeux si des personnages sont présents.
     */
    private void updateCleanlinessAfterUse() {
        if (getPresentCharactersAmount() == 0) {
            return;
        }
        setCleanliness(getCleanliness().deteriorate());
    }

    @Override
    protected boolean isIndoor() {
        return false;
    }
}