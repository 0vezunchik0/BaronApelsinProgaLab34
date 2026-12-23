public enum Prize {
    GOLDEN_ORANGE("Золотой апельсин"),
    GOLD("Мешок золота"),
    TAX_HOLIDAY("Освобождение от налогов на год");

    private final String description;

    Prize(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
