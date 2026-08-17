package org.lld.structural.adaptor;

public class PaypalAdaptor implements PaymentGateway{
    private final PaypalAPI api;
    public PaypalAdaptor(PaypalAPI api){
        this.api=api;
    }

    @Override
    public void processPayment(PaymentRequest request) {

        this.api.makePayment(request.getUserEmail(), request.getAmountInINR()*0.012);
    }
}
