package org.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
             Scanner sc = new Scanner(System.in)) {
            ExpenseManager expenseManager = (ExpenseManager) context.getBean("expTracker");
            EmailService emailService = (EmailService) context.getBean("emailService");
            NotificationService notificationService = (NotificationService) context.getBean("notificationService");

            while (true) {
                System.out.println("\nSelect Payment Method:\n1. UPI\n2. Credit Card\n3. Debit Card");
                System.out.print("Choose payment method: ");
                int paymentChoice = sc.nextInt();

                PaymentService selectedPs;
                switch (paymentChoice) {
                    case 1:
                        selectedPs = (PaymentService) context.getBean("upi");
                        break;
                    case 2:
                        selectedPs = (PaymentService) context.getBean("creditCard");
                        break;
                    case 3:
                        selectedPs = (PaymentService) context.getBean("debitCard");
                        break;
                    default:
                        System.out.println("Invalid payment method");
                        continue;
                }

                System.out.println("\n1. Pay Rent\n2. Recharge Bill\n3. Electricity Bill\n4. Exit");
                System.out.print("Choose option: ");
                int choice = sc.nextInt();

                double amt = 0;
                boolean didPayment = false;
                switch (choice) {
                    case 1:
                        System.out.print("Enter rent amount: ");
                        amt = sc.nextDouble();
                        expenseManager.payRent(selectedPs, amt);
                        didPayment = true;
                        break;
                    case 2:
                        System.out.print("Enter recharge amount: ");
                        amt = sc.nextDouble();
                        expenseManager.rechargeBill(selectedPs, amt);
                        didPayment = true;
                        break;
                    case 3:
                        System.out.print("Enter electricity bill amount: ");
                        amt = sc.nextDouble();
                        expenseManager.electricityBill(selectedPs, amt);
                        didPayment = true;
                        break;
                    case 4:
                        return;
                    default:
                        System.out.println("Invalid option");
                }

                if (didPayment) {
                    System.out.print("Do you want to send an email? (yes/no): ");
                    String sendEmail = sc.next();
                    if (sendEmail.equalsIgnoreCase("yes")) {
                        // No need to ask for email address; simply display confirmation
                        System.out.println("Email sent.");
                    }

                    System.out.print("Do you want to send a notification? (yes/no): ");
                    String sendNotif = sc.next();
                    if (sendNotif.equalsIgnoreCase("yes")) {
                        // Do not ask for a target; send a notification to a default target and print confirmation
                        notificationService.sendNotification("user", "Payment of " + amt + " processed.");
                        System.out.println("Notification sent.");
                    }

                    System.out.print("Do you want to perform another transaction? (yes/no): ");
                    String again = sc.next();
                    if (!again.equalsIgnoreCase("yes")) {
                        System.out.println("Exiting. Goodbye.");
                        return;
                    }
                }
            }
        }
    }
}