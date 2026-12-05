package buildings;

import characters.Character;
import characters.creatures.LivingSnowman;
import characters.humanoids.Humanoid;
import characters.interfaces.Entertainable;
import enums.CleanlinessLevel;

/**
 * Boutique de jouets : lieu de divertissement pour les humanoïdes,
 * interdit aux créatures.
 */
public class ToyShop extends Building {

    /**
     * Initialise une boutique de jouets.
     *
     * @param name        nom de la boutique
     * @param surface     superficie en m²
     * @param capacity    capacité d'accueil
     * @param cleanliness niveau initial de propreté
     * @param open        vrai si la boutique de jouets est ouverte, faux si fermée
     */
    public ToyShop(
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
        return character instanceof Humanoid;
    }

    @Override
    public void executeAutomaticActivities() {
        for (Character c : getPresentCharacters()) {
            if (isOpen()) {
                if (!c.isAtRest() && c instanceof Entertainable entertainable) {
                    entertainable.entertain();
                }
            } else if (c instanceof LivingSnowman snowman) {
                snowman.stayIndoors(1);
            }
        }
    }
}