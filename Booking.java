import java.text.SimpleDateFormat;
import java.util.Date;

public class Booking {
    private int bookingId;
    private String guestId;
    private String guestName;
    private String contactInfo;
    private String roomId;
    private Date checkInDate;
    private Date checkOutDate;
    private double totalPrice;
    private String status;
    
    // Constructors
    public Booking() {
        this.status = "Pending";
    }
    
    public Booking(int bookingId, String guestId, String guestName, String contactInfo, 
                  String roomId, Date checkInDate, Date checkOutDate, double totalPrice) {
        this.bookingId = bookingId;
        this.guestId = guestId;
        this.guestName = guestName;
        this.contactInfo = contactInfo;
        this.roomId = roomId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
        this.status = "Pending";
    }
    
    public Booking(int bookingId, String guestId, String guestName, String contactInfo, 
                  String roomId, Date checkInDate, Date checkOutDate, double totalPrice, String status) {
        this.bookingId = bookingId;
        this.guestId = guestId;
        this.guestName = guestName;
        this.contactInfo = contactInfo;
        this.roomId = roomId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }
    
    // Getters
    public int getBookingId() { 
        return bookingId; }

    public String getGuestId() { 
        return guestId; }

    public String getGuestName() { 
        return guestName; }

    public String getContactInfo() { 
        return contactInfo; }

    public String getRoomId() { 
        return roomId; }

    public Date getCheckInDate() { 
        return checkInDate; }

    public Date getCheckOutDate() { 
        return checkOutDate; }

    public double getTotalPrice() { 
        return totalPrice; }
        
    public String getStatus() { 
        return status; }
    
    // Setters
    public void setBookingId(int bookingId) { 
        this.bookingId = bookingId; }

    public void setGuestId(String guestId) { 
        this.guestId = guestId; }

    public void setGuestName(String guestName) { 
        this.guestName = guestName; }

    public void setContactInfo(String contactInfo) { 
        this.contactInfo = contactInfo; }

    public void setRoomId(String roomId) { 
        this.roomId = roomId; }

    public void setCheckInDate(Date checkInDate) { 
        this.checkInDate = checkInDate; }

    public void setCheckOutDate(Date checkOutDate) { 
        this.checkOutDate = checkOutDate; }

    public void setTotalPrice(double totalPrice) { 
        this.totalPrice = totalPrice; }

    public void setStatus(String status) { 
        this.status = status; }
    
    // Business methods
    public void confirmBooking() {
        this.status = "Confirmed";
    }
    
    public void cancelBooking() {
        this.status = "Cancelled";
    }
    
    public void checkIn() {
        this.status = "Checked In";
    }
    
    public void checkOut() {
        this.status = "Completed";
    }
    
    public int calculateStayDuration() {
        long difference = checkOutDate.getTime() - checkInDate.getTime();
        return (int) (difference / (1000 * 60 * 60 * 24));
    }
    
    @Override
    public String toString() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return String.format("Booking ID: %d, Guest: %s (%s), Room ID: %s, " +
                           "Check-in: %s, Check-out: %s, " +
                           "Total: $%.2f, Status: %s",
                           bookingId, guestName, contactInfo, roomId,
                           dateFormat.format(checkInDate), dateFormat.format(checkOutDate),
                           totalPrice, status);
    }
}