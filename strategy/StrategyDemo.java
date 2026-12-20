package strategy;

public class StrategyDemo {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart(new CreditCardPayment("1234567812345678"));
        cart.addItem(19.99);
        cart.addItem(5.01);

        System.out.println("Checkout with the default strategy:");
        cart.checkout();

        System.out.println("Switching to PayPal at runtime:");
        cart.setPaymentStrategy(new PayPalPayment("student@example.com"));
        cart.checkout();

        System.out.println("Switching to cash at runtime:");
        cart.setPaymentStrategy(new CashPayment());
        cart.checkout();
    }
}
