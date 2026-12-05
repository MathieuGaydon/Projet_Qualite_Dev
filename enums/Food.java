package enums;

import java.util.Locale;

/**
 * Représente les différentes nourritures disponibles et leur valeur nutritive.
 */
public enum Food {
    /** Biscuit de Noël (valeur nutritive : 10). */
    BISCUIT(10),

    /** Chocolat chaud (valeur nutritive : 15). */
    CHOCOLAT_CHAUD(15),

    /** Guimauve (valeur nutritive : 8). */
    GUIMAUVE(8),

    /** Gruau d'avoine (valeur nutritive : 20). */
    GRUAU_D_AVOINE(20),

    /** Sucre d'orge (valeur nutritive : 6). */
    SUCRE_D_ORGE(6),

    /** Bonbon (valeur nutritive : 5). */
    BONBON(5);

    private final int nutritionalValue;

    /**
     * Initialise une nourriture avec sa valeur nutritive.
     *
     * @param nutritionalValue valeur nutritive (bornée à 0 minimum)
     */
    Food(int nutritionalValue) {
        this.nutritionalValue = Math.max(0, nutritionalValue);
    }

    /**
     * Retourne la valeur nutritive de l'aliment.
     *
     * @return valeur nutritive
     */
    public int getNutritionalValue() {
        return nutritionalValue;
    }

    /**
     * Retourne un libellé lisible de l'aliment.
     *
     * @return libellé formaté
     */
    public String getLabel() {
        return name().replace('_', ' ').toLowerCase(Locale.ROOT);
    }
}