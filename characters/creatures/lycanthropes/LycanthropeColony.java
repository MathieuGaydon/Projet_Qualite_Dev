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

    public Enclosure getEnclosure() {
        return enclosure;
    }

    public static void main(String[] args){

    }
}
