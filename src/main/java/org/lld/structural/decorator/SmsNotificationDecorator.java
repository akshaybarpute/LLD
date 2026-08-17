package org.lld.structural.decorator;

public class SmsNotificationDecorator extends PaymentProcessorDecorator{
    public SmsNotificationDecorator(PaymentProcessorDecorator processor){
        super(processor);
    }

    public void processPayment(double amount){
        super.processPayment(amount);
        this.sendSmsAlert(amount);
    }
    private void sendSmsAlert(double amount){
        System.out.println("[SMS ALERT] Sent receipt to customer for $" + amount);
    }
}
