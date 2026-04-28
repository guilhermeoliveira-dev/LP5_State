package org.example.model;

import org.example.exception.SubscriptionExpiredException;

import java.time.LocalDateTime;

public class StateTrial implements IStateSubscription{
    @Override
    public void accessSystem(Subscription context) {

        if(LocalDateTime.now().isAfter(context.getNextBillingDate().plusDays(30))) {
            context.setState(new StateCancelled());
            return;
        }

        if(LocalDateTime.now().isAfter(context.getNextBillingDate())){
            throw new SubscriptionExpiredException("Access denied! Free trial period ended. Your subscription will be canceled in 30 days.");
        }

    }

    @Override
    public void processPayment(Subscription context) {
        context.getGateway().processPayment(
                context.getPaymentDetails(),
                context.getPlan().getFee()
        );

        context.setState(new StateActive());
        context.updateBillingDate(30);

    }

    @Override
    public void cancel(Subscription context) {

        context.setState(new StateCancelled());

    }
}
