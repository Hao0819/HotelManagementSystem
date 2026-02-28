import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class BookingManager {
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    
    // Regular expression to validate room ID format (S101-S120, D201-D220, SU301-SU320)
    private static final Pattern ROOM_ID_PATTERN = Pattern.compile("^(S1([0-1][0-9]|20))|(D2([0-1][0-9]|20))|(SU3([0-1][0-9]|20))$");
    
    public static void bookRoom(String guestId, String guestName, String contactInfo, Scanner scanner) {
        RoomManager.displayAvailableRooms();
        
        String roomId;
        do {
            System.out.print("\nEnter Room ID to book (S101-S120, D201-D220, SU301-SU320): ");
            roomId = scanner.nextLine().trim().toUpperCase();
            
            if (!isValidRoomId(roomId)) {
                System.out.println("Invalid room ID format. Please use S101-S120, D201-D220, or SU301-SU320.");
            }
        } while (!isValidRoomId(roomId));
        
        System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
        String checkInStr = scanner.nextLine().trim();
        
        System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
        String checkOutStr = scanner.nextLine().trim();
        
        try {
            // Validate date format
            if (!isValidDateFormat(checkInStr) || !isValidDateFormat(checkOutStr)) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
                return;
            }
            
            Date checkIn = dateFormat.parse(checkInStr);
            Date checkOut = dateFormat.parse(checkOutStr);
            
            // Validate check-in and check-out dates
            Date today = new Date();
            if (checkIn.before(today)) {
                System.out.println("Check-in date cannot be in the past.");
                return;
            }
            
            if (checkOut.before(checkIn) || checkOut.equals(checkIn)) {
                System.out.println("Check-out date must be after check-in date.");
                return;
            }
            
            Room selectedRoom = RoomManager.getRoomById(roomId);
            
            if (selectedRoom == null) {
                System.out.println("Room not found. Please enter a valid room ID.");
                return;
            }
            
            if (!selectedRoom.isAvailable()) {
                System.out.println("Room is not available for the selected dates.");
                return;
            }
            
            // Check if room is already booked for the given dates
            if (isRoomBookedForDates(roomId, checkIn, checkOut)) {
                System.out.println("Room is already booked for the selected dates.");
                return;
            }
            
            // Calculate total price
            long diffInMillies = checkOut.getTime() - checkIn.getTime();
            int days = (int) (diffInMillies / (1000 * 60 * 60 * 24));
            
            if (days <= 0) {
                System.out.println("Invalid stay duration. Minimum stay is 1 day.");
                return;
            }
            
            double totalPrice = days * selectedRoom.getPricePerNight();
            
            // Create booking
            Booking booking = new Booking(
                generateBookingId(),
                guestId,
                guestName,
                contactInfo,
                roomId,
                checkIn,
                checkOut,
                totalPrice
            );
            
            booking.confirmBooking(); // Set status to "Confirmed"
            Main.bookings.add(booking);

            selectedRoom.setAvailable(false);
            
            System.out.println("\nRoom booked successfully!");
            System.out.println("Booking ID: " + booking.getBookingId());
            System.out.println("Total amount to pay: $" + String.format("%.2f", totalPrice));
            
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }
    
    private static boolean isValidRoomId(String roomId) {
        return ROOM_ID_PATTERN.matcher(roomId).matches();
    }
    
    private static boolean isValidDateFormat(String dateStr) {
        if (dateStr == null || dateStr.length() != 10) {
            return false;
        }
        
        try {
            // Check if the date matches the format YYYY-MM-DD
            if (!dateStr.matches("\\d{4}-\\d{2}-\\d{2}")) {
                return false;
            }
            
            // Parse the date to validate it
            dateFormat.setLenient(false);
            dateFormat.parse(dateStr);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
    
    private static int generateBookingId() {
        return Main.bookings.isEmpty() ? 1 : Main.bookings.get(Main.bookings.size() - 1).getBookingId() + 1;
    }
    
    private static boolean isRoomBookedForDates(String roomId, Date checkIn, Date checkOut) {
        for (Booking booking : Main.bookings) {
            if (booking.getRoomId().equals(roomId) && 
                booking.getStatus().equals("Confirmed") &&
                !booking.getCheckOutDate().before(checkIn) && 
                !booking.getCheckInDate().after(checkOut)) {
                return true;
            }
        }
        return false;
    }
    
    public static void displayBookingRecords(String guestId) {
        boolean found = false;
        
        for (Booking booking : Main.bookings) {
            if (booking.getGuestId().equals(guestId)) {
                displayBookingDetails(booking);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No booking records found.");
        }
    }
    
    public static void displayBookingDetails(Booking booking) {
        System.out.println("\n=== Booking Records ===");
        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("Guest: " + booking.getGuestName() + " (ID: " + booking.getGuestId() + ")");
        System.out.println("Contact: " + booking.getContactInfo());
        System.out.println("Room ID: " + booking.getRoomId());
        System.out.println("Check-in: " + dateFormat.format(booking.getCheckInDate()));
        System.out.println("Check-out: " + dateFormat.format(booking.getCheckOutDate()));
        System.out.println("Total Price: $" + String.format("%.2f", booking.getTotalPrice()));
        System.out.println("Status: " + booking.getStatus());
    }
    
    public static boolean cancelBooking(int bookingId, Scanner scanner) {
        Booking bookingToCancel = null;
        
        for (Booking booking : Main.bookings) {
            if (booking.getBookingId() == bookingId) {
                bookingToCancel = booking;
                break;
            }
        }
        
        if (bookingToCancel == null) {
            System.out.println("Booking not found with ID: " + bookingId);
            return false;
        }
        
        // Check if the booking can be canceled (e.g., not in the past)
        Date today = new Date();
        if (bookingToCancel.getCheckInDate().before(today)) {
            System.out.println("Cannot cancel a booking that has already started or completed.");
            return false;
        }
        
        System.out.println("\nBooking Details:");
        displayBookingDetails(bookingToCancel);
        
        System.out.print("\nAre you sure you want to cancel this booking? (Y/N): ");
        String confirmation = scanner.nextLine().trim().toUpperCase();
        
        if (confirmation.equals("Y")) {
            bookingToCancel.cancelBooking(); // Set status to "Cancelled"
            System.out.println("Booking cancelled successfully.");
            return true;
        } else {
            System.out.println("Cancellation aborted.");
            return false;
        }
    }
    
    public static void modifyBooking(int bookingId, Scanner scanner) {
        Booking bookingToModify = null;
        
        for (Booking booking : Main.bookings) {
            if (booking.getBookingId() == bookingId) {
                bookingToModify = booking;
                break;
            }
        }
        
        if (bookingToModify == null) {
            System.out.println("Booking not found with ID: " + bookingId);
            return;
        }
        
        // Check if the booking can be modified (e.g., not in the past)
        Date today = new Date();
        if (bookingToModify.getCheckInDate().before(today)) {
            System.out.println("Cannot modify a booking that has already started or completed.");
            return;
        }
        
        System.out.println("\nCurrent Booking Details:");
        displayBookingDetails(bookingToModify);
        
        System.out.println("\nWhat would you like to modify?");
        System.out.println("1. Booking Dates (Check-in and Check-out)");
        System.out.println("2. Room");
        System.out.println("3. Contact Information");
        System.out.println("4. Cancel");
        
        System.out.print("\nEnter your choice: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid choice. Modification cancelled.");
            return;
        }
        
        switch (choice) {
            case 1:
                modifyBookingDates(bookingId, scanner);
                break;
            case 2:
                modifyRoom(bookingToModify, scanner);
                break;
            case 3:
                modifyContactInfo(bookingToModify, scanner);
                break;
            case 4:
                System.out.println("Modification cancelled.");
                break;
            default:
                System.out.println("Invalid choice. Modification cancelled.");
                break;
        }
    }
    
    public static void modifyBookingDates(int bookingId, Scanner scanner) {
        Booking bookingToModify = null;
        
        for (Booking booking : Main.bookings) {
            if (booking.getBookingId() == bookingId) {
                bookingToModify = booking;
                break;
            }
        }
        
        if (bookingToModify == null) {
            System.out.println("Booking not found with ID: " + bookingId);
            return;
        }
        
        // Check if the booking can be modified (e.g., not in the past)
        Date today = new Date();
        if (bookingToModify.getCheckInDate().before(today)) {
            System.out.println("Cannot modify a booking that has already started or completed.");
            return;
        }
        
        // Get current dates for reference
        String currentCheckIn = dateFormat.format(bookingToModify.getCheckInDate());
        String currentCheckOut = dateFormat.format(bookingToModify.getCheckOutDate());
        
        System.out.println("\nEnter new dates (leave blank to keep current date):");
        
        // Get new check-in date
        System.out.print("Enter new Check-in Date (YYYY-MM-DD) [Current: " + currentCheckIn + "]: ");
        String newCheckInStr = scanner.nextLine().trim();
        if (newCheckInStr.isEmpty()) {
            newCheckInStr = currentCheckIn;
        }
        
        // Get new check-out date
        System.out.print("Enter new Check-out Date (YYYY-MM-DD) [Current: " + currentCheckOut + "]: ");
        String newCheckOutStr = scanner.nextLine().trim();
        if (newCheckOutStr.isEmpty()) {
            newCheckOutStr = currentCheckOut;
        }
        
        try {
            // Validate date formats
            if (!isValidDateFormat(newCheckInStr) || !isValidDateFormat(newCheckOutStr)) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
                return;
            }
            
            Date newCheckIn = dateFormat.parse(newCheckInStr);
            Date newCheckOut = dateFormat.parse(newCheckOutStr);
            
            // Validate check-in and check-out dates
            if (newCheckIn.before(today)) {
                System.out.println("Check-in date cannot be in the past.");
                return;
            }
            
            if (newCheckOut.before(newCheckIn) || newCheckOut.equals(newCheckIn)) {
                System.out.println("Check-out date must be after check-in date.");
                return;
            }
            
            // Important: Temporarily remove this booking from the list to avoid conflicts with itself
            Main.bookings.remove(bookingToModify);
            
            // Check if room is available for new dates
            boolean isRoomAvailable = !isRoomBookedForDates(bookingToModify.getRoomId(), newCheckIn, newCheckOut);
            
            // Add the booking back to the list
            Main.bookings.add(bookingToModify);
            
            if (!isRoomAvailable) {
                System.out.println("Room is not available for the selected dates.");
                return;
            }
            
            // Update dates
            bookingToModify.setCheckInDate(newCheckIn);
            bookingToModify.setCheckOutDate(newCheckOut);
            
            // Recalculate total price
            updateBookingPrice(bookingToModify);
            
            System.out.println("Booking dates updated successfully.");
            System.out.println("Updated booking details:");
            displayBookingDetails(bookingToModify);
            
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }
    
    private static void modifyRoom(Booking booking, Scanner scanner) {
        RoomManager.displayAvailableRooms();
        
        String roomId;
        do {
            System.out.print("\nEnter new Room ID (S101-S120, D201-D220, SU301-SU320): ");
            roomId = scanner.nextLine().trim().toUpperCase();
            
            if (!isValidRoomId(roomId)) {
                System.out.println("Invalid room ID format. Please use S101-S120, D201-D220, or SU301-SU320.");
            }
        } while (!isValidRoomId(roomId));
        
        Room selectedRoom = RoomManager.getRoomById(roomId);
        
        if (selectedRoom == null) {
            System.out.println("Room not found. Please enter a valid room ID.");
            return;
        }
        
        if (!selectedRoom.isAvailable() && !roomId.equals(booking.getRoomId())) {
            System.out.println("Selected room is not available.");
            return;
        }
        
        // Important: Temporarily remove this booking from the list to avoid conflicts with itself
        Main.bookings.remove(booking);
        
        // Check if room is already booked for the given dates
        boolean isRoomAvailable = !isRoomBookedForDates(roomId, booking.getCheckInDate(), booking.getCheckOutDate());
        
        // Add the booking back to the list
        Main.bookings.add(booking);
        
        if (!isRoomAvailable) {
            System.out.println("Room is already booked for the selected dates.");
            return;
        }
        
        // Update room ID
        booking.setRoomId(roomId);
        
        // Recalculate total price based on new room
        updateBookingPrice(booking);
        
        System.out.println("Room updated successfully.");
        System.out.println("Updated booking details:");
        displayBookingDetails(booking);
    }
    
    private static void modifyContactInfo(Booking booking, Scanner scanner) {
        System.out.print("Enter new contact information: ");
        String newContactInfo = scanner.nextLine().trim();
        
        if (newContactInfo.isEmpty()) {
            System.out.println("Contact information cannot be empty.");
            return;
        }
        
        booking.setContactInfo(newContactInfo);
        System.out.println("Contact information updated successfully.");
        System.out.println("Updated booking details:");
        displayBookingDetails(booking);
    }
    
    private static void updateBookingPrice(Booking booking) {
        Room room = RoomManager.getRoomById(booking.getRoomId());
        if (room != null) {
            long diffInMillies = booking.getCheckOutDate().getTime() - booking.getCheckInDate().getTime();
            int days = (int) (diffInMillies / (1000 * 60 * 60 * 24));
            double totalPrice = days * room.getPricePerNight();
            booking.setTotalPrice(totalPrice);
        }
    }
    
    public static Booking getBookingById(int bookingId) {
        for (Booking booking : Main.bookings) {
            if (booking.getBookingId() == bookingId) {
                return booking;
            }
        }
        return null;
    }
    
    public static List<Booking> searchBookingsByGuestName(String guestName) {
        List<Booking> result = new ArrayList<>();
        String searchName = guestName.toLowerCase();
        
        for (Booking booking : Main.bookings) {
            if (booking.getGuestName().toLowerCase().contains(searchName)) {
                result.add(booking);
            }
        }
        
        return result;
    }
    
    public static List<Booking> getBookingsByDateRange(Date startDate, Date endDate) {
        List<Booking> result = new ArrayList<>();
        
        for (Booking booking : Main.bookings) {
            // Bookings that overlap with the given date range
            if (!booking.getCheckOutDate().before(startDate) && 
                !booking.getCheckInDate().after(endDate)) {
                result.add(booking);
            }
        }
        
        return result;
    }
    
    public static double calculateRevenue(Date startDate, Date endDate) {
        double totalRevenue = 0;
        
        for (Booking booking : Main.bookings) {
            if (booking.getStatus().equals("Confirmed") && 
                !booking.getCheckOutDate().before(startDate) && 
                !booking.getCheckInDate().after(endDate)) {
                totalRevenue += booking.getTotalPrice();
            }
        }
        
        return totalRevenue;
    }
    
    public static void saveBookingsToFile(String fileName) {
        try (java.io.PrintWriter out = new java.io.PrintWriter(new java.io.FileWriter(fileName))) {
            for (Booking booking : Main.bookings) {
                out.println(booking.getBookingId() + "," +
                           booking.getGuestId() + "," +
                           booking.getGuestName() + "," +
                           booking.getContactInfo() + "," +
                           booking.getRoomId() + "," +
                           dateFormat.format(booking.getCheckInDate()) + "," +
                           dateFormat.format(booking.getCheckOutDate()) + "," +
                           booking.getTotalPrice() + "," +
                           booking.getStatus());
            }
            System.out.println("Bookings saved successfully to " + fileName);
        } catch (java.io.IOException e) {
            System.out.println("Error saving bookings to file: " + e.getMessage());
        }
    }
    
    public static void loadBookingsFromFile(String fileName) {
        Main.bookings.clear();
        
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 9) {
                    try {
                        int bookingId = Integer.parseInt(parts[0]);
                        String guestId = parts[1];
                        String guestName = parts[2];
                        String contactInfo = parts[3];
                        String roomId = parts[4];
                        Date checkIn = dateFormat.parse(parts[5]);
                        Date checkOut = dateFormat.parse(parts[6]);
                        double totalPrice = Double.parseDouble(parts[7]);
                        String status = parts[8];
                        
                        Booking booking = new Booking(
                            bookingId, guestId, guestName, contactInfo, 
                            roomId, checkIn, checkOut, totalPrice
                        );
                        booking.setStatus(status);
                        
                        Main.bookings.add(booking);
                    } catch (NumberFormatException | ParseException e) {
                        System.out.println("Error parsing booking record: " + line);
                    }
                }
            }
            System.out.println("Loaded " + Main.bookings.size() + " bookings from " + fileName);
        } catch (java.io.IOException e) {
            System.out.println("Error loading bookings from file: " + e.getMessage());
        }
    }
}