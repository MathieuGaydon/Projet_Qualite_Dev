package characters.creatures.lycanthropes;

import buildings.Enclosure;
import enums.*;

import java.util.*;

public class LycanthropeColony {
    private final Enclosure enclosure;
    private final List<Pack> packs;
    private final Set<Lycanthrope> solitaries; // 2e collection
    private final Random random = new Random();

    public LycanthropeColony(Enclosure enclosure, List<Pack> packs, Set<Lycanthrope> solitaries) {
        this.enclosure = enclosure;
        Pack.registerEnclosure(enclosure);
        this.packs = new ArrayList<>();
        this.solitaries = new HashSet<>();
        for (Pack pack : packs) {
            addPack(pack);
        }
    }

    /**
     * Retourne la liste des meutes de la colonie.
     *
     * @return liste des meutes de la colonie
     */
    public List<Pack> getPacks() {
        return packs;
    }

    /**
     * Ajouter une meute à la colonie.
     *
     * @param pack meute à ajouter.
     */
    public void addPack(Pack pack){
        if(!(this.enclosure==pack.getEnclosure())){
            // Levée d'exception, l'argument ne respecte le fait d'avoir la même location que la colonie
            throw new IllegalArgumentException("Impossible d'ajouter la meute dans la colonie, leurs localisations sont différentes.");
        } else {
            packs.add(pack);
            pack.setInColony(true);
        }
    }

    /**
     * Ajouter un lycanthrope à la liste des solitaires.
     *
     * @param lycanthrope lycanthrope à ajouter.
     */
    public void addSolitary(Lycanthrope lycanthrope){
        if (lycanthrope.isAlone()){
            solitaries.add(lycanthrope);
        }
    }

    public void displayAllLycanthropesInTheColony(){
        System.out.println("Membres de la colonie située dans l'enclos " + enclosure.getName() + " :");
        for (Pack pack : packs){
            pack.displayMembersCharacteristics();
        }
    }

    /**
     * Simulation d'un tour.
     *
     * @param cycle numéro du tour.
     * @param breedingSeason vrai si c'est la saison des amours, faux sinon
     */
    public void stepSimulation(int cycle, boolean breedingSeason){
        if (shouldCreatePack(cycle)){
            createPack();
        }

        for (Pack pack : packs){
            pack.launchReproduction(breedingSeason);
        }

        for (Pack pack : packs){
            pack.decreaseDominationRanksNaturally();
            pack.declareOmegaMembers();
        }

        ageSomeLycanthropes();
        generateRandomHowls();
        transformSomeIntoHumans();
    }

    /**
     * Retourne si une meute doit être créée en fonction du tour en cours.
     *
     * @param cycle numéro du tour.
     * @return vrai si le cycle est un multiple de 5 sinon faux
     */
    public boolean shouldCreatePack(int cycle){
        if (cycle % 5 == 0){
            return true;
        } else {
             return false;
        }
    }

    /**
     * Créer une meute.
     */
    private void createPack() {
        if(!Pack.canFormAlphaCouple(solitaries)){return;}
        List<Lycanthrope> members = new ArrayList<>();

        if(solitaries.size() >= 2) {
            //Parcours de la liste des lycanthropes solitaires à l'aide d'un itérateur
            Iterator<Lycanthrope> it = solitaries.iterator();
            while (it.hasNext()) {
                Lycanthrope member = it.next();
                if (member.isAlone()) {
                    members.add(member);
                    it.remove();
                }
            }
        }

        //Algorithme de tri par sélection pour trier les lycanthropes par leur niveau avant de créer la hiérarchie
        for (int i = 0 ; i< members.size();i=i+1){
            for (int j=i+1;j<members.size();j=j+1){
                Lycanthrope min = members.get(i);
                if (min.getLevel() < members.get(j).getLevel()){
                    members.set(i,members.get(j));
                    members.set(j,min);
                }
            }
        }

        Pack newPack = new Pack(this.enclosure, members, true);
        newPack.formAlphaCouple();
        for (Lycanthrope member : members){
            member.setPack(newPack);
        }
        newPack.createNewHierarchy(members);
        addPack(newPack);
    }

    /**
     * Fait vieillir aléatoirement des lycanthropes (proba de 30%).
     */
    private void ageSomeLycanthropes() {
        // On parcours les meutes
        for (Pack pack : new ArrayList<>(packs)) {
            for (Lycanthrope member : new ArrayList<>(pack.getMembers())){
                if (random.nextInt(100) < 30){
                    member.growOlder();
                }
            }
        }
        // On parcours les lycanthropes solitaires
        for (Lycanthrope solitary : new ArrayList<>(solitaries)) {
            if (random.nextInt(100) < 30) {
                solitary.growOlder();
            }
        }
    }

    /**
     * Déclenche aléatoirement un hurlement entre lycanthropes.
     */
    private void generateRandomHowls() {
        // On créer une liste avec tous les lycanthropes
        List<Lycanthrope> lycanthropes = new ArrayList<>();
        for (Pack pack : packs) {
            for (Lycanthrope member : pack.getMembers()) {
                lycanthropes.add(member);
            }
        }
        for (Lycanthrope solitary : solitaries){
            lycanthropes.add(solitary);
        }

        // Il y a au moins deux lycanthropes
        if (lycanthropes.size() >= 2) {
            Lycanthrope emitter = lycanthropes.get(random.nextInt(lycanthropes.size()));

            //Le hurlement est soit un PACK soit un DOMINATION
            HowlType type = random.nextBoolean() ? HowlType.PACK : HowlType.DOMINATION;
            Lycanthrope target = null;

            if (type == HowlType.DOMINATION) {
                // On prend une cible différente de l'émetteur
                while (target == emitter || target == null) {
                    target = lycanthropes.get(random.nextInt(lycanthropes.size()));
                }
            }

            Howl howl = new Howl(type,emitter,target);
            emitter.howl(howl, lycanthropes);
        }
    }

    /**
     * Transforme aléatoirement des lycanthropes de la colonie en humains.
     */
    private void transformSomeIntoHumans() {
        for (Pack pack : new ArrayList<>(packs)){
            for (Lycanthrope member : new ArrayList<>(pack.getMembers())) {
                if (random.nextInt(100) < 15) {
                    member.transformIntoHuman(this.enclosure);
                }
            }
        }

        Iterator<Lycanthrope> it = solitaries.iterator();
        while (it.hasNext()) {
            Lycanthrope solitary = it.next();
            if (random.nextInt(100) < 15) {
                if(solitary.transformIntoHuman(this.enclosure)) {
                    it.remove();
                }
            }
        }
    }

    /**
     * Retourne l'enclos de la colonie.
     *
     * @return enclosure enclos de la colonie
     */
    public Enclosure getEnclosure() {
        return enclosure;
    }

    /**
     * Lance une simulation interactive dans le terminal.
     * On fait la simulation pour une colonie, l'utilisateur doit faire une entrée au clavier d'un nombre
     * afin de choisir l'option qu'il souhaite faire lors du tour.
     * Certaines options telles que l'affichage de caractéristiques n'incrémentent pas le nombre de tour.
     */
    public void run() {
        // Création du scanner pour lire les entrées au clavier.
        Scanner scanner = new Scanner(System.in);
        int cycle = 1;
        boolean running = true;
        while(running) {
            boolean breedingSeason = (cycle % 3 == 0);
            System.out.println("- COLONIE : "  + enclosure.getName() + " | Tour : " + cycle + (breedingSeason ? " | SAISON DES AMOURS -" : " -"));
            System.out.println("- SIMULATION - " +
                    "\n1. Avancer d'un tour " +
                    "\n2. Afficher la colonie et les solitaires " +
                    "\n3. Ajouter un lycanthrope solitaire à la colonie " +
                    "\n4. Afficher détails meute " +
                    "\n5. Lancer une reproduction " +
                    "\n6. Baisser naturellement les rangs et déclarer les Omégas" +
                    "\n7. Faire hurler un lycanthrope" +
                    "\n8. Tenter une domination entre deux lycanthropes" +
                    "\n0. Quitter" +
                    "\nVotre choix : ");


            int choice = Integer.parseInt(scanner.nextLine());

            List<Lycanthrope> allLycanthropes = new ArrayList<>();
            for (Pack pack : this.getPacks()) {
                allLycanthropes.addAll(pack.getMembers());
            }
            allLycanthropes.addAll(this.solitaries);

            // Tous les cas possibles
            switch (choice) {
                case 1 -> {
                    this.stepSimulation(cycle, breedingSeason);
                    cycle=cycle+1;
                }
                case 2 -> {
                    this.displayAllLycanthropesInTheColony();
                    System.out.println("\nSolitaires (" + this.solitaries.size() + ") :");
                    for(Lycanthrope solitaries : this.solitaries) {
                        solitaries.displayCharacteristics();
                    }
                }
                case 3 -> {
                    System.out.println("Nom : ");
                    String name = scanner.nextLine();
                    System.out.println("Sexe : ");
                    Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());
                    System.out.println("Âge : ");
                    int age = Integer.parseInt(scanner.nextLine());
                    AgeCategory category = (age >= 60) ? AgeCategory.OLD : (age >= 18 ? AgeCategory.ADULT : AgeCategory.YOUNG);
                    System.out.println("Force : ");
                    int strength = Integer.parseInt(scanner.nextLine());
                    System.out.println("Impétuosité : ");
                    int impetuosity = Integer.parseInt(scanner.nextLine());

                    Lycanthrope newSolitary = new Lycanthrope(name, gender, age, 15, false, 10, category, null, null, strength, impetuosity);
                    this.addSolitary(newSolitary);
                    System.out.println(name + " rejoit les solitaires.");
                }
                case 4 -> {
                    List<Pack> packs = this.getPacks();
                    System.out.println("Il y a " + packs.size() + " meutes. Saisissez un numéro de meute : ");
                    Pack p = packs.get(Integer.parseInt(scanner.nextLine()));
                    p.displayCharacteristics();
                    p.displayMembersCharacteristics();
                }
                case 5 -> {
                    List<Pack> packs = this.getPacks();
                    System.out.println("Il y a " + packs.size() + " meutes. Saisissez un numéro de meute : ");
                    Pack p = packs.get(Integer.parseInt(scanner.nextLine()));
                    p.launchReproduction(breedingSeason);
                }
                case 6 -> {
                    for (Pack p : this.getPacks()){
                        p.decreaseDominationRanksNaturally();
                        p.declareOmegaMembers();
                    }
                    System.out.println("Rangs mis à jour et omégas déclarés dans toutes les meutes.");
                }
                case 7 -> {
                    System.out.println("\nSaisir un émetteur : ");
                    String emitterName = scanner.nextLine();
                    Lycanthrope emitter = null;
                    for (Lycanthrope lycanthrope : allLycanthropes) {
                        if (lycanthrope.getName().equalsIgnoreCase(emitterName)) {
                            emitter = lycanthrope;
                            break;
                        }
                    }
                    System.out.println("Saisir type de hurlement (1=PACK,2=DOMINATION) : ");
                    String howl = scanner.nextLine();
                    if("1".equals(howl)){
                        emitter.howl(new Howl(HowlType.PACK, emitter, null), allLycanthropes);
                    } else if ("2".equals(howl)) {
                        System.out.println("Saisir nom cible : ");
                        String targetName = scanner.nextLine();
                        for (Lycanthrope lycanthrope : allLycanthropes){
                            if (lycanthrope.getName().equalsIgnoreCase(targetName) && lycanthrope != emitter){
                                emitter.howl(new Howl(HowlType.DOMINATION, emitter, lycanthrope), allLycanthropes);
                                break;
                            }
                        }
                    }
                }
                case 8 -> {
                    List<Pack> packs = this.getPacks();
                    System.out.println("Il y a " + packs.size() + " meutes. Saisissez un numéro de meute : ");
                    Pack pack = packs.get(Integer.parseInt(scanner.nextLine()));
                    System.out.println("\nSaisir nom dominant : ");
                    String dominantName = scanner.nextLine();
                    System.out.println("\nSaisir nom cible : ");
                    String targetName = scanner.nextLine();
                    Lycanthrope dominant = null;
                    Lycanthrope target = null;
                    for (Lycanthrope member : pack.getMembers()) {
                        if (member.getName().equalsIgnoreCase(dominantName)){
                            dominant = member;
                        }
                        if (member.getName().equalsIgnoreCase(targetName)){
                            target = member;
                        }
                    }
                    if (dominant != null && target != null && dominant != target){
                        dominant.tryToDominate(target);
                    }
                }
                case 0 -> {
                    running = false;
                    System.out.println("Fin.");
                }
                default -> System.out.println("Nombre saisi invalide.");
            }
        }
    }

    public static void main(String[] args){
        //Création d'un enclos pour la colonie de base
        Enclosure forest = new Enclosure("Forêt des Loups", 200, 30, CleanlinessLevel.BON, true);

        LycanthropeColony colony = new LycanthropeColony(forest, new ArrayList<>(), new HashSet<>());

        // Création de lycanthropes ajoutés à la meute
        Lycanthrope fenrir = new Lycanthrope("Fenrir", Gender.MALE, 25, 20, false, 10, AgeCategory.ADULT, DominanceRank.α, null, 18, 8);
        Lycanthrope freya = new Lycanthrope("Freya", Gender.FEMALE, 23, 15, false, 10, AgeCategory.ADULT, DominanceRank.α, null, 16, 7);
        Lycanthrope loki = new Lycanthrope("Loki", Gender.MALE, 19, 25, false, 5, AgeCategory.ADULT, DominanceRank.β, null, 14, 9);
        Lycanthrope skoll = new Lycanthrope("Skoll", Gender.MALE, 10, 30, false, 5, AgeCategory.YOUNG, DominanceRank.ω, null, 8, 6);

        List<Lycanthrope> members = new ArrayList<>(List.of(fenrir, freya, loki, skoll));
        Pack firstPack = new Pack(forest, members, true);
        for (Lycanthrope member : members) {
            member.setPack(firstPack);
        }
        firstPack.formAlphaCouple();
        colony.addPack(firstPack);

        //Ajout des solitaires
        colony.addSolitary(new Lycanthrope("Lupin", Gender.MALE, 28, 10, false, 12, AgeCategory.ADULT, null, null, 17, 6));
        colony.addSolitary(new Lycanthrope("Selene", Gender.FEMALE, 26, 10, false, 12, AgeCategory.ADULT, null, null, 15, 5));

        //Lancer
        colony.run();
    }
}
