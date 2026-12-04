package week14.task01;

public class Main {
    public static void main(String[] args) {
        Beverage order1 = new WhippedCream(new CaramelDrizzle(new SteamedMilk(new HouseBlend())));
        System.out.printf("%s -> $%.2f%n", order1.getDescription(), order1.getCost());

        Beverage order2 = new SteamedMilk(new DarkRoast());
        System.out.printf("%s -> $%.2f%n", order2.getDescription(), order2.getCost());
    }
}

