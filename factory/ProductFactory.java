package factory;

public abstract class ProductFactory {
    public Product orderProduct() {
        Product product = createProduct();
        product.use();
        return product;
    }

    protected abstract Product createProduct();
}
