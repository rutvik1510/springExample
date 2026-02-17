package org.example;

public class DebitCard implements PaymentService {

    @Override
    public void payment(double amt) {
        System.out.println("Payment done through debit " + amt);
    }
}
