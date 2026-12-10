package characters.creatures.lycanthropes;

import enums.HowlType;

/**
 * Hurlement émis par un lycanthrope
 */
public class Howl {
    private final HowlType type;
    private final Lycanthrope emitter;
    private final Lycanthrope target;

    /**
     * Initialise un hurlement
     *
     * @param type type de hurlement
     * @param emitter lycantrope qui hurle
     * @param target lycanthrope visé, ou null s'il n'y en a pas
     */
    public Howl(HowlType type, Lycanthrope emitter, Lycanthrope target) {
        this.type =type;
        this.emitter = emitter;
        this.target =target;
    }

    public HowlType getType() {
        return type;
    }

    public Lycanthrope getEmitter() {
        return emitter;
    }

    public Lycanthrope getTarget() {
        return target;
    }

    /**
     * Affiche les caractéristiques du hurlement
     */
    public void displayHowlCharacteristics(){
        System.out.println("Hurlement : " + type);
        System.out.println(" Émetteur : " + emitter.getName());
        System.out.println(" Déstinataire : " + type);
    }

}
