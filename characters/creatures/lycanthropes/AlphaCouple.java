package characters.creatures.lycanthropes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import enums.AgeCategory;
import enums.DominanceRank;
import enums.Gender;

/**
 * Couple alpha d'une meute : un mâle et une femelle
 */
public class AlphaCouple {
    private static final int MAX_LITTER_SIZE = 7;

    private final Lycanthrope male;
    private final Lycanthrope female;
    private final Random random = new Random();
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


    /**
     * Affiche les caractéristiques du couple alpha
     */
    public void displayCoupleCharacteristics(){
        System.out.println("Couple alpha :");
        System.out.println("Mâle alpha :");
        male.displayCharacteristics();
        System.out.println("Femelle alpha :");
        female.displayCharacteristics();
    }

    /**
     * Fait naître une portée de un à sept jeune lycanthropes.
     *
     * @param pack meute dans laquelle naissent les jeunes
     * @param youngRank rang de domination donnée aux jeunes
     * @return la liste des jeunes lycanthropes nés
     */
    public List<Lycanthrope> reproduce(Pack pack, DominanceRank youngRank) {
        List<Lycanthrope> youngs = new ArrayList<>();
        int litterSize = 1 + random.nextInt(MAX_LITTER_SIZE);
        for (int i = 0; i < litterSize; i++) {
            Gender gender = random.nextBoolean() ? Gender.MALE : Gender.FEMALE;
            String name = "Louveteau " + (pack.getMembers().size() + i + 1);
            int strength = 1 + random.nextInt(5);
            int impetuosity = 1 + random.nextInt(5);
            youngs.add(new Lycanthrope(name,gender, 0, 0, false, 0,
                    AgeCategory.YOUNG, youngRank, pack, strength, impetuosity));
        }
        return youngs;
    }

}
