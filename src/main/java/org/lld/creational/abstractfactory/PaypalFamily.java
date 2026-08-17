package org.lld.creational.abstractfactory;

class PaypalPaymentProcessor implements PaymentProcessor{

    @Override
    public void processPayment(double amount) {
        System.out.println("Payment of amount "+amount+" is processed by PaypalPaymentProcessor");
    }
}

class PaypalRefundProcessor implements RefundProcessor{

    @Override
    public void processRefund(String transactionId, double amount) {
        System.out.println("Refund of amount "+amount+" is processed by PaypalRefundProcessor");
    }
}
