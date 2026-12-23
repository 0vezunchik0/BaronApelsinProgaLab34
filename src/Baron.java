import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public final class Baron extends Person {
    private final List<Product> favorites;
    private int hunger;

    public Baron(String name, List<Product> favorites) {
        super(name);
        this.favorites = List.copyOf(favorites);
    }

    public void startDay(int hunger) {
        if (hunger < 0) {
            throw new IllegalArgumentException("Голод не может быть отрицательным");
        }
        this.hunger = hunger;
    }

    public int getHunger() {
        return hunger;
    }

    public boolean isHungry() {
        return hunger > 0;
    }

    public boolean isFavorite(Product product) {
        return favorites.contains(product);
    }

    public void eat(Edible food) {
        if (food.isSpoiled()) {
            throw new SpoiledProductException(food);
        }
        hunger = Math.max(0, hunger - food.getSatiety());
    }

    public DayResult eatFromCaravan(int day, ArrayList<FoodItem> products, Random random)
            throws EmptyCaravanException {
        int spoiled = 0;
        for (FoodItem food : products) {
            if (food.isSpoiled()) {
                spoiled++;
            }
        }
        if (products.size() == spoiled) {
            throw new EmptyCaravanException(day);
        }

        // При одинаковом приоритете первым может оказаться продукт из любого обоза.
        Collections.shuffle(products, random);
        products.sort(new FoodComparator(this));

        int eaten = 0;
        int totalSatiety = 0;
        int skipped = 0;
        boolean night = false;
        int initialHunger = hunger;

        for (FoodItem food : products) {
            if (!isHungry()) {
                break;
            }
            // Из 22 часов за столом на день приходится 16, на ночь 6.
            if (!night && totalSatiety >= initialHunger * 16.0 / 22) {
                night = true;
                System.out.println("Стемнело, но барон продолжил ужин.");
            }

            try {
                eat(food);
                food.getOwner().addScore(food.getSatiety());
                totalSatiety += food.getSatiety();
                eaten++;
                if (eaten <= 3) {
                    System.out.println("  Съедено: " + food + ", сытность: " + food.getSatiety());
                }
            } catch (SpoiledProductException e) {
                skipped++;
                if (skipped == 1) {
                    System.out.println("  " + e.getMessage());
                }
            }
        }

        System.out.println("Съедено порций: " + eaten + ". Отложено испорченных: " + skipped);
        if (isHungry()) {
            System.out.println("Еда кончилась. Остаток голода: " + hunger);
        } else {
            System.out.println("Барон сыт. Пора отдохнуть и переварить еду.");
        }
        return new DayResult(day, products.size(), spoiled, eaten, totalSatiety, hunger);
    }

    @Override
    public String getRole() {
        return "Барон";
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Baron other && getName().equals(other.getName());
    }

    @Override
    public int hashCode() {
        return getName().hashCode();
    }

    @Override
    public String toString() {
        return super.toString() + ". Любимые продукты: " + favorites;
    }
}
