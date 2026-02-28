import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Main class for user interaction
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    public static List<Booking> bookings = new ArrayList<>();
    public static List<Payment> payments = new ArrayList<>();

    public static void main(String[] args) {
        // Initialize all managers
        RoomManager.initializeRooms();
        initializeTestData();

        int choice;
        do {
            displayMainPage();
            // Handle potential non-integer input
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input! Please enter a number between 1 - 3.");
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    guestPortal();
                    break;
                case 2:
                    EmployeeManager.run();
                    break;
                case 3:
                    System.out.println("Thank you for using Hotel Management System. Goodbye");
                    break;
                default:
                    System.out.println("Invalid Input! Please enter a number between 1 - 3.");
            }
        } while (choice != 3); // Exit when user selects 3
        scanner.close();
    }

    private static void displayMainPage() {
        System.out.println("****************************************");
        System.out.println("*       Welcome To XX Hotel            *");
        System.out.println("****************************************");
        System.out.println("1. Guest Portal");
        System.out.println("2. Employee Portal");
        System.out.println("3. Exit");
        System.out.print("Please select an operation: ");
    }

    private static void initializeTestData() {
        // Initialize test accounts
        initializeTestAccounts();

        // Initialize bookings and payments if needed
        // (Add test data as needed)
    }

    private static void guestPortal() {
        GuestManager.guestPortal();
    }
    
    private static void initializeTestAccounts() {
        // Test guest account
        GuestManager.addGuest(new Guest("GUST001", "Junhao", "junhao@example.com, 1234567890"));

        // EmployeeManager initializes its own employees in addFakeEmployees() method
    }
}