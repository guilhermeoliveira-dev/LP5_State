package org.example.model;

import org.example.exception.SubscriptionExpiredException;

import java.time.LocalDateTime;

public class StateActive implements IStateSubscription{

    @Override
    public void accessSystem(Subscription context) {

        if(LocalDateTime.now().isAfter(context.getNextBillingDate())){
            context.setState(new StateDefaulting());
            throw new SubscriptionExpiredException("Access denied! Your subscription has expired.");
        }

    }

    @Override
    public void processPayment(Subscription context) {

        if(LocalDateTime.now().isAfter(context.getNextBillingDate())){
            context.setState(new StateDefaulting());
            context.processPayment();
            return;
        }

        context.getGateway().processPayment(
                context.getPaymentDetails(),
                context.getPlan().getFee()
        );
        context.updateBillingDate(30);

    }

    @Override
    public void cancel(Subscription context) {

        context.setState(new StateCancelled());

    }

}
