import java.util.ArrayList;
import java.util.Random;

public final class Caravan {
    private final int day;
    private final ArrayList<Wagon> wagons = new ArrayList<>();

    public Caravan(int day) {
        this.day = day;
    }

    public void addWagon(Wagon wagon) {
        wagons.add(wagon);
    }

    public void travel(Random random) {
        for (Wagon wagon : wagons) {
            wagon.travel(random);
        }
    }

    public ArrayList<FoodItem> getAllProducts() {
        ArrayList<FoodItem> products = new ArrayList<>();
        for (Wagon wagon : wagons) {
            products.addAll(wagon.getProducts());
        }
        return products;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Caravan other && day == other.day;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(day);
    }

    @Override
    public String toString() {
        return "День " + day + ". Прибыл караван. Обозов: " + wagons.size();
    }
}
