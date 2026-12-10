package buildings;

import characters.Character;
import enums.CleanlinessLevel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe abstraite représentant un bâtiment du village du Père Noël.
 */
public abstract class Building {
    private final String name;
    private final double surface;
    private final int capacity;
    private CleanlinessLevel cleanliness;
    private final boolean open;
    private final List<Character> presentCharacters = new ArrayList<>();

    /**
     * Initialise un bâtiment avec ses caractéristiques de base.
     *
     * @param name        nom du bâtiment
     * @param surface     superficie en m²
     * @param capacity    capacité maximale d'accueil
     * @param cleanliness niveau initial de propreté
     * @param open        vrai si le bâtiment est ouvert, faux s'il est fermé
     */
    protected Building(
            String name,
            double surface,
            int capacity,
            CleanlinessLevel cleanliness,
            boolean open
    ) {
        this.name = name;
        this.surface = Math.max(0.0, surface);
        this.capacity = Math.max(0, capacity);
        this.cleanliness = cleanliness != null ? cleanliness : CleanlinessLevel.BON;
        this.open = open;
    }

    /**
     * Détermine si le bâtiment peut accueillir le personnage donné.
     *
     * @param character personnage candidat
     * @return vrai si l'accueil est autorisé
     */
    public abstract boolean canHost(Character character);

    /**
     * Exécute automatiquement les activités liées au bâtiment pour les personnages présents.
     */
    public abstract void executeAutomaticActivities();

    /**
     * Accueille un personnage si la capacité le permet et si son type est autorisé.
     *
     * @param character personnage à accueillir
     * @return vrai si l'accueil a réussi, faux sinon
     */
    public boolean hostCharacter(Character character) {
        if (character == null || capacity <= 0 || presentCharacters.size() >= capacity) {
            return false;
        }
        if (presentCharacters.contains(character) || !canHost(character)) {
            return false;
        }
        presentCharacters.add(character);
        return true;
    }

    /**
     * Retire un personnage du bâtiment.
     *
     * @param character personnage à retirer
     * @return vrai si le personnage était présent et a été retiré
     */
    public boolean removeCharacter(Character character) {
        return presentCharacters.remove(character);
    }

    /**
     * Indique si le bâtiment peut être entretenu (vide et non propre).
     *
     * @return vrai si l'entretien est possible
     */
    public boolean canMaintain() {
        return cleanliness != CleanlinessLevel.BON && presentCharacters.isEmpty();
    }

    /**
     * Améliore le niveau de propreté du bâtiment si l'entretien est possible.
     *
     * @return vrai si l'entretien a été effectué
     */
    public boolean maintain() {
        if (!canMaintain()) {
            return false;
        }
        cleanliness = cleanliness.improve();
        return true;
    }

    /**
     * Affiche les caractéristiques du bâtiment ainsi que celles des personnages présents.
     */
    public void displayFeatures() {
        System.out.println("Bâtiment : " + name + " [" + getClass().getSimpleName() + "]");
        System.out.println("Superficie : " + surface + " m²");
        System.out.println("Capacité d'accueil : " + presentCharacters.size() + "/" + capacity);
        System.out.println("Propreté : " + cleanliness);
        System.out.println("Nombre de personnages présents : " + presentCharacters.size());
        for (Character c : presentCharacters) {
            System.out.println("  - " + c.getName()
                    + " [" + c.getClass().getSimpleName() + "]"
                    + ", sexe=" + c.getGender()
                    + ", âge=" + c.getAge()
                    + ", faim=" + c.getHunger()
                    + ", auRepos=" + (c.isAtRest() ? "oui" : "non")
                    + ", magie=" + c.getMagic());
        }
    }

    /**
     * Retourne le nom du bâtiment.
     *
     * @return nom du bâtiment
     */
    public String getName() {
        return name;
    }

    /**
     * Retourne la superficie du bâtiment.
     *
     * @return superficie en m²
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Retourne la capacité d'accueil du bâtiment.
     *
     * @return capacité maximale
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Retourne le niveau de propreté actuel.
     *
     * @return niveau de propreté
     */
    public CleanlinessLevel getCleanliness() {
        return cleanliness;
    }

    /**
     * Met à jour le niveau de propreté du bâtiment.
     *
     * @param cleanliness nouveau niveau de propreté
     */
    public void setCleanliness(CleanlinessLevel cleanliness) {
        if (cleanliness != null) {
            this.cleanliness = cleanliness;
        }
    }

    /**
     * Indique si le bâtiment est ouvert.
     *
     * @return vrai s'il est ouvert, faux s'il est fermé
     */
    public boolean isOpen() {
        return open;
    }

    /**
     * Retourne le nombre de personnages actuellement présents.
     *
     * @return nombre de personnages présents
     */
    public int getPresentCharactersAmount() {
        return presentCharacters.size();
    }

    /**
     * Retourne une vue non modifiable des personnages présents.
     *
     * @return liste non modifiable des personnages présents
     */
    public List<Character> getPresentCharacters() {
        return Collections.unmodifiableList(presentCharacters);
    }

    protected boolean isIndoor() {
        return true;
    }
}