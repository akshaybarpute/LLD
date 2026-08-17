package org.lld.creational.abstractfactory;

class StripePaymentProcessor implements PaymentProcessor{

    @Override
    public void processPayment(double amount) {
        System.out.println("Payment of amount "+amount+" is processed by StripePaymentProcessor");
    }
}

class StripeRefundProcessor implements RefundProcessor{

    @Override
    public void processRefund(String transactionId, double amount) {
        System.out.println("Refund of amount "+amount+" is processed by StripeRefundProcessor");
    }
}
