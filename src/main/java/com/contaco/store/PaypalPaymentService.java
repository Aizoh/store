package com.contaco.store;

import org.springframework.stereotype.Component;

@Component
public class PaypalPaymentService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment of " + amount + " with PayPal...");
    }
    
}
