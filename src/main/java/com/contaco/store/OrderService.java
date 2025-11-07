package com.contaco.store;

import org.springframework.stereotype.Component;

@Component

public class OrderService {

    private PaymentService paymentService;
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void processOrder() {
        System.out.println("Processing order...");
        paymentService.processPayment(100.0);
    }   
    
}
