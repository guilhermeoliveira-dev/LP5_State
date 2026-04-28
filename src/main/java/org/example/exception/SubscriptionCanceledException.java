package org.example.exception;

public class SubscriptionCanceledException extends RuntimeException {
    public SubscriptionCanceledException(String message) {
        super(message);
    }
}
