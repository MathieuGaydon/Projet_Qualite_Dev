package characters.creatures;

import enums.Gender;

public class LivingSnowman extends Creature {
    private int internalTime;
    private final int maximumInternalDurationThreshold;
    private boolean alive;

    public LivingSnowman(
            String name,
            Gender gender,
            int age,
            int hunger,
            boolean atRest,
            int christmasMagic,
            int maximumInternalDurationThreshold
    ) {
        super(name, gender, age, hunger, atRest, christmasMagic);
        this.internalTime = 0;
        this.maximumInternalDurationThreshold = maximumInternalDurationThreshold;
        this.alive = true;
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + ".");
    }

    @Override
    public void move() {
        if (!alive) {
            return;
        }
    }

    @Override
    public void actLikeACreature() {
        if (!alive) {
            return;
        }
        reevaluateChristmasMagic(6);
    }

    public void passerTempsEnInterieur(int duree) {
        if (!alive || duree <= 0) {
            return;
        }
        this.internalTime += duree;
        if (this.internalTime >= this.maximumInternalDurationThreshold) {
            this.alive = false;
            System.out.println(getName() + ".");
        }
    }

    public void resetInternalTime() {
        this.internalTime = 0;
    }

    public boolean isAlive() {
        return alive;
    }
}
