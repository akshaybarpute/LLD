package org.lld.creational.factory;

public class CreditCardProcessor implements PaymentProcessor{
    @Override
    public void processPayment(double amount) {
        System.out.println("CreditCardProcessor processing amount: "+amount);
    }
}
