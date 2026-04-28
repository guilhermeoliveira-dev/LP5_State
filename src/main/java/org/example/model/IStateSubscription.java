package org.example.model;

public interface IStateSubscription {

    void accessSystem(Subscription context);
    void processPayment(Subscription context);
    void cancel(Subscription context);

}
