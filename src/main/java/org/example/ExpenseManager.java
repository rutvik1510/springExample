package org.example;

public class ExpenseManager {
    private PaymentService ps;
    public ExpenseManager(PaymentService ps) {
        this.ps = ps;
    }



    public void payrent(double amt){
        ps.payment(amt);
        System.out.println("rent paid"+amt);

    }



}
