package org.example;

public class UpiPayment implements PaymentService {
    @Override
    public void payment(double amt) {
        System.out.println("Payment done through Upi " + amt);

    }
}
