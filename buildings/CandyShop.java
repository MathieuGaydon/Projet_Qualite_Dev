package buildings;

import characters.Character;
import characters.creatures.LivingSnowman;
import enums.CleanlinessLevel;
import enums.Food;

/**
 * Confiserie : permet aux personnages présents de se restaurer,
 * avec prélèvement optionnel dans une réserve liée.
 */
public class CandyShop extends Building {
    private Food defaultFood;
    private Storage linkedStorage;

    /**
     * Initialise une confiserie avec une nourriture proposée par défaut.
     *
     * @param name        nom de la confiserie
     * @param surface     superficie en m²
     * @param capacity    capacité d'accueil
     * @param cleanliness niveau initial de propreté
     * @param open        vrai si ouverte, faux si fermée
     * @param defaultFood nourriture servie par défaut
     */
    public CandyShop(
            String name,
            double surface,
            int capacity,
            CleanlinessLevel cleanliness,
            boolean open,
            Food defaultFood
    ) {
        super(name, surface, capacity, cleanliness, open);
        this.defaultFood = defaultFood != null ? defaultFood : Food.BISCUIT;
    }

    /**
     * Initialise une confiserie reliée à une réserve de nourriture.
     *
     * @param name          nom de la confiserie
     * @param surface       superficie en m²
     * @param capacity      capacité d'accueil
     * @param cleanliness   niveau initial de propreté
     * @param open          vrai si ouverte, faux si fermée
     * @param defaultFood   nourriture servie par défaut
     * @param linkedStorage réserve où prélever la nourriture
     */
    public CandyShop(
            String name,
            double surface,
            int capacity,
            CleanlinessLevel cleanliness,
            boolean open,
            Food defaultFood,
            Storage linkedStorage
    ) {
        this(name, surface, capacity, cleanliness, open, defaultFood);
        this.linkedStorage = linkedStorage;
    }

    @Override
    public boolean canHost(Character character) {
        return character != null;
    }

    @Override
    public void executeAutomaticActivities() {
        for (Character c : getPresentCharacters()) {
            if (!isOpen() && c instanceof LivingSnowman snowman) {
                snowman.stayIndoors(1);
            }
            if (!c.isAtRest() && c.getHunger() > 0 && defaultFood != null) {
                if (linkedStorage != null) {
                    int taken = linkedStorage.removeFood(defaultFood, 1);
                    if (taken == 0) {
                        System.out.println(getName() + " : plus de " + defaultFood + " en réserve pour " + c.getName() + ".");
                        continue;
                    }
                }
                c.restore(defaultFood);
            }
        }
    }

    /**
     * Retourne la nourriture servie par défaut.
     *
     * @return nourriture par défaut
     */
    public Food getDefaultFood() {
        return defaultFood;
    }

    /**
     * Définit la nourriture servie par défaut.
     *
     * @param defaultFood nouvelle nourriture par défaut
     */
    public void setDefaultFood(Food defaultFood) {
        if (defaultFood != null) {
            this.defaultFood = defaultFood;
        }
    }

    /**
     * Associe une réserve de nourriture à la confiserie.
     *
     * @param linkedStorage réserve liée
     */
    public void setLinkedStorage(Storage linkedStorage) {
        this.linkedStorage = linkedStorage;
    }
}