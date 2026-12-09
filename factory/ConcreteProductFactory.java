package factory;

public class ConcreteProductFactory extends ProductFactory {
    @Override
    protected Product createProduct() {
        return new ConcreteProduct();
    }
}
