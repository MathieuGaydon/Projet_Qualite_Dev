package buildings;

import characters.Character;
import characters.creatures.LivingSnowman;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;
import characters.interfaces.Workable;
import enums.CleanlinessLevel;

/**
 * Atelier de fabrication : lieu de travail des lutins et fées de Noël,
 * interdit aux créatures.
 */
public class Workshop extends Building {

    /**
     * Initialise un atelier de fabrication.
     *
     * @param name        nom de l'atelier
     * @param surface     superficie en m²
     * @param capacity    capacité d'accueil
     * @param cleanliness niveau initial de propreté
     * @param open        vrai si ouvert, faux si fermé
     */
    public Workshop(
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
        return character instanceof Elf || character instanceof ChristmasFairy;
    }

    @Override
    public void executeAutomaticActivities() {
        for (Character c : getPresentCharacters()) {
            if (isOpen() && !c.isAtRest() && c instanceof Workable workable) {
                workable.work();
            }
            if (c instanceof LivingSnowman snowman && isIndoor()) {
                snowman.stayIndoors(1);
            }
        }
    }
}