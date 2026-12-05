package buildings;

import characters.Character;
import characters.creatures.LivingSnowman;
import characters.humanoids.PostalElf;
import characters.interfaces.Workable;
import enums.CleanlinessLevel;

/**
 * Bureau de poste : lieu de travail des elfes postiers, interdit aux créatures.
 */
public class PostOffice extends Building {

    /**
     * Initialise un bureau de poste.
     *
     * @param name        nom du bureau de poste
     * @param surface     superficie en m²
     * @param capacity    capacité d'accueil
     * @param cleanliness niveau initial de propreté
     * @param open        vrai si ouvert, faux si fermé
     */
    public PostOffice(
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
        return character instanceof PostalElf;
    }

    @Override
    public void executeAutomaticActivities() {
        for (Character c : getPresentCharacters()) {
            if (isOpen()) {
                if (!c.isAtRest() && c instanceof Workable workable) {
                    workable.work();
                }
            } else if (c instanceof LivingSnowman snowman) {
                snowman.stayIndoors(1);
            }
        }
    }
}