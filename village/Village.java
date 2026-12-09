package village;

import buildings.*;
import characters.Character;
import characters.creatures.*;
import characters.creatures.lycanthropes.Lycanthrope;
import characters.humanoids.*;
import enums.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Représente le village du Père Noël, ses bâtiments, son Père Noël unique
 * et sa boucle de simulation temporelle.
 */
public class Village {
    private final SantaClaus santaClaus;
    private final double maxSurface;
    private final int maxCapacity;
    private final List<Building> buildings = new ArrayList<>();
    private final Random random = new Random();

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
     * Exécute un intervalle de temps (un tour) de la simulation du village.
     *
     * @param stepNumber      numéro de l'intervalle courant
     * @param scanner         scanner pour le menu du Père Noël
     * @param maxSantaActions nombre maximal d'actions du Père Noël durant ce tour
     */
    public void simulateStep(int stepNumber, Scanner scanner, int maxSantaActions) {
        System.out.println("\n==================== INTERVALLE " + stepNumber + " ====================");

        // 1. Activités automatiques des bâtiments
        for (Building b : buildings) {
            b.executeAutomaticActivities();
        }

        // 2. Évolution aléatoire des personnages (faim, repos, farces, bonhommes de neige)
        updateCharactersRandomly();

        // 3. Dégradation aléatoire de la propreté de certains bâtiments
        degradeCleanlinessRandomly();

        // 4. Réapprovisionnement aléatoire des réserves de nourriture
        restockStoragesRandomly();

        // 5. Émission aléatoire de sons
        emitSoundsRandomly();

        // 6. Rencontres funèbres aléatoires
        triggerRandomFunerealEncounters();

        // 7. Mise à jour de l'état affiché du village
        int totalMagic = computeTotalMagic();
        displayTotalCharactersCount();
        System.out.println("Magie totale du village : " + totalMagic);
        displayAllCharactersByBuilding();

        // 8. Passage de la main au Père Noël (nombre d'actions limité)
        santaClaus.openMenu(scanner, buildings, maxSantaActions);
    }

    private void updateCharactersRandomly() {
        for (Building b : buildings) {
            for (Character c : b.getPresentCharacters()) {
                if (random.nextDouble() < 0.45) {
                    int hungerIncrease = 1 + random.nextInt(5);
                    c.increaseHunger(hungerIncrease);
                }
                if (random.nextDouble() < 0.25) {
                    c.toggleRest();
                }
                if (c instanceof Elf elf && elf.isMischievous() && random.nextDouble() < 0.35) {
                    String prank = elf.pullPrank();
                    System.out.println("Farce de " + elf.getName() + " : " + prank + " !");
                    applyPrankEffects(b, elf);
                }
                if (c instanceof LivingSnowman snowman && !b.isOpen() && random.nextDouble() < 0.3) {
                    snowman.stayIndoors(1);
                }
            }
        }
    }

    private void applyPrankEffects(Building building, Elf prankster) {
        for (Character other : building.getPresentCharacters()) {
            if (other == prankster) {
                continue;
            }
            if (other instanceof Humanoid && !other.isAtRest()) {
                other.addMagic(2);
            } else if (other instanceof Creature) {
                other.addMagic(-2);
            }
        }
    }

    private void degradeCleanlinessRandomly() {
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
            }
        }
    }

    private void triggerRandomFunerealEncounters() {
        for (Building b : buildings) {
            if (random.nextDouble() > 0.15) {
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

            if (creatures.isEmpty() || humanoids.isEmpty()) {
                continue;
            }

            Creature predator = creatures.get(random.nextInt(creatures.size()));
            Humanoid victim = humanoids.get(random.nextInt(humanoids.size()));

            boolean canAttack = predator instanceof Lycanthrope
                    || victim.isAtRest()
                    || random.nextDouble() < 0.35;

            if (!canAttack) {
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

            for (Character c : b.getPresentCharacters()) {
                if (c instanceof Humanoid) {
                    c.addMagic(-15);
                } else if (c instanceof Creature && c != predator) {
                    c.addMagic(-3);
                }
            }
        }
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
     * Point d'entrée principal lançant la boucle temporelle du village du Père Noël.
     *
     * @param args arguments de la ligne de commande
     */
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

        System.out.println("\nFin des intervalles de simulation de la partie 4.");
    }
}