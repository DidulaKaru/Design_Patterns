package decorator;

public class DecoratorDemo {
    public static void main(String[] args) {
        Beverage coffee = new Espresso();
        printOrder(coffee);

        Beverage customizedCoffee = new Whip(
                new Mocha(
                        new SoyMilk(
                                new DarkRoast())));
        printOrder(customizedCoffee);

        Beverage houseBlend = new Whip(new Mocha(new HouseBlend()));
        printOrder(houseBlend);
    }

    private static void printOrder(Beverage beverage) {
        System.out.printf("%s -> $%.2f%n", beverage.getDescription(), beverage.cost());
    }
}
