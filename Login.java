import java.util.Scanner;

public class Login {

    private final String USERNAME = "dinesh";
    private final String PASSWORD = "1234";

    private Scanner sc;

    // Constructor
    public Login() {
        sc = new Scanner(System.in);
    }

    // Login Method
    public boolean login() {

        System.out.println("========================================");
        System.out.println("     DS RESTAURANT BILLING SYSTEM");
        System.out.println("========================================");

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        if (username.equals(USERNAME) && password.equals(PASSWORD)) {

            System.out.println("\nLogin Successful...");
            return true;

        } else {

            System.out.println("\nInvalid Username or Password.");
            return false;
        }
    }
}
