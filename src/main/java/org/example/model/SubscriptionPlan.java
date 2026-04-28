package org.example.model;

public class SubscriptionPlan {

    private final double fee;
    private final String name;

    public SubscriptionPlan(double fee, String name){
        this.fee = fee;
        this.name = name;
    }

    public SubscriptionPlan(SubscriptionPlan plan){
        this.fee = plan.fee;
        this.name = plan.name;
    }

    public double getFee() {
        return fee;
    }

    public String getName() {
        return name;
    }
}
