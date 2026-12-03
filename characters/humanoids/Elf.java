package characters.humanoids;

import enums.Gender;

public class Elf extends Humanoid {
    private boolean mischievousElf;

    public Elf(String name, Gender gender, int age, int hunger, boolean atRest, int christmasMagic, boolean mischievousElf) {
        super(name, gender, age, hunger, atRest, christmasMagic);
        this.mischievousElf = mischievousElf;
    }

    @Override
    public void emitSound() {
        System.out.println(getName() + ".");
    }

    @Override
    public void move() {
        System.out.println(getName() + ".");
    }

    @Override
    public void entertain() {
        reevaluateChristmasMagic(5);
    }

    @Override
    public void work() {
        reevaluateChristmasMagic(8);
    }

    public void actAsFantasticalBeing() {
        reevaluateChristmasMagic(6);
    }

    public String pullPrank() {
        String[] pranks = {
                "lait magique",
                "soupe au bas",
                "papier toilette roulé",
                "yeux remuants",
                "tyrolienne"
        };
        int index = (int) (Math.random() * pranks.length);
        return pranks[index];
    }

    public boolean isMischievousElf() {
        return mischievousElf;
    }

    public void setMischievousElf(boolean mischievousElf) {
        this.mischievousElf = mischievousElf;
    }
}
