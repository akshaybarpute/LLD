package org.lld.behaviour.strategy;

public class ShoppingCart {
    private double totalAmount;
    private PaymentStrategy paymentStrategy;

    public ShoppingCart(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    // This is where the magic happens: Swapping strategy at runtime
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout() {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment method not selected!");
        }

        System.out.println("Initiating checkout...");
        // Delegate the payment execution to the selected strategy
        paymentStrategy.pay(totalAmount);
    }
}