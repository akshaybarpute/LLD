package org.lld.behaviour.strategy;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart(1500.00);

        // User selects UPI on the UI
        System.out.println("--- Scenario 1: User chooses UPI ---");
        cart.setPaymentStrategy(new UpiStrategy("user@okaxis"));
        cart.checkout();

        System.out.println("\n--- Scenario 2: User changes mind to Credit Card ---");
        // User switches payment method to Card
        cart.setPaymentStrategy(new CreditCardPaymentStrategy("1234-5678-9012-3456", 123, "12/29"));
        cart.checkout();
    }
}