package characters.creatures;

import characters.interfaces.FantasticalBeing;
import enums.Gender;

/**
 * Bonhomme de neige vivant qui peut fondre s'il reste trop longtemps en intérieur.
 */
public class LivingSnowman extends Creature implements FantasticalBeing {
    private int indoorTime;
    private final int maxIndoorDuration;
    private boolean alive;

    /**
     * Initialise un bonhomme de neige vivant.
     *
     * @param name              nom du bonhomme de neige
     * @param gender            sexe du bonhomme de neige
     * @param age               âge du bonhomme de neige
     * @param hunger            niveau initial de faim
     * @param atRest            vrai si au repos, faux si en activité
     * @param magic             niveau initial de magie de Noël
     * @param maxIndoorDuration durée maximale autorisée en intérieur avant fonte
     */
    public LivingSnowman(
            String name,
            Gender gender,
            int age,
            int hunger,
            boolean atRest,
            int magic,
            int maxIndoorDuration
    ) {
        super(name, gender, age, hunger, atRest, magic);
        this.indoorTime = 0;
        this.maxIndoorDuration = Math.max(1, maxIndoorDuration);
        this.alive = true;
    }

    @Override
    public void emitSound() {
        if (!alive) {
            return;
        }
        System.out.println(getName() + " fait crisser la neige.");
    }

    @Override
    public void move() {
        if (!alive) {
            return;
        }
        System.out.println(getName() + " avance lentement dans la neige.");
    }

    @Override
    public void actLikeCreature() {
        if (!alive) {
            return;
        }
        System.out.println(getName() + " s'anime comme un bonhomme de neige vivant.");
        addMagic(6);
    }

    @Override
    public void actFantastically() {
        if (!alive) {
            return;
        }
        System.out.println(getName() + " agit comme un être fantastique de neige.");
        addMagic(6);
    }

    /**
     * Ajoute une durée passée en intérieur et vérifie si le bonhomme de neige fond.
     *
     * @param duration durée passée en intérieur
     */
    public void stayIndoors(int duration) {
        if (!alive || duration <= 0) {
            return;
        }
        this.indoorTime += duration;
        if (this.indoorTime >= this.maxIndoorDuration) {
            this.alive = false;
            System.out.println(getName() + " a fondu après un séjour trop long en intérieur.");
        }
    }

    /**
     * Réinitialise le compteur de temps passé en intérieur.
     */
    public void resetIndoorTime() {
        this.indoorTime = 0;
    }

    /**
     * Indique si le bonhomme de neige est toujours vivant.
     *
     * @return vrai s'il est vivant, faux s'il a fondu
     */
    public boolean isAlive() {
        return alive;
    }
}