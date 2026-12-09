package decorator;

public class HouseBlend implements Beverage {
    @Override
    public String getDescription() {
        return "House Blend coffee";
    }

    @Override
    public double cost() {
        return 1.75;
    }
}
