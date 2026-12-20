package strategy;

// Concrete strategy: pay with a PayPal account.
public class PayPalPayment implements PaymentStrategy {
    private final String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("Paid %.2f with PayPal account %s%n", amount, email);
    }
}
