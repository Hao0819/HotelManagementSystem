public class Guest extends Person {
    private String checkInDate;
    private String checkOutDate;
    

    // Full constructor with check-in and check-out dates
    public Guest(String id, String name, String contactInfo, String checkInDate, String checkOutDate) {
        super(id, name, contactInfo);
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    // Basic constructor for registration
    public Guest(String id, String name, String contactInfo) {
        super(id, name, contactInfo);
        this.checkInDate = "";
        this.checkOutDate = "";
    }

    

    // Getters and setters
    public String getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

  

    // Implementation of abstract method (polymorphism)
    @Override
    public String getDetails() {
        return "Guest ID: " + getId() +
                "\nName: " + getName() +
                "\nContact: " + getContactInfo() +
                "\nCheck-in Date: " + checkInDate +
                "\nCheck-out Date: " + checkOutDate;
    }

    @Override
    public String toString() {
        return "Guest ID: " + getId() + ", Name: " + getName() + ", Contact: " + getContactInfo();
    }
}
