package org.lld.structural.decorator;

import org.lld.structural.decorator.PaymentProcessor;

public class BasePaymentProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing core payment of $" + amount + " via bank gateway...");
    }
}
