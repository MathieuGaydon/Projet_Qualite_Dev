package enums;

public enum AgeCategory {
    YOUNG(0), ADULT(10), OLD(5);

    private final int levelBonus;

    AgeCategory(int levelBonus) {
        this.levelBonus = levelBonus;
    }

    public int getLevelBonus() {
        return levelBonus;
    }

}