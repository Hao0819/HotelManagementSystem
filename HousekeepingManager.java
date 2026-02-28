import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Manages all housekeeping operations including CRUD for tasks
 */
public class HousekeepingManager {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static ArrayList<HousekeepingTask> taskList = new ArrayList<>();
    private static Scanner scanner = EmployeeManager.getScanner();
    
    // Initialize with sample tasks
    static {
        addSampleTasks();
    }
    
    // Adds demo tasks for testing
    private static void addSampleTasks() {
        HousekeepingTask task1 = new HousekeepingTask();
        task1.setDate(LocalDate.now().format(DATE_FORMATTER));
        task1.setStartTime("08:00");
        task1.setEndTime("10:00");
        task1.setRoomId("101");
        task1.setAssignedTo("E001");
        taskList.add(task1);
        
        HousekeepingTask task2 = new HousekeepingTask();
        task2.setDate(LocalDate.now().format(DATE_FORMATTER));
        task2.setStartTime("13:00");
        task2.setEndTime("15:00");
        task2.setRoomId("202");
        task2.setAssignedTo("E002");
        task2.markAsComplete();
        taskList.add(task2);
    }
    
    // Displays all tasks
    public static void viewAllTasks() {
        System.out.println("\n===== All Housekeeping Tasks =====");
        
        if (taskList.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        
        for (int i = 0; i < taskList.size(); i++) {
            System.out.println("\nTask #" + (i + 1));
            System.out.println(taskList.get(i));
            System.out.println("----------------------------------------");
        }
        
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    // Adds new task with user input
    public static void addTask() {
        System.out.println("\n===== Add New Housekeeping Task =====");
        
        HousekeepingTask newTask = new HousekeepingTask();
        
        collectDateInput(newTask);
        collectStartTimeInput(newTask);
        collectEndTimeInput(newTask);
        collectRoomInput(newTask);
        collectAssignedToInput(newTask);
        collectStatusInput(newTask);
        
        taskList.add(newTask);
        System.out.println("\nTask added successfully!");
        System.out.println(newTask);
        
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    // Modifies existing task
    public static void modifyTask() {
        System.out.println("\n===== Modify Housekeeping Task =====");
        
        if (taskList.isEmpty()) {
            System.out.println("No tasks available to modify.");
            System.out.print("\nPress Enter to continue...");
            scanner.nextLine();
            return;
        }
        
        System.out.println("Available tasks:");
        for (int i = 0; i < taskList.size(); i++) {
            HousekeepingTask task = taskList.get(i);
            System.out.println((i + 1) + ". " + task.getTaskId() + " - " + task.getDate() + 
                              " (" + task.getStartTime() + " to " + task.getEndTime() + ") - " + task.getStatus());
        }
        
        System.out.print("\nEnter task number to modify (1-" + taskList.size() + "): ");
        int taskIndex = getMenuChoice(1, taskList.size()) - 1;
        
        HousekeepingTask selectedTask = taskList.get(taskIndex);
        System.out.println("\nModifying Task:");
        System.out.println(selectedTask);
        
        System.out.println("\nWhat would you like to modify?");
        System.out.println("1. Date");
        System.out.println("2. Start Time");
        System.out.println("3. End Time");
        System.out.println("4. Room");
        System.out.println("5. Assigned Employee");
        System.out.println("6. Status");
        System.out.println("7. All Fields");
        System.out.print("Enter your choice (1-7): ");
        
        int modifyChoice = getMenuChoice(1, 7);
        
        switch (modifyChoice) {
            case 1: collectDateInput(selectedTask); break;
            case 2: collectStartTimeInput(selectedTask); break;
            case 3: collectEndTimeInput(selectedTask); break;
            case 4: collectRoomInput(selectedTask); break;
            case 5: collectAssignedToInput(selectedTask); break;
            case 6: collectStatusInput(selectedTask); break;
            case 7: 
                collectDateInput(selectedTask);
                collectStartTimeInput(selectedTask);
                collectEndTimeInput(selectedTask);
                collectRoomInput(selectedTask);
                collectAssignedToInput(selectedTask);
                collectStatusInput(selectedTask);
                break;
        }
        
        System.out.println("\nTask modified successfully!");
        System.out.println(selectedTask);
        
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    // Deletes selected task
    public static void deleteTask() {
        System.out.println("\n===== Delete Housekeeping Task =====");
        
        if (taskList.isEmpty()) {
            System.out.println("No tasks available to delete.");
            System.out.print("\nPress Enter to continue...");
            scanner.nextLine();
            return;
        }
        
        System.out.println("Available tasks:");
        for (int i = 0; i < taskList.size(); i++) {
            HousekeepingTask task = taskList.get(i);
            System.out.println((i + 1) + ". " + task.getTaskId() + " - " + task.getDate() + 
                              " (" + task.getStartTime() + " to " + task.getEndTime() + ") - " + task.getStatus());
        }
        
        System.out.print("\nEnter task number to delete (1-" + taskList.size() + "): ");
        int taskIndex = getMenuChoice(1, taskList.size()) - 1;
        
        HousekeepingTask selectedTask = taskList.get(taskIndex);
        System.out.println("\nTask to delete:");
        System.out.println(selectedTask);
        
        boolean validResponse = false;
        while (!validResponse) {
            System.out.print("\nAre you sure you want to delete this task? (y/n): ");
            String response = scanner.nextLine().trim();
            
            if (response.equalsIgnoreCase("y") || response.equalsIgnoreCase("yes")) {
                validResponse = true;
                taskList.remove(taskIndex);
                System.out.println("Task deleted successfully!");
            } else if (response.equalsIgnoreCase("n") || response.equalsIgnoreCase("no")) {
                validResponse = true;
                System.out.println("Deletion cancelled.");
            } else {
                System.out.println("Invalid input. Please enter 'y' or 'n'.");
            }
        }
        
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    // Helper method to get valid menu choice
    private static int getMenuChoice(int min, int max) {
        int choice = -1;
        boolean valid = false;
        
        while (!valid) {
            try {
                String input = scanner.nextLine().trim();
                choice = Integer.parseInt(input);
                
                if (choice >= min && choice <= max) {
                    valid = true;
                } else {
                    System.out.print("Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
        
        return choice;
    }
    
    // Collects and validates date input
    private static void collectDateInput(HousekeepingTask task) {
        System.out.println("\nCurrent date: " + task.getDate());
        boolean validDate = false;
        while (!validDate) {
            System.out.print("Enter date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            
            if (dateInput.isEmpty()) {
                System.out.println("Date input is required. Please enter a date.");
            } else {
                try {
                    LocalDate.parse(dateInput, DATE_FORMATTER);
                    task.setDate(dateInput);
                    validDate = true;
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid date format. Please use yyyy-MM-dd format.");
                }
            }
        }
    }
    
    // Collects and validates start time input
    private static void collectStartTimeInput(HousekeepingTask task) {
        boolean validTime = false;
        while (!validTime) {
            System.out.print("Enter start time (HH:mm): ");
            String startTime = scanner.nextLine().trim();
            
            if (startTime.isEmpty()) {
                System.out.println("Start time is required. Please enter a time.");
            } else {
                try {
                    LocalTime.parse(startTime, TIME_FORMATTER);
                    task.setStartTime(startTime);
                    validTime = true;
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid time format. Please use HH:mm format (e.g., 09:30).");
                }
            }
        }
    }
    
    // Collects and validates end time input
    private static void collectEndTimeInput(HousekeepingTask task) {
        boolean validTime = false;
        while (!validTime) {
            System.out.print("Enter end time (HH:mm): ");
            String endTime = scanner.nextLine().trim();
            
            if (endTime.isEmpty()) {
                System.out.println("End time is required. Please enter a time.");
            } else {
                try {
                    LocalTime parsedEndTime = LocalTime.parse(endTime, TIME_FORMATTER);
                    
                    if (task.getStartTime() != null) {
                        LocalTime parsedStartTime = LocalTime.parse(task.getStartTime(), TIME_FORMATTER);
                        
                        if (parsedEndTime.isAfter(parsedStartTime)) {
                            task.setEndTime(endTime);
                            validTime = true;
                        } else {
                            System.out.println("End time must be after start time (" + task.getStartTime() + ").");
                        }
                    } else {
                        task.setEndTime(endTime);
                        validTime = true;
                    }
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid time format. Please use HH:mm format (e.g., 10:45).");
                }
            }
        }
    }
    
    // Collects room ID input
    private static void collectRoomInput(HousekeepingTask task) {
        System.out.print("Enter room ID: ");
        String roomId = scanner.nextLine().trim();
        task.setRoomId(roomId.isEmpty() ? null : roomId);
    }
    
    // Collects assigned employee input
    private static void collectAssignedToInput(HousekeepingTask task) {
        System.out.print("Assign to employee ID: ");
        String assignedTo = scanner.nextLine().trim();
        task.setAssignedTo(assignedTo.isEmpty() ? null : assignedTo);
    }
    
    // Collects and validates status input
    private static void collectStatusInput(HousekeepingTask task) {
        System.out.println("\nCurrent status: " + task.getStatus());
        System.out.println("Select status:");
        System.out.println("1. " + HousekeepingTask.STATUS_PENDING);
        System.out.println("2. " + HousekeepingTask.STATUS_COMPLETE);
        System.out.print("Enter choice (1 or 2): ");
        
        boolean validInput = false;
        while (!validInput) {
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Status selection required. Please enter 1 or 2:");
            } else {
                try {
                    int statusChoice = Integer.parseInt(input);
                    if (statusChoice == 1 || statusChoice == 2) {
                        task.chooseStatus(statusChoice);
                        validInput = true;
                    } else {
                        System.out.println("Invalid choice. Please enter 1 or 2:");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter 1 or 2:");
                }
            }
        }
    }
}