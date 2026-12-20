package strategy;

// Concrete strategy: pay with a credit card.
public class CreditCardPayment implements PaymentStrategy {
    private final String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        String last4 = cardNumber.substring(Math.max(0, cardNumber.length() - 4));
        System.out.printf("Paid %.2f with credit card ending in %s%n", amount, last4);
    }
}
