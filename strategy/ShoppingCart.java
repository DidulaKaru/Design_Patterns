package strategy;

// Context: delegates the payment work to whichever strategy is currently set.
public class ShoppingCart {
    private PaymentStrategy paymentStrategy;
    private double total;

    public ShoppingCart(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void addItem(double price) {
        total += price;
    }

    // The strategy can be swapped at runtime.
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout() {
        paymentStrategy.pay(total);
    }
}
