package buildings;

import characters.Character;
import enums.CleanlinessLevel;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Tour de l'horloge : bâtiment unique n'accueillant pas de personnage,
 * comptabilisant la magie totale du village et indiquant l'heure.
 */
public class ClockTower extends Building {
    private int totalVillageMagic;
    private String displayTime;

    /**
     * Initialise la tour de l'horloge avec l'heure courante.
     *
     * @param name        nom du bâtiment
     * @param surface     superficie en m²
     * @param cleanliness niveau initial de propreté
     */
    public ClockTower(String name, double surface, CleanlinessLevel cleanliness) {
        super(name, surface, 0, cleanliness, false);
        this.displayTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    @Override
    public boolean canHost(Character character) {
        return false;
    }

    @Override
    public void executeAutomaticActivities() {
        // L'heure et la magie totale sont mises à jour via updateTime(...) et calculateTotalMagic(...)
    }

    /**
     * Met à jour l'heure affichée par la tour de l'horloge.
     *
     * @param newTime nouvelle heure formatée
     */
    public void updateTime(String newTime) {
        if (newTime != null && !newTime.isBlank()) {
            this.displayTime = newTime;
        }
    }

    /**
     * Retourne l'heure affichée par la tour.
     *
     * @return heure affichée
     */
    public String giveTime() {
        return displayTime;
    }

    /**
     * Calcule la magie totale du village à partir de la magie effective de chaque personnage.
     *
     * @param villageCharacters liste des personnages du village
     * @return magie totale calculée
     */
    public int calculateTotalMagic(List<Character> villageCharacters) {
        int total = 0;
        if (villageCharacters != null) {
            for (Character c : villageCharacters) {
                if (c != null) {
                    total += c.getEffectiveMagic();
                }
            }
        }
        this.totalVillageMagic = total;
        return total;
    }

    /**
     * Retourne la dernière magie totale calculée pour le village.
     *
     * @return magie totale du village
     */
    public int getTotalVillageMagic() {
        return totalVillageMagic;
    }
}