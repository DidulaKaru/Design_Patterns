package decorator;

public class SoyMilk extends CondimentDecorator {
    public SoyMilk(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Soy milk";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.40;
    }
}
