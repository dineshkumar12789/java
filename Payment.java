import java.util.Scanner;

public class Payment {

    private Scanner sc;

    // Constructor
    public Payment() {
        sc = new Scanner(System.in);
    }

    // Payment Method
    public void makePayment(double amount) {

        if (amount <= 0) {
            System.out.println("\nPlease generate the bill before making payment.");
            return;
        }

        int choice;

        System.out.println("\n========================================");
        System.out.println("             PAYMENT");
        System.out.println("========================================");
        System.out.println("1. Cash");
        System.out.println("2. UPI");
        System.out.println("3. Credit / Debit Card");
        System.out.print("Enter Payment Method : ");

        choice = sc.nextInt();

        System.out.println("\n========================================");

        switch (choice) {

            case 1:
                System.out.println("Payment Method : Cash");
                break;

            case 2:
                System.out.println("Payment Method : UPI");
                break;

            case 3:
                System.out.println("Payment Method : Credit / Debit Card");
                break;

            default:
                System.out.println("Invalid Payment Method.");
                return;
        }

        System.out.printf("Amount Paid    : Rs. %.2f%n", amount);
        System.out.println("Payment Status : SUCCESS");
        System.out.println("========================================");
        System.out.println("Thank You for Visiting Our Restaurant!");
        System.out.println("========================================");
    }
}