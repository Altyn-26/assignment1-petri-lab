import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Altyn", "E.coli", 90, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 85, 0.5));
        dish.add(new Microbe("Bob", "Yeast", 60, 1.5));
        dish.add(new Microbe("Big", "Amoeba", 30, 4.0));
        dish.add(new Microbe("Luna", "Yeast"));

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        dish.add(invalid);

        dish.printReport();

        for (int i = 1; i <= 8; i++) {
            if (i <= 3) {
                dish.feedAll(10);
            }
            int born = dish.tick();
            dish.printReport();
            int removed = dish.removeDead();
            System.out.println("Born: " + born + ", removed dead: " + removed);
        }

        System.out.println();
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println(String.format(Locale.US, "Average energy: %.1f", dish.averageEnergy()));
    }
}