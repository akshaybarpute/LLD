package org.lld.creational.abstractfactory;

public class Main {
    private final PaymentProcessor processor;
    private final RefundProcessor refundManager;

    // Inject the abstract factory
    public Main(PaymentGatewayFactory factory) {
        this.processor = factory.getPaymentProcessor();
        this.refundManager = factory.getRefundProcessor();
    }

    public void checkout(double amount) {
        processor.processPayment(amount);
    }

    public void refund(String transactionId, double amount) {
        refundManager.processRefund(transactionId, amount);
    }

    // Application Entry Point
    public static void main(String[] args) {
        // Switch provider via configuration or environment variable
        PaymentGatewayFamily provider = PaymentGatewayFamily.STRIPE;

        PaymentGatewayFactory factory;
        if (PaymentGatewayFamily.STRIPE==provider) {
            factory = new StripePaymentGatewayFactory();
        } else {
            factory = new PaypalPaymentGatewayFactory();
        }

        // Initialize service with the configured factory
        Main service = new Main(factory);

        service.checkout(250.00);
        service.refund("TXN_98765", 50.00);
    }
}
