package org.lld.structural.adaptor;

public interface PaymentGateway {
    void processPayment(PaymentRequest request);
}
