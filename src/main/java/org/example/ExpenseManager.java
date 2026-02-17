package org.example;

public class ExpenseManager {


    public ExpenseManager() {
    }

    public void payRent(PaymentService ps, double amt) {
        if (ps == null) {
            System.out.println("No payment service selected.");
            return;
        }
        ps.payment(amt);
        System.out.println("rent paid " + amt);
    }

    public void rechargeBill(PaymentService ps, double amt) {
        if (ps == null) {
            System.out.println("No payment service selected.");
            return;
        }
        ps.payment(amt);
        System.out.println("recharge done " + amt);
    }

    public void electricityBill(PaymentService ps, double amt) {
        if (ps == null) {
            System.out.println("No payment service selected.");
            return;
        }
        ps.payment(amt);
        System.out.println("electricity bill paid " + amt);
    }

}
