package com.moviebox;

public class PaymentService {

    public boolean makePayment() {
        Payment payment = new Payment();
        return payment.process();
    }
}