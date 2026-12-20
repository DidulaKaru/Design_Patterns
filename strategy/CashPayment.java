package strategy;

// Concrete strategy: pay with cash on delivery.
public class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.printf("Paid %.2f in cash%n", amount);
    }
}
