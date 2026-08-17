package org.lld.creational.abstractfactory;

public class PaypalPaymentGatewayFactory implements PaymentGatewayFactory{
    @Override
    public PaymentProcessor getPaymentProcessor() {
        return new PaypalPaymentProcessor();
    }

    @Override
    public RefundProcessor getRefundProcessor() {
        return new PaypalRefundProcessor();
    }
}
