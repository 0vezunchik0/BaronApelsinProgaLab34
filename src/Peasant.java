import java.util.Random;

public final class Peasant extends Person {
    private final int id;
    private int sent;
    private int spoiled;
    private int eaten;
    private int score;
    private Prize prize;

    public Peasant(int id, String name) {
        super(name);
        this.id = id;
    }

    public Wagon sendWagon(int day, Random random) {
        Wagon wagon = new Wagon(this, day);
        Product[] types = Product.values();
        int count = 1 + random.nextInt(10);

        for (int i = 0; i < count; i++) {
            wagon.addProduct(types[random.nextInt(types.length)]);
        }
        sent += count;
        return wagon;
    }

    public void countSpoiled() {
        spoiled++;
    }

    public void addScore(int satiety) {
        eaten++;
        score += satiety;
    }

    public void receivePrize(Prize prize) {
        this.prize = prize;
    }

    public Prize getPrize() {
        return prize;
    }

    public int getScore() {
        return score;
    }

    public int getSpoiled() {
        return spoiled;
    }

    public int getSent() {
        return sent;
    }

    public int getEaten() {
        return eaten;
    }

    @Override
    public String getRole() {
        return "Крестьянин";
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Peasant other && id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return super.toString() + " №" + id;
    }
}
