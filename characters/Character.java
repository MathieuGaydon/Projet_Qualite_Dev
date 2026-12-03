package characters;

import enums.Gender;
import enums.Food;

public abstract class Character {
    private String name;
    private Gender gender;
    private int age;
    private int hungerIndicator;
    private boolean fatigueIndicator; // faire un énum ? en repos et en activité
    private int christmasMagicIndicator;

    public Character(String name, Gender gender, int age, int hungerIndicator, boolean fatigueIndicator, int christmasMagicIndicator) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.hungerIndicator = hungerIndicator;
        this.fatigueIndicator = fatigueIndicator;
        this.christmasMagicIndicator = christmasMagicIndicator;
    }

    // méthode abstraite car différente pour chacun des personnages
    public abstract void emitSound();

    // méthode abstraite car différente pour chacun des personnages
    public abstract void move();

    public void restore(Food food) {
        if (!fatigueIndicator && food != null) {
            int foodValue = food.getNutritionalValue();
            if (hungerIndicator - foodValue < 0) {
                hungerIndicator = 0;
            } else {
                hungerIndicator -= foodValue;
            }
        }
    }

    // changer l'état de repos
    public void switchFatigueIndicator() { // à revoir
        this.fatigueIndicator = !this.fatigueIndicator;
    }

    // modifier la magie de Noële
    public void reevaluateChristmasMagic(int value) {
        this.christmasMagicIndicator += value;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public int getHungerIndicator() {
        return hungerIndicator;
    }

    public boolean getFatigueIndicator() { // à réecrire
        return fatigueIndicator;
    }

    public int getChristmasMagicIndicator() {
        return christmasMagicIndicator;
    }
}
