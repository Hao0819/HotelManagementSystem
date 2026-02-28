import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class GuestManager {
    private static List<Guest> guests = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void addGuest(Guest guest) {
        guests.add(guest);
    }

    public static Guest getGuestById(String guestId) {
        for (Guest guest : guests) {
            if (guest.getId().equals(guestId)) {
                return guest;
            }
        }
        return null;
    }

    public static void guestPortal() {
        System.out.println("\n=== Guest Portal ===");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Back to Main Menu");
        System.out.print("Select option: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                     registerGuest();
                    break;
                case 2:
                    loginGuest();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
        }
    }

    private static String generateGuestId() {
        // Format: GUST + 4-digit number (e.g., GUST0001)
        int nextId = guests.size() + 1;
        return String.format("GUST%04d", nextId);
    }

    private static void registerGuest() {
        String id = generateGuestId();
        System.out.println("\nYour Guest ID: " + id);
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        // Validate email input
        String email;
        do {
            System.out.print("Enter Email: ");
            email = scanner.nextLine().trim();
            if (email.isEmpty()) {
                System.out.println("Email cannot be empty. Registration failed. Please try again.");
                return;
            }
        } while (email.isEmpty());
        
        // Validate phone number input
        String phone;
        boolean validPhone;
        do {
            System.out.print("Enter Phone: ");
            phone = scanner.nextLine().trim();
            validPhone = true;
            
            if (phone.isEmpty()) {
                System.out.println("Phone number cannot be empty. Registration failed. Please try again.");
                return;
            }
            
            // Check if phone contains only digits
            for (char c : phone.toCharArray()) {
                if (!Character.isDigit(c)) {
                    validPhone = false;
                    System.out.println("Invalid phone number format. Please enter digits only.");
                    break;
                }
            }
        } while (!validPhone);

        String contactInfo = "Email: " + email + " | Phone: " + phone;
        Guest newGuest = new Guest(id, name, contactInfo);
        addGuest(newGuest);
        System.out.println("Registration successful!");
        
        // Enter guest menu after registration
        guestMenu(newGuest);
    }

    private static void loginGuest() {
        System.out.println("\n=== Guest Login ===");
        System.out.print("Enter your Guest ID: ");
        String inputId = scanner.nextLine();
    
        Guest guest = getGuestById(inputId);
        
        if (guest != null) {
            System.out.println("Login successful! Welcome, " + guest.getName() + "!");
            guestMenu(guest);
        } else {
            System.out.println("Guest ID not found. Returning to Guest Portal.");
            return;
        }
    }

    private static void guestMenu(Guest guest) {
        int choice;
        do {
            System.out.println("\n=== Guest Menu ===");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View My Bookings");
            System.out.println("4. Modify Booking");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Make Payment");
            System.out.println("7. View Payment History");
            System.out.println("8. Update My Profile");
            System.out.println("9. Delete Guest");
            System.out.println("10. Logout");
            System.out.print("Select option: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        RoomManager.displayAvailableRooms();
                        break;
                    case 2:
                        BookingManager.bookRoom(guest.getId(), guest.getName(), guest.getContactInfo(), scanner);
                        break;
                    case 3:
                        BookingManager.displayBookingRecords(guest.getId());
                        break;
                    case 4:
                        System.out.print("Enter Booking ID to modify: ");
                        try {
                            int bookingId = Integer.parseInt(scanner.nextLine());
                            BookingManager.modifyBooking(bookingId, scanner);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid Booking ID format.");
                        }
                        break;
                    case 5:
                        System.out.print("Enter Booking ID to cancel: ");
                        try {
                            int bookingId = Integer.parseInt(scanner.nextLine());
                            cancelBooking(bookingId, guest.getId());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid Booking ID format.");
                        }
                        break;
                    case 6:
                        PaymentManager.processPayment(guest.getId(), scanner, Main.bookings, Main.payments);
                        break;
                    case 7:
                        PaymentManager.displayPaymentRecords(guest.getId(), Main.payments);
                        break;
                    case 8:
                        updateGuestProfile(guest);
                        break;
                    case 9:
                        deleteGuestProfile(guest);
                        choice = 10;
                        break;
                    case 10:
                        System.out.println("Logging out...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
            }
        } while (choice != 10);
    }

    // New method to cancel a booking
    private static void cancelBooking(int bookingId, String guestId) {
        Booking booking = null;
        for (Booking b : Main.bookings) {
            if (b.getBookingId() == bookingId) {
                booking = b;
                break;
            }
        }
        
        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        if (!booking.getGuestId().equals(guestId)) {
            System.out.println("You can only cancel your own bookings.");
            return;
        }

        if (booking.getStatus().equals("Cancelled")) {
            System.out.println("This booking is already cancelled.");
            return;
        }

        // Check if the booking can be cancelled (e.g., not in the past)
        Date today = new Date();
        if (booking.getCheckInDate().before(today)) {
            System.out.println("Cannot cancel a booking that has already started.");
            return;
        }

        // Update booking status
        booking.setStatus("Cancelled");
        
        // Make the room available again
        RoomManager.updateRoomAvailability(booking.getRoomId(), true);
        
        System.out.println("Booking cancelled successfully.");
    }

    // New method to update guest profile
    private static void updateGuestProfile(Guest guest) {
        System.out.println("\n=== Update Profile ===");
        System.out.println("Current Information:");
        System.out.println("Name: " + guest.getName());
        System.out.println("Contact: " + guest.getContactInfo());
        
        System.out.print("\nEnter new name (press Enter to keep current): ");
        String newName = scanner.nextLine().trim();
        if (!newName.isEmpty()) {
            guest.setName(newName);
        }
        
        System.out.print("Enter new email (press Enter to keep current): ");
        String newEmail = scanner.nextLine().trim();
        
        String newPhone;
        boolean validPhone;
        do {
            System.out.print("Enter new phone (press Enter to keep current): ");
            newPhone = scanner.nextLine().trim();
            validPhone = true;
            
            if (!newPhone.isEmpty()) {
                // Check if phone contains only digits
                for (char c : newPhone.toCharArray()) {
                    if (!Character.isDigit(c)) {
                        validPhone = false;
                        System.out.println("Invalid phone number format. Please enter digits only.");
                        break;
                    }
                }
            }
        } while (!validPhone);
        
        // Update contact info if either email or phone was changed
        if (!newEmail.isEmpty() || !newPhone.isEmpty()) {
            String currentContact = guest.getContactInfo();
            String[] parts = currentContact.split(" \\| ");
            String email = parts[0].replace("Email: ", "");
            String phone = parts[1].replace("Phone: ", "");
            
            if (!newEmail.isEmpty()) {
                email = newEmail;
            }
            if (!newPhone.isEmpty()) {
                phone = newPhone;
            }
            
            guest.setContactInfo("Email: " + email + " | Phone: " + phone);
        }
        
        System.out.println("Profile updated successfully!");
    }
    // New method to delete guest profile
    private static void deleteGuestProfile(Guest guest) {
        guests.remove(guest);

        System.out.println("Guest deleted successfully.");
        return;
    }

    // New method to manage room operations
    private static void manageRoomOperations() {
        System.out.println("\n=== Room Management ===");
        System.out.println("1. Add New Room");
        System.out.println("2. Update Room Information");
        System.out.println("3. Delete Room");
        System.out.println("4. Back to Main Menu");
        System.out.print("Select option: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addNewRoom();
                    break;
                case 2:
                    updateRoomInfo();
                    break;
                case 3:
                    deleteRoom();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
        }
    }

    // New method to add a new room
    private static void addNewRoom() {
        System.out.print("Enter Room ID (format: S101-S120, D201-D220, SU301-SU320): ");
        String roomId = scanner.nextLine().trim().toUpperCase();
        
        System.out.print("Enter Room Type (Single/Double/Suite): ");
        String roomType = scanner.nextLine().trim();
        
        System.out.print("Enter Price Per Night: ");
        try {
            double price = Double.parseDouble(scanner.nextLine());
            RoomManager.addNewRoom(roomId, roomType, price);
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format.");
        }
    }

    // New method to update room information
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

    // New method to delete a room
    private static void deleteRoom() {
        System.out.print("Enter Room ID to delete: ");
        String roomId = scanner.nextLine().trim().toUpperCase();
        RoomManager.deleteRoom(roomId);
    }
}