public class Room {
    private String roomId;
    private String roomType;
    private double pricePerNight;
    private boolean available;

    public Room(String roomId, String roomType, double pricePerNight, boolean available){
        this.roomId = roomId;
        this.roomType= roomType;
        this.pricePerNight = pricePerNight;
        this.available = available;
    }

    public boolean isAvailable(){
        return available;
    }

    public void setAvailable(boolean available){
        this.available = available;
    }
    public String getRoomId() {
        return roomId;
    }

    public String getRoomType(){
        return roomType;
    }


    public double getPricePerNight(){
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-20s %-21s %-10s", 
                roomId, roomType,pricePerNight, available);
    }    

}
 