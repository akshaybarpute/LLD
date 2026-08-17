package org.lld.structural.decorator;

public class FraudCheckDecorator extends PaymentProcessorDecorator{
    public FraudCheckDecorator(PaymentProcessor paymentProcessor){
        super(paymentProcessor);
    }

    @Override
    public void processPayment(double amount) {
        if(amount>10_000){
            System.out.println("[FRAUD CHECK] High-value transaction detected ($" + amount + "). Triggering risk analysis...");
        } else{
            System.out.println("[FRAUD CHECK] Transaction amount clear.");
        }
        super.processPayment(amount);
    }
}
