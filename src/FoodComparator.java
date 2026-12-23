import java.util.Comparator;

public class FoodComparator implements Comparator<FoodItem> {
    private final Baron baron;

    public FoodComparator(Baron baron) {
        this.baron = baron;
    }

    @Override
    public int compare(FoodItem a, FoodItem b) {
        boolean firstFavorite = baron.isFavorite(a.getType());
        boolean secondFavorite = baron.isFavorite(b.getType());

        if (firstFavorite && !secondFavorite) {
            return -1;
        }
        if (!firstFavorite && secondFavorite) {
            return 1;
        }
        return Integer.compare(b.getSatiety(), a.getSatiety());
    }
}
