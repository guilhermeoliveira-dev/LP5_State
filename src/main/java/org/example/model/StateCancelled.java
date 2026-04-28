package org.example.model;

import org.example.exception.SubscriptionCanceledException;

public class StateCancelled implements IStateSubscription{
    @Override
    public void accessSystem(Subscription context) {
        throw new SubscriptionCanceledException("This subscription was canceled, please create a new one.");
    }

    @Override
    public void processPayment(Subscription context) {
        throw new SubscriptionCanceledException("This subscription was canceled, please create a new one.");
    }

    @Override
    public void cancel(Subscription context) {
        throw new SubscriptionCanceledException("This subscription was canceled, please create a new one.");
    }
}
