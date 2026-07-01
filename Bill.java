import java.util.ArrayList;

public class Bill {

    private double subTotal;
    private double gst;
    private double grandTotal;

    // Generate Bill
    public void generateBill(Customer customer, Order order) {

        ArrayList<FoodItem> orderList = order.getOrderList();

        if (orderList.isEmpty()) {
            System.out.println("\nNo items ordered.");
            return;
        }

        subTotal = order.getSubTotal();
        gst = subTotal * 0.05;
        grandTotal = subTotal + gst;

        System.out.println("\n==============================================================");
        System.out.println("                  RESTAURANT BILL");
        System.out.println("==============================================================");

        System.out.println("Customer Name : " + customer.getCustomerName());
        System.out.println("Mobile Number : " + customer.getMobileNumber());

        System.out.println("--------------------------------------------------------------");
        System.out.printf("%-5s %-20s %-8s %-8s %-10s\n",
                "No", "Item", "Qty", "Price", "Total");
        System.out.println("--------------------------------------------------------------");

        int count = 1;

        for (FoodItem item : orderList) {

            System.out.printf("%-5d %-20s %-8d %-8.2f %-10.2f\n",
                    count++,
                    item.getItemName(),
                    item.getQuantity(),
                    item.getPrice(),
                    item.getTotal());
        }

        System.out.println("--------------------------------------------------------------");

        System.out.printf("%40s : %.2f\n", "Sub Total", subTotal);
        System.out.printf("%40s : %.2f\n", "GST (5%)", gst);
        System.out.printf("%40s : %.2f\n", "Grand Total", grandTotal);

        System.out.println("==============================================================");
        System.out.println("              THANK YOU... VISIT AGAIN!");
        System.out.println("==============================================================");
    }

    // Getter for Grand Total
    public double getGrandTotal() {
        return grandTotal;
    }

    // Getter for GST
    public double getGST() {
        return gst;
    }

    // Getter for Sub Total
    public double getSubTotal() {
        return subTotal;
    }
}