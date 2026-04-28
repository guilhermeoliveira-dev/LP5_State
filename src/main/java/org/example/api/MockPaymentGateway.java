package org.example.api;

import org.example.exception.PaymentDeclinedException;

public class MockPaymentGateway implements IPaymentGateway{

    private boolean willFail;

    public MockPaymentGateway(boolean willFail){
        this.willFail = willFail;
    }

    @Override
    public boolean processPayment(String paymentDetails, double amount) {
        if(willFail){
            throw new PaymentDeclinedException("Payment declined");
        }
        return true;
    }

}
