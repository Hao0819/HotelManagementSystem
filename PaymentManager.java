import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class PaymentManager {
    // Remove the static paymentRecords list since we'll use Main.payments
    private static List<Payment> paymentRecords = new ArrayList<>();

    // Add getter method for payment records
    public static List<Payment> getPaymentRecords() {
        return Main.payments;
    }

    public static void processPayment(String guestId, Scanner scanner, List<Booking> bookings, List<Payment> payments) {
        System.out.println("\nDebug: Checking bookings for guest " + guestId);
        System.out.println("Total bookings in system: " + bookings.size());

        List<Booking> pendingBookings = getPendingBookings(guestId, bookings);

        if (pendingBookings.isEmpty()) {
            System.out.println("No pending bookings found. Possible reasons:");
            System.out.println("1. No bookings exist for this guest");
            System.out.println("2. All bookings are already paid");
            System.out.println("3. All bookings are cancelled");
            System.out.println("4. All bookings have past check-in dates");

            // Display all bookings for this guest for debugging
            System.out.println("\nAll bookings for this guest:");
            boolean foundAny = false;
            for (Booking booking : bookings) {
                if (booking.getGuestId().equals(guestId)) {
                    System.out.println("Booking ID: " + booking.getBookingId() +
                            ", Status: " + booking.getStatus() +
                            ", Check-in: " + booking.getCheckInDate() +
                            ", Amount: RM" + booking.getTotalPrice());
                    foundAny = true;
                }
            }
            if (!foundAny) {
                System.out.println("No bookings found for this guest ID.");
            }
            return;
        }

        System.out.println("\nPending Bookings: ");
        System.out.printf("%-11s %-8s %-10s", "Booking ID", "Room ID", "Amount(RM)");
        for (Booking booking : pendingBookings) {
            System.out.printf("\n%-11s %-8s %-10s",
                    booking.getBookingId(),
                    booking.getRoomId(),
                    booking.getTotalPrice());
        }

        System.out.print("\nEnter Booking ID to pay: ");
        String bookingIdStr = scanner.nextLine().trim();

        // Convert string to int since Booking uses int for bookingId
        int bookingId;
        try {
            bookingId = Integer.parseInt(bookingIdStr);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Booking ID format.");
            return;
        }

        Booking selectedBooking = getBookingById(bookingId, bookings);

        if (selectedBooking == null || !selectedBooking.getGuestId().equals(guestId)) {
            System.out.println("Invalid Booking ID or this booking doesn't belong to you.");
            return;
        }

        if (!selectedBooking.getStatus().equals("Confirmed")) {
            System.out.println("This booking is already paid or cancelled.");
            return;
        }

        System.out.println("Amount to pay: RM" + selectedBooking.getTotalPrice());
        // Automatically generate payment ID instead of asking for input
        String paymentId = generatePaymentId(payments);
        System.out.println("Payment ID: " + paymentId);

        String paymentMethod;
        while (true) {
            System.out.println("Choose a Payment Method : ");
            System.out.println("1. Credit card");
            System.out.println("2. Debit card");
            System.out.println("3. Cash");
            System.out.println("4. E-wallet");
            System.out.print("Enter your choice (1-4) : ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Error: Please select a payment method");
            } else {
                switch (input) {
                    case "1":
                        paymentMethod = "Credit card";
                        break;
                    case "2":
                        paymentMethod = "Debit card";
                        break;
                    case "3":
                        paymentMethod = "Cash";
                        break;
                    case "4":
                        paymentMethod = "E-wallet";
                        break;
                    default:
                        System.out.println("Error: Invalid choice. Please enter a number between 1-4");
                        continue;
                }
                break;
            }
        }


        // Create payment record
        Payment payment = new Payment(
                paymentId,
                String.valueOf(selectedBooking.getBookingId()),
                guestId,
                selectedBooking.getTotalPrice(),
                paymentMethod,
                "Completed"
        );

        // Add payment to records
        payments.add(payment);

        // Update booking status
        selectedBooking.setStatus("Paid");

        System.out.println("Payment recorded successfully!");
    }

    // New method to update payment status (e.g., for refunds)
    public static boolean updatePaymentStatus(String paymentId, String newStatus) {
        for (Payment payment : Main.payments) {
            if (payment.getPaymentId().equals(paymentId)) {
                payment.setTransactionStatus(newStatus);
                System.out.println("Payment status updated successfully.");
                return true;
            }
        }
        System.out.println("Payment not found.");
        return false;
    }

    // New method to delete a payment record
    public static boolean deletePayment(String paymentId) {
        for (Payment payment : Main.payments) {
            if (payment.getPaymentId().equals(paymentId)) {
                if (payment.getTransactionStatus().equals("Completed")) {
                    System.out.println("Cannot delete a completed payment.");
                    return false;
                }
                Main.payments.remove(payment);
                System.out.println("Payment record deleted successfully.");
                return true;
            }
        }
        System.out.println("Payment not found.");
        return false;
    }

    public static List<Booking> getPendingBookings(String guestId, List<Booking> bookings) {
        List<Booking> pendingBookings = new ArrayList<>();
        Date today = new Date();

        for (Booking booking : bookings) {
            if (booking.getGuestId().equals(guestId) &&
                    booking.getStatus().equals("Confirmed") &&
                    !booking.getCheckInDate().before(today)) {
                pendingBookings.add(booking);
            }
        }
        return pendingBookings;
    }

    public static Booking getBookingById(int bookingId, List<Booking> bookings) {
        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                return booking;
            }
        }
        return null;
    }

    public static void displayPaymentRecords(String guestId, List<Payment> payments) {
        System.out.println("+================================================================+");
        System.out.println("+=                    View Payment Record                       =+");
        System.out.println("+================================================================+");
        System.out.println("Payment ID Customer ID Booking ID Amount   Method       Status");
        boolean found = false;

        for (Payment payment : payments) {
            if (payment.getGuestId().equals(guestId)) {
                System.out.println(payment);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No payment records found.");
        }
    }

    private static String generatePaymentId(List<Payment> payments) {
        int nextId = payments.isEmpty() ? 1 : payments.size() + 1;
        return "PAY" + String.format("%04d", nextId);
    }
}