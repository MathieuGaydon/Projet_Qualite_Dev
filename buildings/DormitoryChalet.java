package buildings;

import characters.Character;
import characters.humanoids.Humanoid;
import enums.CleanlinessLevel;
import enums.Gender;

/**
 * Chalet dortoir : non mixte, permettant aux humanoïdes de se reposer.
 */
public class DormitoryChalet extends Building {
    private Gender allowedGender;

    /**
     * Initialise un chalet dortoir.
     *
     * @param name          nom du chalet
     * @param surface       superficie en m²
     * @param capacity      capacité d'accueil
     * @param cleanliness   niveau initial de propreté
     * @param open          vrai si ouvert, faux si fermé
     * @param allowedGender sexe autorisé (ou null pour s'adapter au premier occupant)
     */
    public DormitoryChalet(
            String name,
            double surface,
            int capacity,
            CleanlinessLevel cleanliness,
            boolean open,
            Gender allowedGender
    ) {
        super(name, surface, capacity, cleanliness, open);
        this.allowedGender = allowedGender;
    }

    @Override
    public boolean canHost(Character character) {
        if (!(character instanceof Humanoid)) {
            return false;
        }
        if (allowedGender == null) {
            return getPresentCharactersAmount() == 0;
        }
        return character.getGender() == allowedGender;
    }

    @Override
    public boolean hostCharacter(Character character) {
        if (allowedGender == null && character instanceof Humanoid && getPresentCharactersAmount() == 0) {
            this.allowedGender = character.getGender();
        }
        return super.hostCharacter(character);
    }

    @Override
    public void executeAutomaticActivities() {
        for (Character c : getPresentCharacters()) {
            if (!c.isAtRest()) {
                c.toggleRest();
            }
        }
    }

    /**
     * Retourne le sexe autorisé dans le chalet.
     *
     * @return sexe autorisé ou null
     */
    public Gender getAllowedGender() {
        return allowedGender;
    }
}