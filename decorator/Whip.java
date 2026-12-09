package decorator;

public class Whip extends CondimentDecorator {
    public Whip(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Whipped cream";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.30;
    }
}
