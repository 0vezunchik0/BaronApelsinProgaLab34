public enum Product {
    APPLE("Яблоко", 10, 0.05),
    PEAR("Груша", 12, 0.12),
    GRAPES("Виноград", 15, 0.20),
    BREAD("Хлеб", 20, 0.10),
    PIE("Пирог", 30, 0.15),
    CHEESE("Сыр", 35, 0.15),
    FISH("Рыба", 40, 0.40),
    MEAT("Мясо", 50, 0.30);

    private final String name;
    private final int satiety;
    private final double spoilChance;

    Product(String name, int satiety, double spoilChance) {
        this.name = name;
        this.satiety = satiety;
        this.spoilChance = spoilChance;
    }

    public int getSatiety() {
        return satiety;
    }

    public double getSpoilChance() {
        return spoilChance;
    }

    @Override
    public String toString() {
        return name;
    }
}
