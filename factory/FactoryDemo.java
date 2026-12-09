package factory;

public class FactoryDemo {
    public static void main(String[] args) {
        ProductFactory factory = new ConcreteProductFactory();
        factory.orderProduct();
    }
}
