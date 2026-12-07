package characters.creatures.lycanthropes;

/**
 * Couple alpha d'une meute : un mâle et une femelle
 */
public class AlphaCouple {
    private final Lycanthrope male;
    private final Lycanthrope female;

    /**
     * Initialise un couple alpha.
     *
     * @param male mâle alpha
     * @param female femelle alpha
     */
    public AlphaCouple(Lycanthrope male, Lycanthrope female) {
        this.male = male;
        this.female = female;
    }

    /**
     * Retourne le mâle alpha.
     *
     * @return mâle alpha
     */
    public Lycanthrope getMale() {
        return male;
    }

    /**
     * Retourne la femelle alpha.
     *
     * @return femelle alpha
     */
    public Lycanthrope getFemale() {
        return female;
    }
}
