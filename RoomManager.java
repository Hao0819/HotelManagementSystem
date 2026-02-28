import java.util.ArrayList;
import java.util.List;

public class RoomManager {
    private static List<Room> rooms = new ArrayList<>();

    // Initialize rooms
    public static void initializeRooms() {
        // Create rooms if the list is empty
        if (rooms.isEmpty()) {
            // Single rooms (S101-S120)
            for (int i = 101; i <= 120; i++) {
                rooms.add(new Room("S" + i, "Single", 100.00, true));
            }

            // Double rooms (D201-D220)
            for (int i = 201; i <= 220; i++) {
                rooms.add(new Room("D" + i, "Double", 150.00, true));
            }

            // Suite rooms (SU301-SU320)
            for (int i = 301; i <= 320; i++) {
                rooms.add(new Room("SU" + i, "Suite", 250.00, true));
            }
        }
    }

    public static List<Room> getAllRooms() {
        return rooms;
    }

    public static void displayAvailableRooms() {
        // Table header
        System.out.println("\n+====================================================================+");
        System.out.println("|                      AVAILABLE ROOMS LISTING                       |");
        System.out.println("+============+===================+===================+===============+");
        System.out.println("| Room ID    | Type              | Price/Night (RM)  | Status        |");
        System.out.println("+============+===================+===================+===============+");
    
        boolean foundAvailable = false;
        
        // Print available rooms
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.printf("| %-10s | %-17s | %-17.2f | %-13s |\n",
                    room.getRoomId(),
                    room.getRoomType(),
                    room.getPricePerNight(),
                    room.isAvailable() ? "Available" : "Booked");
                foundAvailable = true;
            }
        }
    
        // Footer
        if (foundAvailable) {
            System.out.println("+============+===================+===================+===============+");
            System.out.printf("| %-58s %6s  |\n", "Total available rooms:", getAvailableRoomsCount());
            System.out.println("+====================================================================+");
        } else {
            System.out.println("|                   NO ROOMS CURRENTLY AVAILABLE                       |");
            System.out.println("+======================================================================+");
        }
    }
    
    private static int getAvailableRoomsCount() {
        int count = 0;
        for (Room room : rooms) {
            if (room.isAvailable()) count++;
        }
        return count;
    }

    public static void displayRoomsByType(String type) {
        System.out.println("\n" + type + " Rooms:");
        boolean found = false;

        for (Room room : rooms) {
            if (room.getRoomType().equalsIgnoreCase(type) && room.isAvailable()) {
                System.out.println(room);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available " + type + " rooms found.");
        }
    }

    public static Room getRoomById(String roomId) {
        for (Room room : rooms) {
            if (room.getRoomId().equals(roomId)) {
                return room;
            }
        }
        return null;
    }

    public static void updateRoomAvailability(String roomId, boolean available) {
        Room room = getRoomById(roomId);
        if (room != null) {
            room.setAvailable(available);
            System.out.println("Room " + roomId + " availability updated to: " + 
                          (available ? "Available" : "Not Available"));
    } else {
        System.out.println("Room not found, cannot update availability.");
    }
        }
    

    // New method to update room price
    public static void updateRoomPrice(String roomId, double newPrice) {
        Room room = getRoomById(roomId);
        if (room != null) {
            room.setPricePerNight(newPrice);
            System.out.println("Room price updated successfully.");
        } else {
            System.out.println("Room not found.");
        }
    }

    // New method to delete a room
    public static boolean deleteRoom(String roomId) {
        Room room = getRoomById(roomId);
        if (room != null) {
            if (!room.isAvailable()) {
                System.out.println("Cannot delete a room that is currently booked.");
                return false;
            }
            rooms.remove(room);
            System.out.println("Room deleted successfully.");
            return true;
        }
        System.out.println("Room not found.");
        return false;
    }

    // New method to add a new room
    public static boolean addNewRoom(String roomId, String roomType, double pricePerNight) {
    // Check if room ID already exists
    if (getRoomById(roomId) != null) {
        System.out.println("Room ID already exists.");
        return false;
    }

    // Validate price is reasonable
    if (pricePerNight <= 0) {
        System.out.println("Price must be greater than zero.");
        return false;
    }

    // Add new room (no longer restricting room type)
    rooms.add(new Room(roomId, roomType, pricePerNight, true));
    System.out.println("New room added successfully.");
    System.out.println("Added: Room ID: " + roomId + ", Type: " + roomType + ", Price: " + pricePerNight);
    return true;
}

}