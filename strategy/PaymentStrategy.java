package strategy;

// Strategy: common interface for all interchangeable payment algorithms.
public interface PaymentStrategy {
    void pay(double amount);
}
