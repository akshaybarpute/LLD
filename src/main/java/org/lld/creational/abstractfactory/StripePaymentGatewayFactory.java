package org.lld.creational.abstractfactory;

public class StripePaymentGatewayFactory implements PaymentGatewayFactory{

    @Override
    public PaymentProcessor getPaymentProcessor() {
        return new StripePaymentProcessor();
    }

    @Override
    public RefundProcessor getRefundProcessor() {
        return new StripeRefundProcessor();
    }
}
