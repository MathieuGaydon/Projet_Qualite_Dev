package buildings;

import characters.Character;
import characters.creatures.Creature;
import characters.creatures.LivingSnowman;
import characters.interfaces.FantasticalBeing;
import enums.CleanlinessLevel;

/**
 * École de magie : lieu permettant aux êtres fantastiques de se comporter librement.
 */
public class MagicSchool extends Building {

    /**
     * Initialise une école de magie.
     *
     * @param name        nom de l'école
     * @param surface     superficie en m²
     * @param capacity    capacité d'accueil
     * @param cleanliness niveau initial de propreté
     * @param open        vrai si l'école de magie est ouverte, faux si fermée
     */
    public MagicSchool(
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
        return character instanceof FantasticalBeing;
    }

    @Override
    public void executeAutomaticActivities() {
        for (Character c : getPresentCharacters()) {
            if (isOpen() && !c.isAtRest()) {
                if (c instanceof FantasticalBeing fantasticalBeing) {
                    fantasticalBeing.actLikeFantasticalBeing();
                }
                if (c instanceof Creature creature) {
                    creature.actLikeCreature();
                }
            }
            if (c instanceof LivingSnowman snowman && isIndoor()) {
                snowman.stayIndoors(1);
            }
        }
    }
}