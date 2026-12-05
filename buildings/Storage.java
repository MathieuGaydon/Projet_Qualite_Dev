package buildings;

import characters.Character;
import enums.CleanlinessLevel;
import enums.Food;

import java.util.EnumMap;
import java.util.Map;

/**
 * Réserve : bâtiment sans accueil de personnage ni entretien,
 * stockant différentes sortes de nourriture en quantité limitée.
 */
public class Storage extends Building {
    private final int maxStorageCapacityPerFood;
    private final Map<Food, Integer> stocks = new EnumMap<>(Food.class);

    /**
     * Initialise une réserve avec une capacité maximale par type de nourriture.
     *
     * @param name                   nom de la réserve
     * @param surface                superficie en m²
     * @param cleanliness            niveau initial de propreté
     * @param maxStorageCapacityPerFood quantité maximale stockable par aliment
     */
    public Storage(
            String name,
            double surface,
            CleanlinessLevel cleanliness,
            int maxStorageCapacityPerFood
    ) {
        super(name, surface, 0, cleanliness, false);
        this.maxStorageCapacityPerFood = Math.max(0, maxStorageCapacityPerFood);
        for (Food type : Food.values()) {
            stocks.put(type, 0);
        }
    }

    @Override
    public boolean canHost(Character character) {
        return false;
    }

    @Override
    public boolean canMaintain() {
        return false;
    }

    @Override
    public void executeAutomaticActivities() {
        // Aucun personnage présent dans la réserve
    }

    /**
     * Ajoute une quantité donnée d'un aliment dans la limite de la capacité maximale.
     *
     * @param type   type de nourriture
     * @param amount quantité à ajouter
     * @return quantité effectivement ajoutée
     */
    public int addFood(Food type, int amount) {
        if (type == null || amount <= 0) {
            return 0;
        }
        int actual = stocks.getOrDefault(type, 0);
        int availableSpace = Math.max(0, maxStorageCapacityPerFood - actual);
        int added = Math.min(availableSpace, amount);
        stocks.put(type, actual + added);
        return added;
    }

    /**
     * Retire une quantité donnée d'un aliment du stock disponible.
     *
     * @param type   type de nourriture
     * @param amount quantité à retirer
     * @return quantité effectivement retirée
     */
    public int removeFood(Food type, int amount) {
        if (type == null || amount <= 0) {
            return 0;
        }
        int actual = stocks.getOrDefault(type, 0);
        int removed = Math.min(actual, amount);
        stocks.put(type, actual - removed);
        return removed;
    }

    /**
     * Retourne la quantité disponible d'un aliment.
     *
     * @param type type de nourriture
     * @return quantité en stock
     */
    public int getAmount(Food type) {
        if (type == null) {
            return 0;
        }
        return stocks.getOrDefault(type, 0);
    }

    /**
     * Retourne la capacité maximale par type de nourriture.
     *
     * @return capacité maximale par aliment
     */
    public int getMaxStorageCapacityPerFood() {
        return maxStorageCapacityPerFood;
    }
}