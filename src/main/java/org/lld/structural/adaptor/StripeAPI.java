package org.lld.structural.adaptor;

public class StripeAPI {
    public void charge(double amountInCents) {
        System.out.println("Stripe: Charging $" + (amountInCents / 100) + " successfully.");
    }
}
