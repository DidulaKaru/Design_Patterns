package factory;

public class ConcreteProduct implements Product {
    @Override
    public void use() {
        System.out.println("Using the concrete product");
    }
}
