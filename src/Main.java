import java.util.Random;

public class Main {
    public static void main(String[] args) {
        long seed = System.currentTimeMillis();
        if (args.length > 0) {
            try {
                seed = Long.parseLong(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Для повтора укажи целое число, например: java -jar prog_lab34.jar 42");
                return;
            }
        }
        System.out.println("Число для повтора запуска: " + seed);
        Simulation simulation = new Simulation(new Random(seed));
        simulation.run();
    }
}
