package org.lld.creational.abstractfactory;

public interface PaymentGatewayFactory {
    PaymentProcessor getPaymentProcessor();
    RefundProcessor getRefundProcessor();
}
