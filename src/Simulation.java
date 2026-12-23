import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class Simulation {
    private static final int DAYS = 10;
    private static final String[] NAMES = {
        "Иван", "Степан", "Семён", "Лука", "Фома", "Кузьма", "Михаил", "Пётр",
        "Егор", "Яков", "Фёдор", "Данила", "Максим", "Григорий", "Павел",
        "Афанасий", "Андрей", "Матвей", "Тимофей", "Никита", "Василий"
    };

    private final Random random;
    private final Baron baron;
    private final ArrayList<Peasant> peasants = new ArrayList<>();
    private final ArrayList<DayResult> results = new ArrayList<>();

    public Simulation(Random random) {
        this.random = random;
        int count = 1 + random.nextInt(100);
        for (int id = 1; id <= count; id++) {
            String name = NAMES[random.nextInt(NAMES.length)];
            peasants.add(new Peasant(id, name));
        }

        ArrayList<Product> types = new ArrayList<>(Arrays.asList(Product.values()));
        Collections.shuffle(types, random);
        int favoriteCount = Math.min(types.size(), 2 + random.nextInt(3));
        baron = new Baron("Апельсин", types.subList(0, favoriteCount));
    }

    public void run() {
        System.out.println("В молодости барон спал с вечера до утра. Однажды он решил:");
        System.out.println("«Ведь когда я сплю, я не могу есть!»");
        System.out.println("С тех пор он ест и ночью, оставляя на пищеварение два часа в сутки.");
        System.out.println(baron);

        for (int day = 1; day <= DAYS; day++) {
            results.add(runDay(day));
        }

        printResults();
        awardWinner();
    }

    private DayResult runDay(int day) {
        Caravan caravan = new Caravan(day);
        for (Peasant peasant : peasants) {
            caravan.addWagon(peasant.sendWagon(day, random));
        }
        caravan.travel(random);

        // Чем больше владений снабжает барона, тем больше у него аппетит.
        baron.startDay(peasants.size() * (50 + random.nextInt(51)));
        System.out.println();
        System.out.println(caravan + ". Голод: " + baron.getHunger());
        ArrayList<FoodItem> products = caravan.getAllProducts();
        try {
            return baron.eatFromCaravan(day, products, random);
        } catch (EmptyCaravanException e) {
            System.out.println(e.getMessage());
            return new DayResult(day, products.size(), products.size(), 0, 0, baron.getHunger());
        }
    }

    private void printResults() {
        System.out.println("\nИтоги за " + DAYS + " дней");
        System.out.println("День | Привезли | Испорчено | Съедено | Сытность | Остаток голода");
        for (DayResult result : results) {
            System.out.printf("%4d | %8d | %9d | %7d | %8d | %14d%n",
                    result.day(), result.delivered(), result.spoiled(), result.eatenProducts(),
                    result.totalSatiety(), result.remainingHunger());
        }
    }

    private void awardWinner() {
        // При равенстве обоих показателей победителя определяет жеребьёвка.
        Collections.shuffle(peasants, random);
        peasants.sort((a, b) -> {
            if (a.getScore() != b.getScore()) {
                return Integer.compare(b.getScore(), a.getScore());
            }
            return Integer.compare(a.getSpoiled(), b.getSpoiled());
        });

        System.out.println("\nРейтинг крестьян");
        System.out.printf("%-27s %10s %11s %8s %6s%n",
                "Отправитель", "Отправил", "Испортилось", "Съедено", "Очки");
        for (Peasant peasant : peasants) {
            System.out.printf("%-27s %10d %11d %8d %6d%n", peasant, peasant.getSent(),
                    peasant.getSpoiled(), peasant.getEaten(), peasant.getScore());
        }

        Peasant winner = peasants.get(0);
        Prize[] prizes = Prize.values();
        winner.receivePrize(prizes[random.nextInt(prizes.length)]);
        System.out.println("\nПобедитель: " + winner + ". Очки: " + winner.getScore());
        System.out.println("Приз: " + winner.getPrize());
    }
}
