package org.example.model;

import org.example.exception.SubscriptionExpiredException;

public class StateDefaulting implements IStateSubscription{
    @Override
    public void accessSystem(Subscription context) {
        throw new SubscriptionExpiredException("Access denied! Your subscription has expired.");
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
