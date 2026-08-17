package org.lld.structural.adaptor;

public class StripeAdaptor implements PaymentGateway{
    private final StripeAPI api;
    public StripeAdaptor(StripeAPI api){
        this.api=api;
    }

    @Override
    public void processPayment(PaymentRequest request) {
        double amountInCents=request.getAmountInINR() * 1.2;
        api.charge(amountInCents);
    }
}
