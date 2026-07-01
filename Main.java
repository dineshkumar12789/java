import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Login login = new Login();

        // Login
        if (!login.login()) {
            System.out.println("Exiting Program...");
            return;
        }

        // Customer Details
        Customer customer = new Customer();
        customer.getCustomerDetails();

        // Objects
        Order order = new Order();
        Bill bill = new Bill();
        Payment payment = new Payment();

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("     RESTAURANT BILLING SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Food Item");
            System.out.println("2. View Order");
            System.out.println("3. Update Quantity");
            System.out.println("4. Remove Item");
            System.out.println("5. Generate Bill");
            System.out.println("6. Payment");
            System.out.println("7. Exit");
            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    order.addOrder();
                    break;

                case 2:
                    order.viewOrder();
                    break;

                case 3:
                    order.updateQuantity();
                    break;

                case 4:
                    order.removeItem();
                    break;

                case 5:
                    bill.generateBill(customer, order);
                    break;

                case 6:
                    payment.makePayment(bill.getGrandTotal());
                    break;

                case 7:
                    System.out.println("\nThank You...");
                    System.out.println("Visit Again!");
                    break;

                default:
                    System.out.println("\nInvalid Choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}