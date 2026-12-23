import java.util.Objects;
import java.util.Random;

public final class FoodItem implements Edible {
    private final Product type;
    private final Peasant owner;
    private boolean spoiled;

    public FoodItem(Product type, Peasant owner) {
        this.type = type;
        this.owner = owner;
    }

    public Product getType() {
        return type;
    }

    public Peasant getOwner() {
        return owner;
    }

    public void trySpoil(Random random) {
        if (!spoiled && random.nextDouble() < type.getSpoilChance()) {
            spoiled = true;
            owner.countSpoiled();
        }
    }

    @Override
    public boolean isSpoiled() {
        return spoiled;
    }

    @Override
    public int getSatiety() {
        return type.getSatiety();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof FoodItem other && type == other.type
                && owner.equals(other.owner) && spoiled == other.spoiled;
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, owner, spoiled);
    }

    @Override
    public String toString() {
        return type + " (" + owner + ")" + (spoiled ? " [испорчено]" : "");
    }
}
