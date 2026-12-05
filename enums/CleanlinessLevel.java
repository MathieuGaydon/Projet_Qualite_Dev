package enums;

import java.util.Locale;

/**
 * Représente le niveau de propreté d'un bâtiment.
 */
public enum CleanlinessLevel {
    MAUVAIS,
    CORRECT,
    BON;

    /**
     * Dégrade d'un cran le niveau de propreté.
     *
     * @return nouveau niveau de propreté après dégradation
     */
    public CleanlinessLevel deteriorate() {
        return switch (this) {
            case BON -> CORRECT;
            case CORRECT, MAUVAIS -> MAUVAIS;
        };
    }

    /**
     * Améliore d'un cran le niveau de propreté.
     *
     * @return nouveau niveau de propreté après entretien
     */
    public CleanlinessLevel improve() {
        return switch (this) {
            case MAUVAIS -> CORRECT;
            case CORRECT, BON -> BON;
        };
    }

    /**
     * Retourne un libellé lisible du niveau de propreté.
     *
     * @return libellé en minuscules
     */
    public String getLabel() {
        return name().toLowerCase(Locale.ROOT);
    }
}