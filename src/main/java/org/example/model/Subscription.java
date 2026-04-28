package org.example.model;

import org.example.api.IPaymentGateway;

import java.time.LocalDateTime;

public class Subscription {

    private final String paymentDetails;
    private LocalDateTime nextBillingDate;
    private final IPaymentGateway gateway;

    private final User user;
    private IStateSubscription currentState;
    private final SubscriptionPlan plan;

    public Subscription(String paymentDetails, IPaymentGateway gateway, User user, SubscriptionPlan plan) {
        this.paymentDetails = paymentDetails;
        this.gateway = gateway;
        this.user = user;
        this.plan = plan;

        currentState = new StateTrial();
        nextBillingDate = LocalDateTime.now().plusDays(7);
    }

    public void setState(IStateSubscription state){
        this.currentState = state;
    }
    public IPaymentGateway getGateway(){
        return gateway;
    }
    public String getPaymentDetails() {
        return paymentDetails;
    }
    public SubscriptionPlan getPlan(){
        return new SubscriptionPlan(plan);
    }
    public LocalDateTime getNextBillingDate(){
        return nextBillingDate;
    }

    public void updateBillingDate(int days){
        LocalDateTime now = LocalDateTime.now();
        if(now.isAfter(nextBillingDate)){
            nextBillingDate = now;
        }
        nextBillingDate = nextBillingDate.plusDays(days);
    }

    public void accessSystem(){
        currentState.accessSystem(this);
    }
    public void processPayment(){
        currentState.processPayment(this);
    }
    public void cancel(){
        currentState.cancel(this);
    }


}
