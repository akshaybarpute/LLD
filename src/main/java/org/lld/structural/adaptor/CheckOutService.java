package org.lld.structural.adaptor;

public class CheckOutService {
    private final PaymentGateway paymentGateway;
    public CheckOutService(PaymentGateway paymentGateway){
        this.paymentGateway=paymentGateway;
    }
    public void checkOut(PaymentRequest paymentRequest){
        System.out.println("Initiating checkout process...");
        this.paymentGateway.processPayment(paymentRequest);
    }
}
