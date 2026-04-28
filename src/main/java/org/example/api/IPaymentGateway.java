package org.example.api;

public interface IPaymentGateway {

    boolean processPayment(String paymentDetails, double amount);

}
