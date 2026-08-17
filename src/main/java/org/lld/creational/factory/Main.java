package org.lld.creational.factory;

import org.lld.structural.adaptor.CheckOutService;

public class Main {
    public void checkout(double amount,paymentType type){
        PaymentProcessor processor=PaymentFactory.getProcessor(type);
        processor.processPayment(amount);
    }
    public static void main(String[] args){
        Main service=new Main();
        service.checkout(22.56,paymentType.UPI);
        service.checkout(56.23,paymentType.CREDIT_CARD);
    }
}
