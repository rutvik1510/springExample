package org.example;

public class Creditcard implements PaymentService{
    @Override
    public void payment(double amt) {
        System.out.println("Payment done through credit" + amt);

    }
}
