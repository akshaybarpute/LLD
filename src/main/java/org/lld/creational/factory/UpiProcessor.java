package org.lld.creational.factory;

public class UpiProcessor implements PaymentProcessor{
    @Override
    public void processPayment(double amount) {
        System.out.println("UpiProcessor processing payment of "+amount);
    }
}
