package org.lld.structural.decorator;

public class Main {
    public static void main(String[] args){
        System.out.println("Basic Payment processor");
        PaymentProcessor processor= new BasePaymentProcessor();
        processor.processPayment(50.00);

        System.out.println("Payment processor with fraud check & sms notification");
        PaymentProcessor paymentProcessor= new SmsNotificationDecorator(new SmsNotificationDecorator(
                new FraudCheckDecorator(
                        new BasePaymentProcessor())));

        paymentProcessor.processPayment(250.00);
    }
}
