import java.util.Scanner;

public class Customer {

    private String customerName;
    private String mobileNumber;

    private Scanner sc;

    // Constructor
    public Customer() {
        sc = new Scanner(System.in);
    }

    // Get Customer Details
    public void getCustomerDetails() {

        System.out.println("\n========================================");
        System.out.println("         CUSTOMER DETAILS");
        System.out.println("========================================");

        System.out.print("Enter Customer Name : ");
        customerName = sc.nextLine();

        System.out.print("Enter Mobile Number : ");
        mobileNumber = sc.nextLine();
    }

    // Display Customer Details
    public void displayCustomer() {

        System.out.println("\n------------- CUSTOMER -------------");
        System.out.println("Customer Name : " + customerName);
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println("------------------------------------");
    }

    // Get Customer Name
    public String getCustomerName() {
        return customerName;
    }

    // Get Mobile Number
    public String getMobileNumber() {
        return mobileNumber;
    }

    // Set Customer Name
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // Set Mobile Number
    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}
