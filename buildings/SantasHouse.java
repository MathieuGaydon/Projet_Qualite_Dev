package buildings;

import characters.Character;
import enums.CleanlinessLevel;

/**
 * Maison du Père Noël : bâtiment unique n'accueillant pas de personnage.
 */
public class SantasHouse extends Building {

    /**
     * Initialise la maison du Père Noël.
     *
     * @param name        nom du bâtiment
     * @param surface     superficie en m²
     * @param cleanliness niveau initial de propreté
     */
    public SantasHouse(String name, double surface, CleanlinessLevel cleanliness) {
        super(name, surface, 0, cleanliness, false);
    }

    @Override
    public boolean canHost(Character character) {
        return false;
    }

    @Override
    public void executeAutomaticActivities() {
        // Aucun personnage accueilli dans la maison du Père Noël
    }
}