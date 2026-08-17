package org.lld.behaviour.observer;

public class Main {
    public static void main(String[] args){
        PaymentProcessor processor=new PaymentProcessor();
        processor.attach(new PushNotificationService());
        processor.attach(new AuditLogService());
        processor.processPayment("1234",22.23);
    }
}
