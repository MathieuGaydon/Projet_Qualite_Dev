package enums;

public enum Food {
    BISCUIT(10),
    CHOCOLAT_CHAUD(15),
    GUIMAUVE(8),
    GRUAU_D_AVOINE(20),
    SUCRE_D_ORGE(6),
    BONBON(5);
    // valeurs nutritionels à redéfinir

    private final int nutritionalValue;

    Food(int nutritionalValue) {
        this.nutritionalValue = nutritionalValue;
    }

    public int getNutritionalValue() {
        return nutritionalValue;
    }
}
