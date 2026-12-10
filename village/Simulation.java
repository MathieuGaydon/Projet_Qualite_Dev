package village;

import buildings.CandyStore;
import buildings.ClockTower;
import buildings.DormitoryChalet;
import buildings.Enclosure;
import buildings.MagicSchool;
import buildings.Playground;
import buildings.PostOffice;
import buildings.SantaHouse;
import buildings.Storage;
import buildings.ToyShop;
import buildings.Workshop;
import characters.creatures.LivingSnowman;
import characters.creatures.Lycanthrope;
import characters.creatures.NorthernSpirit;
import characters.creatures.Reindeer;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;
import characters.humanoids.PostalElf;
import characters.humanoids.VisitorChild;
import enums.CleanlinessLevel;
import enums.Food;
import enums.Gender;
import java.util.Scanner;
import village.Village.SimulationStatus;

/**
 * Point d'entrée principal configurant et exécutant la simulation
 * du village du Père Noël.
 */
public class Simulation {

    /**
     * Construit un village pré-rempli avec les bâtiments et personnages du scénario.
     *
     * @return village prêt pour la simulation
     */
    public static Village createDefaultVillage() {
        Village village = new Village(5000.0, 120);
        village.setMagicThresholds(260, 35);

        Storage mainStorage = new Storage("Réserve Centrale", 120.0, CleanlinessLevel.BON, 50);
        mainStorage.addFood(Food.BISCUIT, 20);
        mainStorage.addFood(Food.CHOCOLAT_CHAUD, 15);

        Workshop workshop = new Workshop("Atelier des Lutins", 250.0, 15, CleanlinessLevel.BON, true);
        PostOffice postOffice = new PostOffice("Bureau de Poste", 150.0, 10, CleanlinessLevel.BON, true);
        CandyStore candyStore = new CandyStore("Confiserie Sucrée", 120.0, 12, CleanlinessLevel.BON, true, Food.BISCUIT, mainStorage);
        DormitoryChalet chalet = new DormitoryChalet("Chalet Dortoir", 180.0, 10, CleanlinessLevel.BON, true, null);
        Enclosure enclosure = new Enclosure("Enclos des Rennes", 400.0, 10, CleanlinessLevel.BON, true);
        MagicSchool magicSchool = new MagicSchool("École de Magie", 220.0, 12, CleanlinessLevel.BON, true);
        Playground playground = new Playground("Aire de Jeux", 300.0, 20, CleanlinessLevel.BON);
        ToyShop toyShop = new ToyShop("Boutique de Jouets", 160.0, 10, CleanlinessLevel.BON, true);
        SantaHouse santaHouse = new SantaHouse("Maison du Père Noël", 200.0, CleanlinessLevel.BON);
        ClockTower clockTower = new ClockTower("Tour de l'Horloge", 80.0, CleanlinessLevel.BON);

        village.addBuilding(mainStorage);
        village.addBuilding(workshop);
        village.addBuilding(postOffice);
        village.addBuilding(candyStore);
        village.addBuilding(chalet);
        village.addBuilding(enclosure);
        village.addBuilding(magicSchool);
        village.addBuilding(playground);
        village.addBuilding(toyShop);
        village.addBuilding(santaHouse);
        village.addBuilding(clockTower);

        Elf bernard = new Elf("Bernard", Gender.MASCULIN, 145, 12, false, 10, true);
        ChristmasFairy lumina = new ChristmasFairy("Lumina", Gender.FEMININ, 210, 8, false, 12);
        PostalElf flocon = new PostalElf("Flocon", Gender.AUTRE, 88, 10, false, 8);
        VisitorChild leo = new VisitorChild("Léo", Gender.MASCULIN, 9, 14, false, 6); // magie effective : 12
        Reindeer rudolph = new Reindeer("Rudolph", Gender.MASCULIN, 6, 12, false, 10);
        NorthernSpirit boreas = new NorthernSpirit("Boréas", Gender.AUTRE, 500, 5, false, 15);
        Lycanthrope fenrir = new Lycanthrope("Fenrir", Gender.MASCULIN, 42, 22, false, 8);
        LivingSnowman glacon = new LivingSnowman("Glaçon", Gender.AUTRE, 3, 2, false, 8, 3);

        workshop.hostCharacter(bernard);
        workshop.hostCharacter(lumina);
        postOffice.hostCharacter(flocon);
        toyShop.hostCharacter(leo);
        enclosure.hostCharacter(rudolph);
        magicSchool.hostCharacter(boreas);
        playground.hostCharacter(fenrir);
        playground.hostCharacter(glacon);

        return village;
    }

    /**
     * Lance la simulation du village sur plusieurs intervalles de temps.
     *
     * @param args arguments optionnels en ligne de commande
     */
    public static void main(String[] args) {
        Village village = createDefaultVillage();
        int maxSteps = 10;
        int maxSantaActionsPerStep = 2;

        System.out.println("=== Démarrage de la simulation du village du Père Noël ===");
        SimulationStatus finalStatus = SimulationStatus.IN_PROGRESS;

        try (Scanner scanner = new Scanner(System.in)) {
            for (int step = 1; step <= maxSteps; step++) {
                finalStatus = village.simulateStep(step, scanner, maxSantaActionsPerStep);
                if (finalStatus != SimulationStatus.IN_PROGRESS) {
                    break;
                }
            }
        }

        if (finalStatus == SimulationStatus.IN_PROGRESS) {
            System.out.println("\nFin des " + maxSteps + " intervalles sans atteindre un seuil décisif (magie finale : "
                    + village.computeTotalMagic() + ").");
        }
    }
}