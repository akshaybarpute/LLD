package org.lld.structural.decorator;

public abstract  class PaymentProcessorDecorator implements PaymentProcessor{
    protected final PaymentProcessor wrappedPaymentProcessor;
    public PaymentProcessorDecorator(PaymentProcessor processor){
        this.wrappedPaymentProcessor=processor;
    }
    @Override
    public void processPayment(double amount) {
        this.wrappedPaymentProcessor.processPayment(amount);
    }
}
