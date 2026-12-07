package village;

import buildings.Building;
import characters.Character;
import java.util.List;
import java.util.Scanner;

/**
 * Représente l'unique Père Noël du village, sans caractéristiques propres,
 * guidé par l'utilisateur via un menu pour gérer les bâtiments.
 */
public class SantaClaus {

    /** Instance unique du Père Noël (Singleton). */
    private static SantaClaus instance;

    /**
     * Constructeur privé pour empêcher l'instanciation multiple.
     */
    private SantaClaus() {
    }

    /**
     * Retourne l'instance unique du Père Noël.
     *
     * @return l'unique instance de {@code SantaClaus}
     */
    public static SantaClaus getInstance() {
        if (instance == null) {
            instance = new SantaClaus();
        }
        return instance;
    }

    /**
     * Examine un bâtiment en affichant ses caractéristiques et les personnages présents.
     *
     * @param building bâtiment à examiner
     * @return {@code true} si l'examen a pu être effectué, {@code false} sinon
     */
    public boolean examineBuilding(Building building) {
        if (building == null) {
            return false;
        }
        building.displayFeatures();
        return true;
    }

    /**
     * Demande l'entretien d'un bâtiment lorsque les conditions le permettent.
     *
     * @param building bâtiment à entretenir
     * @return {@code true} si l'entretien a été effectué, {@code false} sinon
     */
    public boolean requestMaintenance(Building building) {
        if (building == null) {
            return false;
        }
        boolean maintained = building.maintain();
        if (maintained) {
            System.out.println("Entretien effectué sur \"" + building.getName()
                    + "\". Propreté actuelle : " + building.getCleanliness().getLabel() + ".");
        } else {
            System.out.println("Entretien impossible pour \"" + building.getName()
                    + "\" (bâtiment impossible à entretenir, non vide ou déjà propre).");
        }
        return maintained;
    }

    /**
     * Transfère un personnage d'un bâtiment source vers un bâtiment destination si possible.
     *
     * @param character   personnage à transférer
     * @param source      bâtiment d'origine
     * @param destination bâtiment d'arrivée
     * @return {@code true} si le transfert a réussi, {@code false} sinon
     */
    public boolean transferCharacter(Character character, Building source, Building destination) {
        if (character == null || source == null || destination == null) {
            return false;
        }
        if (source == destination) {
            return false;
        }
        if (!source.getPresentCharacters().contains(character)) {
            return false;
        }
        if (!destination.canHost(character) || destination.getPresentCharactersAmount() >= destination.getCapacity()) {
            return false;
        }

        boolean hosted = destination.hostCharacter(character);
        if (!hosted) {
            return false;
        }
        source.removeCharacter(character);
        return true;
    }

    /**
     * Ouvre le menu interactif du Père Noël pour l'intervalle de temps courant.
     *
     * @param scanner    scanner utilisé pour lire les choix de l'utilisateur
     * @param buildings  liste des bâtiments du village
     * @param maxActions nombre maximal d'actions autorisées durant cet intervalle
     */
    public void openMenu(Scanner scanner, List<Building> buildings, int maxActions) {
        if (scanner == null || buildings == null || buildings.isEmpty() || maxActions <= 0) {
            return;
        }

        int actionsRemaining = maxActions;
        while (actionsRemaining > 0) {
            System.out.println("2. Demander l'entretien d'un bâtiment");
            System.out.println("3. Transférer un personnage d'un bâtiment à un autre");
            System.out.println("0. Terminer le tour du Père Noël");
            System.out.print("Choix : ");

            int choice = readInt(scanner);
            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1 -> {
                    Building target = chooseBuilding(scanner, buildings, "Quel bâtiment examiner ?");
                    if (examineBuilding(target)) {
                        actionsRemaining--;
                    }
                }
                case 2 -> {
                    Building target = chooseBuilding(scanner, buildings, "Quel bâtiment entretenir ?");
                    if (requestMaintenance(target)) {
                        actionsRemaining--;
                    }
                }
                case 3 -> {
                    Building source = chooseBuilding(scanner, buildings, "Bâtiment de départ :");
                    if (source == null || source.getPresentCharacters().isEmpty()) {
                        System.out.println("Aucun personnage présent dans ce bâtiment.");
                        break;
                    }
                    Character character = chooseCharacter(scanner, source.getPresentCharacters());
                    Building destination = chooseBuilding(scanner, buildings, "Bâtiment d'arrivée :");
                    if (transferCharacter(character, source, destination)) {
                        actionsRemaining--;
                    }
                }
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private Building chooseBuilding(Scanner scanner, List<Building> buildings, String prompt) {
        System.out.println(prompt);
        for (int i = 0; i < buildings.size(); i++) {
            Building b = buildings.get(i);
            System.out.println((i + 1) + ". " + b.getName()
                    + " [" + b.getClass().getSimpleName() + "] ("
                    + b.getPresentCharactersAmount() + "/" + b.getCapacity() + ")");
        }
        System.out.print("Numéro du bâtiment : ");
        int index = readInt(scanner) - 1;
        if (index < 0 || index >= buildings.size()) {
            System.out.println("Sélection invalide.");
            return null;
        }
        return buildings.get(index);
    }

    private Character chooseCharacter(Scanner scanner, List<Character> characters) {
        System.out.println("Choisir un personnage :");
        for (int i = 0; i < characters.size(); i++) {
            Character c = characters.get(i);
            System.out.println((i + 1) + ". " + c.getName()
                    + " (" + c.getClass().getSimpleName() + ")");
        }
        System.out.print("Numéro du personnage : ");
        int index = readInt(scanner) - 1;
        if (index < 0 || index >= characters.size()) {
            System.out.println("Sélection invalide.");
            return null;
        }
        return characters.get(index);
    }

    private int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Entrez un entier valide : ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}