import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a housekeeping task with details like timing, status and assignment
 */
public class HousekeepingTask {
    public static final String STATUS_PENDING = "Pending";
    public static final String STATUS_COMPLETE = "Complete";
    
    private String taskId;
    private String date;
    private String startTime;
    private String endTime;
    private String status;
    private String roomId;
    private String assignedTo;
    
    public HousekeepingTask() {
        this.taskId = generateTaskId();
        this.status = STATUS_PENDING;
    }
    
    // Generates unique task ID based on current timestamp
    private String generateTaskId() {
        return "T" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }
    
    // Standard getters and setters
    public String getTaskId() { 
        return taskId; }

    public String getDate() { 
        return date; }

    public void setDate(String date) {
         this.date = date; }

    public String getStartTime() { 
        return startTime; }

    public void setStartTime(String startTime) { 
        this.startTime = startTime; }

    public String getEndTime() { 
        return endTime; }

    public void setEndTime(String endTime) { 
        this.endTime = endTime; }

    public String getStatus() { 
        return status; }

    public void setStatus(String status) { 
        this.status = status; }
    public String getRoomId() { 
        return roomId; }

    public void setRoomId(String roomId) { 
        this.roomId = roomId; }

    public String getAssignedTo() { 
        return assignedTo; }
        
    public void setAssignedTo(String assignedTo) { 
        this.assignedTo = assignedTo; }
    
    // Marks task as completed
    public void markAsComplete() {
        this.status = STATUS_COMPLETE;
    }
    
    // Sets status based on numerical choice
    public void chooseStatus(int choice) {
        this.status = (choice == 1) ? STATUS_PENDING : STATUS_COMPLETE;
    }
    
    @Override
    public String toString() {
        return "Task ID: " + taskId +
               "\nDate: " + (date != null ? date : "Not set") +
               "\nTime: " + (startTime != null ? startTime : "Not set") + 
               " - " + (endTime != null ? endTime : "Not set") +
               "\nStatus: " + status +
               "\nRoom: " + (roomId != null ? roomId : "Not assigned") +
               "\nAssigned to: " + (assignedTo != null ? assignedTo : "Not assigned");
    }
}