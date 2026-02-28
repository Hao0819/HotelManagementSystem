import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeManager {
    private static ArrayList<Employee> employees = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static boolean loggedIn = false;

    // Provides access to the shared scanner
    public static Scanner getScanner() {
        return scanner;
    }

    public static void run() {
        addFakeEmployees();

        while (true) {
            if (loggedIn) {
                int choice = 0;
                do {
                    System.out.println("\n--- Employee Management Menu ---");
                    System.out.println("1. Employee Management");
                    System.out.println("2. Room Management");
                    System.out.println("3. Payment Management");
                    System.out.println("4. Housekeeping Management");
                    System.out.println("5. Log Out");
                    System.out.print("Enter choice: ");
                    try {
                        choice = Integer.parseInt(scanner.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid input. Enter 1-5.");
                        continue;
                    }

                    switch (choice) {
                        case 1: employeeManagement(); break;
                        case 2: roomManagement(); break;
                        case 3: paymentManagement(); break;
                        case 4: housekeepingManagement(); break;
                        case 5:
                            loggedIn = false;
                            System.out.println("Logging out...");
                            return;
                        default: System.out.println("Invalid choice.");
                    }
                } while (choice != 5);
            } else {
                if (login()) {
                    loggedIn = true;
                } else {
                    System.out.println("Login failed. Returning to main menu...");
                    return;
                }
            }
        }
    }

    private static boolean login() {
        System.out.println("Employee Login");
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        for (Employee e : employees) {
            if (e.getId().equals(id) && e.getPassword().equals(password)) {
                System.out.println("Login successful. Welcome, " + e.getName() + "!");
                return true;
            }
        }
        System.out.println("Invalid ID or Password.");
        return false;
    }

    private static void addEmployee() {
        System.out.println("Enter Employee Details:");
        System.out.print("ID: ");
        String id = scanner.nextLine();
        // Check if ID already exists
        for (Employee e : employees) {
            if (e.getId().equals(id)) {
                System.out.println("Error: Employee with ID " + id + " already exists.");
                return;
            }
        }
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Contact Info: ");
        String contactInfo = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Role: ");
        String role = scanner.nextLine();
        System.out.print("Salary: ");
        double salary = Double.parseDouble(scanner.nextLine());
        System.out.print("Work Schedule (e.g. Mon,Tue,Fri): ");
        String workSchedule = scanner.nextLine();

        Employee newEmployee = new Employee(id, name, contactInfo, password, role, salary, workSchedule);
        employees.add(newEmployee);
        System.out.println("Employee added successfully.");
    }

    private static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("All Employees:");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    private static void updateEmployee() {
        System.out.print("Enter Employee ID to update: ");
        String id = scanner.nextLine();

        for (Employee e : employees) {
            if (e.getId().equals(id)) {
                System.out.println("Updating details for " + e.getName());
                System.out.print("New Name (leave blank to keep current): ");
                String name = scanner.nextLine();
                if (!name.isEmpty()) e.setName(name);

                System.out.print("New Contact Info (leave blank to keep current): ");
                String contactInfo = scanner.nextLine();
                if (!contactInfo.isEmpty()) e.setContactInfo(contactInfo);

                System.out.print("New Password (leave blank to keep current): ");
                String password = scanner.nextLine();
                if (!password.isEmpty()) e.setPassword(password);

                System.out.print("New Role (leave blank to keep current): ");
                String role = scanner.nextLine();
                if (!role.isEmpty()) e.setRole(role);

                System.out.print("New Salary (leave blank to keep current): ");
                String salaryStr = scanner.nextLine();
                if (!salaryStr.isEmpty()) e.setSalary(Double.parseDouble(salaryStr));

                System.out.print("New Work Schedule (leave blank to keep current): ");
                String schedule = scanner.nextLine();
                if (!schedule.isEmpty()) e.setWorkSchedule(schedule);

                System.out.println("Employee updated successfully.");
                return;
            }
        }
        System.out.println("Employee ID not found.");
    }

    private static void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        String id = scanner.nextLine();

        for (Employee e : employees) {
            if (e.getId().equals(id)) {
                employees.remove(e);
                System.out.println("Employee removed successfully.");
                return;
            }
        }
        System.out.println("Employee ID not found.");
    }

    private static void viewEmployeesByDay() {
        System.out.print("Enter day (e.g. Mon, Tue, Wed): ");
        String day = scanner.nextLine();

        System.out.println("Employees working on " + day + ":");
        boolean found = false;
        for (Employee e : employees) {
            String[] days = e.getWorkSchedule().split(",");
            for (String d : days) {
                if (d.trim().equalsIgnoreCase(day)) {
                    System.out.println(e);
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            System.out.println("No employees found for " + day);
        }
    }

    private static void searchEmployee() {
        System.out.print("Enter Name or Role to search: ");
        String keyword = scanner.nextLine().toLowerCase();

        boolean found = false;
        for (Employee e : employees) {
            if (e.getName().toLowerCase().contains(keyword) ||
                    e.getRole().toLowerCase().contains(keyword)) {
                System.out.println(e);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees matched your search.");
        }
    }

    private static void addFakeEmployees() {
        employees.add(new Employee("E001", "John Doe", "johndoe@email.com", "abc123", "Manager", 5000, "Mon,Tue,Wed"));
        employees.add(new Employee("E002", "Jane Smith", "janesmith@email.com", "def456", "Clerk", 3000, "Thu,Fri"));
        employees.add(new Employee("E003", "Alice Brown", "alice@email.com", "ghi789", "Driver", 2500, "Mon,Thu"));
        employees.add(new Employee("E004", "Bob White", "bobwhite@email.com", "jkl012", "Technician", 3500, "Mon,Fri"));
        employees.add(new Employee("E005", "Charlie Green", "charliegreen@email.com", "mno345", "Cleaner", 2000, "Wed,Sat"));
        employees.add(new Employee("E006", "David Black", "davidblack@email.com", "pqr678", "Manager", 5500, "Mon,Tue"));
        employees.add(new Employee("E007", "Emily Grey", "emilygrey@email.com", "stu901", "Clerk", 3100, "Thu,Fri"));
        employees.add(new Employee("E008", "Frank Blue", "frankblue@email.com", "vwx234", "Driver", 2400, "Mon,Wed"));
        employees.add(new Employee("E009", "Grace Red", "gracered@email.com", "yz0123", "Technician", 3600, "Tue,Thu"));
        employees.add(new Employee("E010", "Hannah Yellow", "hannahyellow@email.com", "abc678", "Cleaner", 2200, "Sat,Sun"));
    }

    private static void employeeManagement() {
        int choice;
        do {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. View Employees by Day");
            System.out.println("6. Search by Name or Role");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Enter 1-7.");
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewEmployees(); break;
                case 3: updateEmployee(); break;
                case 4: deleteEmployee(); break;
                case 5: viewEmployeesByDay(); break;
                case 6: searchEmployee(); break;
                case 7: return;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    private static void housekeepingManagement() {
        int choice;
        do {
            System.out.println("\n--- Housekeeping Management ---");
            System.out.println("1. View All Tasks");
            System.out.println("2. Add New Task");
            System.out.println("3. Modify Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Enter 1-5.");
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1: HousekeepingManager.viewAllTasks(); break;
                case 2: HousekeepingManager.addTask(); break;
                case 3: HousekeepingManager.modifyTask(); break;
                case 4: HousekeepingManager.deleteTask(); break;
                case 5: return;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

    private static void roomManagement() {
        int choice;
        do {
            System.out.println("\n--- Room Management ---");
            System.out.println("1. Add New Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. Update Room Information");
            System.out.println("4. Delete Room");
            System.out.println("5. View Available Rooms");
            System.out.println("6. View Rooms by Type");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Enter 1-7.");
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1: addNewRoom(); break;
                case 2: viewAllRooms(); break;
                case 3: updateRoomInfo(); break;
                case 4: deleteRoom(); break;
                case 5: RoomManager.displayAvailableRooms(); break;
                case 6: viewRoomsByType(); break;
                case 7: return;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    private static void paymentManagement() {
        int choice;
        do {
            System.out.println("\n--- Payment Management ---");
            System.out.println("1. View All Payments");
            System.out.println("2. View Payments by Guest");
            System.out.println("3. Update Payment Status");
            System.out.println("4. Delete Payment");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Enter 1-5.");
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1: viewAllPayments(); break;
                case 2: viewPaymentsByGuest(); break;
                case 3: updatePaymentStatus(); break;
                case 4: deletePayment(); break;
                case 5: return;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

    private static void addNewRoom() {
        System.out.print("Enter Room ID: ");
        String roomId = scanner.nextLine().trim().toUpperCase();

        // Check if room ID already exists
        if (RoomManager.getRoomById(roomId) != null) {
            System.out.println("Error: Room with ID " + roomId + " already exists.");
            return;
        }


        System.out.print("Enter Room Type (e.g., Single, Double, Suite, or any new type): ");
        String roomType = scanner.nextLine().trim();

        if (roomType.isEmpty()) {
            System.out.println("Room type cannot be empty.");
            return;
        }

        System.out.print("Enter Price Per Night: ");
        try {
            double price = Double.parseDouble(scanner.nextLine());
            if (price <= 0) {
                System.out.println("Price must be greater than zero.");
                return;
            }

            boolean success = RoomManager.addNewRoom(roomId, roomType, price);
            if (success) {
                System.out.println("Room " + roomId + " with type '" + roomType + "' added successfully.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format. Please enter a valid number.");
        }
    }
    private static void viewAllRooms() {
        List<Room> rooms = RoomManager.getAllRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
            return;
        }

        System.out.println("\nAll Rooms:");
        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    private static void updateRoomInfo() {
        System.out.print("Enter Room ID to update: ");
        String roomId = scanner.nextLine().trim().toUpperCase();

        System.out.print("Enter new price (press Enter to keep current): ");
        String priceStr = scanner.nextLine().trim();

        if (!priceStr.isEmpty()) {
            try {
                double newPrice = Double.parseDouble(priceStr);
                RoomManager.updateRoomPrice(roomId, newPrice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format.");
            }
        }
    }

    private static void deleteRoom() {
        System.out.print("Enter Room ID to delete: ");
        String roomId = scanner.nextLine().trim().toUpperCase();
        RoomManager.deleteRoom(roomId);
    }

    private static void viewRoomsByType() {
        System.out.print("Enter room type (Single/Double/Suite): ");
        String type = scanner.nextLine().trim();
        RoomManager.displayRoomsByType(type);
    }

    private static void viewAllPayments() {
        if (Main.payments.isEmpty()) {
            System.out.println("No payment records found.");
            return;
        }

        System.out.println("\nAll Payment Records:");
        System.out.println("Payment ID Customer ID Booking ID Amount   Method       Status");
        for (Payment payment : Main.payments) {
            System.out.println(payment);
        }
    }

    private static void viewPaymentsByGuest() {
        System.out.print("Enter Guest ID: ");
        String guestId = scanner.nextLine().trim();
        PaymentManager.displayPaymentRecords(guestId, Main.payments);
    }

    private static void updatePaymentStatus() {
        System.out.print("Enter Payment ID to update: ");
        String paymentId = scanner.nextLine().trim();

        System.out.print("Enter new status (e.g., Refunded, Pending): ");
        String newStatus = scanner.nextLine().trim();

        PaymentManager.updatePaymentStatus(paymentId, newStatus);
    }

    private static void deletePayment() {
        System.out.print("Enter Payment ID to delete: ");
        String paymentId = scanner.nextLine().trim();
        PaymentManager.deletePayment(paymentId);
    }
}