package village;

import buildings.*;
import characters.Character;
import characters.creatures.*;
import characters.creatures.lycanthropes.Lycanthrope;
import characters.humanoids.*;
import enums.CleanlinessLevel;
import enums.Food;
import enums.Gender;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

/**
 * Représente le village du Père Noël, ses bâtiments, son Père Noël unique
 * et la gestion de la simulation temporelle.
 */
public class Village {

    /**
     * État de la simulation à l'issue d'un intervalle de temps.
     */
    public enum SimulationStatus {
        /** Simulation toujours en cours. */
        IN_PROGRESS,
        /** Victoire : la magie totale permet de lancer la tournée du Père Noël. */
        VICTORY,
        /** Défaite : la magie totale est devenue trop faible. */
        DEFEAT
    }

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private final SantaClaus santaClaus;
    private final double maxSurface;
    private final int maxCapacity;
    private final List<Building> buildings = new ArrayList<>();
    private final Set<Character> noisyCharacters = new HashSet<>();
    private final Random random = new Random();
    private LocalTime currentTime = LocalTime.of(8, 0);
    private int victoryMagicThreshold = 200;
    private int defeatMagicThreshold = 40;

    /**
     * Initialise le village du Père Noël avec une superficie et une capacité maximales.
     *
     * @param maxSurface  superficie maximale autorisée pour le village (en m²)
     * @param maxCapacity capacité d'accueil maximale cumulée du village
     */
    public Village(double maxSurface, int maxCapacity) {
        this.santaClaus = SantaClaus.getInstance();
        this.maxSurface = Math.max(0.0, maxSurface);
        this.maxCapacity = Math.max(0, maxCapacity);
    }

    /**
     * Définit les seuils de magie de Noël pour la victoire et la défaite.
     *
     * @param victoryMagicThreshold seuil minimum déclenchant la tournée du Père Noël
     * @param defeatMagicThreshold  seuil en dessous duquel la partie est perdue
     */
    public void setMagicThresholds(int victoryMagicThreshold, int defeatMagicThreshold) {
        if (victoryMagicThreshold > defeatMagicThreshold) {
            this.victoryMagicThreshold = victoryMagicThreshold;
            this.defeatMagicThreshold = defeatMagicThreshold;
        }
    }

    /**
     * Ajoute un bâtiment au village si la superficie maximale et la capacité maximale le permettent.
     *
     * @param building bâtiment à ajouter
     * @return {@code true} si le bâtiment a été ajouté, {@code false} sinon
     */
    public boolean addBuilding(Building building) {
        if (building == null || buildings.contains(building)) {
            return false;
        }
        if (getCurrentSurface() + building.getSurface() > maxSurface) {
            return false;
        }
        if (getCurrentCapacity() + building.getCapacity() > maxCapacity) {
            return false;
        }
        return buildings.add(building);
    }

    /**
     * Calcule la superficie totale occupée par les bâtiments actuels.
     *
     * @return superficie actuelle en m²
     */
    public double getCurrentSurface() {
        double total = 0.0;
        for (Building b : buildings) {
            total += b.getSurface();
        }
        return total;
    }

    /**
     * Calcule la capacité d'accueil totale des bâtiments actuels.
     *
     * @return capacité totale du village
     */
    public int getCurrentCapacity() {
        int total = 0;
        for (Building b : buildings) {
            total += b.getCapacity();
        }
        return total;
    }

    /**
     * Retourne la liste de tous les personnages présents dans les bâtiments du village.
     *
     * @return liste des personnages du village
     */
    public List<Character> getAllCharacters() {
        List<Character> all = new ArrayList<>();
        for (Building b : buildings) {
            all.addAll(b.getPresentCharacters());
        }
        return all;
    }

    /**
     * Affiche le nombre total de personnages présents au village.
     */
    public void displayTotalCharactersCount() {
        System.out.println("Nombre total de personnages dans le village : " + getAllCharacters().size());
    }

    /**
     * Affiche les personnages de tous les bâtiments du village.
     */
    public void displayAllCharactersByBuilding() {
        System.out.println("=== Personnages par bâtiment ===");
        for (Building b : buildings) {
            System.out.println("- " + b.getName() + " (" + b.getPresentCharactersAmount() + "/" + b.getCapacity() + ") :");
            if (b.getPresentCharacters().isEmpty()) {
                System.out.println("    (aucun personnage)");
            } else {
                for (Character c : b.getPresentCharacters()) {
                    System.out.println("    * " + c.getName()
                            + " [" + c.getClass().getSimpleName() + "]"
                            + " | faim=" + c.getHunger()
                            + " | repos=" + c.isAtRest()
                            + " | magieEffective=" + c.getEffectiveMagic());
                }
            }
        }
    }

    /**
     * Calcule et retourne la magie totale du village (en mettant à jour la ClockTower si présente).
     *
     * @return niveau total de magie de Noël du village
     */
    public int computeTotalMagic() {
        List<Character> allCharacters = getAllCharacters();
        for (Building b : buildings) {
            if (b instanceof ClockTower clockTower) {
                return clockTower.calculateTotalMagic(allCharacters);
            }
        }
        int total = 0;
        for (Character c : allCharacters) {
            total += c.getEffectiveMagic();
        }
        return total;
    }

    /**
     * Évalue l'état de la simulation selon la magie totale du village.
     *
     * @param totalMagic magie totale actuelle du village
     * @return état courant de la simulation
     */
    public SimulationStatus evaluateSimulation(int totalMagic) {
        if (totalMagic >= victoryMagicThreshold) {
            return SimulationStatus.VICTORY;
        }
        if (totalMagic <= defeatMagicThreshold) {
            return SimulationStatus.DEFEAT;
        }
        return SimulationStatus.IN_PROGRESS;
    }

    /**
     * Exécute un intervalle de temps (un tour) de la simulation du village.
     *
     * @param stepNumber      numéro de l'intervalle courant
     * @param scanner         scanner pour le menu du Père Noël
     * @param maxSantaActions nombre maximal d'actions du Père Noël durant ce tour
     * @return état de la simulation à la fin de cet intervalle
     */
    public SimulationStatus simulateStep(int stepNumber, Scanner scanner, int maxSantaActions) {
        advanceClock();
        noisyCharacters.clear();

        System.out.println("\n==================== INTERVALLE " + stepNumber
                + " (" + getFormattedClockTime() + ") ====================");

        // 1. Activités automatiques des bâtiments
        for (Building b : buildings) {
            b.executeAutomaticActivities();
        }

        // 2. Évolution aléatoire des personnages
        updateCharactersRandomly();

        // 3. Dégradation aléatoire de la propreté de certains bâtiments
        deteriorateCleanlinessRandomly();

        // 4. Réapprovisionnement aléatoire des réserves de nourriture
        restockStoragesRandomly();

        // 5. Émission aléatoire de sons (rend les personnages bruyants sur cet intervalle)
        emitSoundsRandomly();

        // 6. Rencontres funèbres aléatoires
        triggerRandomFunerealEncounters();

        // 7. Mise à jour et affichage de l'état du village
        int totalMagic = computeTotalMagic();
        displayTotalCharactersCount();
        System.out.println("Heure à la tour de l'horloge : " + getFormattedClockTime());
        System.out.println("Magie totale du village : " + totalMagic
                + " (objectif : " + victoryMagicThreshold + " | seuil critique : " + defeatMagicThreshold + ")");
        displayAllCharactersByBuilding();

        // 8. Vérification des conditions de victoire / défaite
        SimulationStatus status = evaluateSimulation(totalMagic);
        if (status == SimulationStatus.VICTORY) {
            System.out.println("\nVICTOIRE ! La magie atteint " + totalMagic
                    + " : le Père Noël lance sa grande tournée !");
            return status;
        }
        if (status == SimulationStatus.DEFEAT) {
            System.out.println("\nDÉFAITE ! La magie est tombée à " + totalMagic
                    + " : la magie de Noël s'est éteinte.");
            return status;
        }

        // 9. Passage de la main au Père Noël (nombre d'actions limité)
        santaClaus.openMenu(scanner, buildings, maxSantaActions);
        return status;
    }

    private void advanceClock() {
        currentTime = currentTime.plusHours(1);
        String formatted = currentTime.format(TIME_FORMATTER);
        for (Building b : buildings) {
            if (b instanceof ClockTower clockTower) {
                clockTower.updateTime(formatted);
            }
        }
    }

    private String getFormattedClockTime() {
        for (Building b : buildings) {
            if (b instanceof ClockTower clockTower) {
                return clockTower.giveTime();
            }
        }
        return currentTime.format(TIME_FORMATTER);
    }

    private void updateCharactersRandomly() {
        for (Building b : buildings) {
            List<Character> snapshot = new ArrayList<>(b.getPresentCharacters());
            for (Character c : snapshot) {
                if (random.nextDouble() < 0.45) {
                    int hungerIncrease = 1 + random.nextInt(5);
                    c.increaseHunger(hungerIncrease);
                }
                if (random.nextDouble() < 0.25) {
                    c.toggleRest();
                }
                if (c instanceof Elf elf && elf.isMischievous() && random.nextDouble() < 0.35) {
                    String prank = elf.pullPrank();
                    System.out.println("Farce de " + elf.getName() + " dans \"" + b.getName() + "\" : " + prank + " !");
                    applyPrankEffects(b, elf);
                }
            }
        }
    }

    private void applyPrankEffects(Building building, Elf prankster) {
        List<Character> witnesses = new ArrayList<>(building.getPresentCharacters());
        for (Character other : witnesses) {
            if (other == prankster) {
                continue;
            }
            if (other instanceof Humanoid && !isWorkingIn(building, other)) {
                other.addMagic(2);
            } else if (other instanceof Creature) {
                other.addMagic(-2);
            }
        }
    }

    private boolean isWorkingIn(Building building, Character character) {
        if (character.isAtRest()) {
            return false;
        }
        return building instanceof Workshop || building instanceof PostOffice;
    }

    private void deteriorateCleanlinessRandomly() {
        for (Building b : buildings) {
            if (b instanceof Storage) {
                continue;
            }
            double chance = (b instanceof Playground) ? 0.45 : 0.25;
            if (random.nextDouble() < chance) {
                b.setCleanliness(b.getCleanliness().deteriorate());
            }
        }
    }

    private void restockStoragesRandomly() {
        Food[] foods = Food.values();
        for (Building b : buildings) {
            if (b instanceof Storage storage && random.nextDouble() < 0.5) {
                Food food = foods[random.nextInt(foods.length)];
                int added = storage.addFood(food, 1 + random.nextInt(5));
                if (added > 0) {
                    System.out.println("Réserve \"" + storage.getName() + "\" : +" + added + " " + food.getLabel() + ".");
                }
            }
        }
    }

    private void emitSoundsRandomly() {
        for (Character c : getAllCharacters()) {
            if (random.nextDouble() < 0.3) {
                c.emitSound();
                noisyCharacters.add(c);
            }
        }
    }

    private void triggerRandomFunerealEncounters() {
        for (Building b : buildings) {
            if (random.nextDouble() > 0.20) {
                continue;
            }

            List<Character> chars = new ArrayList<>(b.getPresentCharacters());
            List<Creature> creatures = new ArrayList<>();
            List<Humanoid> humanoids = new ArrayList<>();

            for (Character c : chars) {
                if (c instanceof Creature cr) {
                    creatures.add(cr);
                } else if (c instanceof Humanoid hu) {
                    humanoids.add(hu);
                }
            }

            if (humanoids.isEmpty()) {
                continue;
            }

            // Si aucun prédateur n'est sur place, un lycanthrope affamé peut s'introduire sous condition
            if (creatures.isEmpty()) {
                Lycanthrope intruder = findHungryLycanthrope();
                if (intruder != null && canLycanthropeInfiltrate(b, intruder)) {
                    creatures.add(intruder);
                } else {
                    continue;
                }
            }

            Creature predator = creatures.get(random.nextInt(creatures.size()));
            Humanoid victim = humanoids.get(random.nextInt(humanoids.size()));

            double attackProbability = 0.15;
            if (victim.isAtRest()) {
                attackProbability += 0.45;
            }
            if (noisyCharacters.contains(victim)) {
                attackProbability += 0.25;
            }
            if (predator instanceof Lycanthrope) {
                attackProbability += 0.20;
            }

            if (random.nextDouble() > Math.min(0.95, attackProbability)) {
                continue;
            }

            if (predator instanceof Lycanthrope lycan) {
                lycan.devour(victim);
            } else {
                System.out.println("Rencontre funèbre dans \"" + b.getName() + "\" : "
                        + predator.getName() + " s'en prend à " + victim.getName() + " !");
                predator.addMagic(4);
            }

            b.removeCharacter(victim);

            List<Character> remainingWitnesses = new ArrayList<>(b.getPresentCharacters());
            for (Character c : remainingWitnesses) {
                if (c instanceof Humanoid) {
                    c.addMagic(-15);
                } else if (c instanceof Creature && c != predator) {
                    c.addMagic(-3);
                }
            }
        }
    }

    private Lycanthrope findHungryLycanthrope() {
        for (Character c : getAllCharacters()) {
            if (c instanceof Lycanthrope lycan && lycan.getHunger() >= 25) {
                return lycan;
            }
        }
        return null;
    }

    private boolean canLycanthropeInfiltrate(Building building, Lycanthrope lycanthrope) {
        return building.isOpen() && lycanthrope.getHunger() >= 25 && !lycanthrope.isAtRest();
    }

    /**
     * Retourne une vue non modifiable des bâtiments du village.
     *
     * @return liste des bâtiments
     */
    public List<Building> getBuildings() {
        return Collections.unmodifiableList(buildings);
    }

    /**
     * Retourne l'instance unique du Père Noël associée au village.
     *
     * @return le Père Noël
     */
    public SantaClaus getSantaClaus() {
        return santaClaus;
    }

    /**
     * Retourne la superficie maximale du village.
     *
     * @return superficie maximale en m²
     */
    public double getMaxSurface() {
        return maxSurface;
    }
    static void main(String[] args) {
        Village village = new Village(5000.0, 120);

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
        village.addBuilding(santaHouse);
        village.addBuilding(clockTower);

        Elf bernard = new Elf("Bernard", Gender.MALE, 145, 10, false, 20, true);
        ChristmasFairy lumina = new ChristmasFairy("Lumina", Gender.FEMALE, 210, 5, false, 25);
        PostalElf flocon = new PostalElf("Flocon", Gender.OTHER, 88, 8, false, 15);
        VisitorChild leo = new VisitorChild("Léo", Gender.MALE, 9, 12, false, 10);
        Reindeer rudolph = new Reindeer("Rudolph", Gender.MALE, 6, 10, false, 18);
        NorthernSpirit boreas = new NorthernSpirit("Boréas", Gender.OTHER, 500, 0, false, 30);
        Lycanthrope fenrir = new Lycanthrope("Fenrir", Gender.MALE, 42, 20, false, 12);
        LivingSnowman glacon = new LivingSnowman("Glaçon", Gender.OTHER, 3, 0, false, 14, 3);

        workshop.hostCharacter(bernard);
        workshop.hostCharacter(lumina);
        postOffice.hostCharacter(flocon);
        playground.hostCharacter(leo);
        enclosure.hostCharacter(rudolph);
        magicSchool.hostCharacter(boreas);
        playground.hostCharacter(fenrir);
        playground.hostCharacter(glacon);

        int totalSteps = 5;
        int maxSantaActionsPerStep = 2;

        try (Scanner scanner = new Scanner(System.in)) {
            for (int step = 1; step <= totalSteps; step++) {
                village.simulateStep(step, scanner, maxSantaActionsPerStep);
            }
        }
    }
    /**
     * Retourne la capacité d'accueil maximale du village.
     *
     * @return capacité maximale
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }
}