import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public final class Wagon {
    private final Peasant owner;
    private final int day;
    private final ArrayList<FoodItem> products = new ArrayList<>();

    public Wagon(Peasant owner, int day) {
        this.owner = owner;
        this.day = day;
    }

    public void addProduct(Product type) {
        products.add(new FoodItem(type, owner));
    }

    public void travel(Random random) {
        for (FoodItem food : products) {
            food.trySpoil(random);
        }
    }

    public List<FoodItem> getProducts() {
        return List.copyOf(products);
    }

    // За один день крестьянин отправляет ровно один обоз.
    @Override
    public boolean equals(Object obj) {
        return obj instanceof Wagon other && day == other.day && owner.equals(other.owner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(owner, day);
    }

    @Override
    public String toString() {
        return "Обоз за день " + day + ", отправитель: " + owner + ", порций: " + products.size();
    }
}
