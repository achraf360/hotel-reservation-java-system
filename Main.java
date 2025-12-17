import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Service service = new Service();
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        // Create initial rooms (always available)
        service.setRoom(1, RoomTypes.STANDARD, 1000.0);
        service.setRoom(2, RoomTypes.JUNIOR, 2000.0);
        service.setRoom(3, RoomTypes.MASTER, 3000.0);
        
        System.out.println("=== Hotel Booking System ===");
        System.out.println("1. Use Mockup Data (for testing)");
        System.out.println("2. Interactive Mode (manual input)");
        System.out.print("Choose mode: ");
        
        int mode = getIntInput();
        
        if (mode == 1) {
            runMockupMode();
        } else {
            runInteractiveMode();
        }
        
        scanner.close();
    }
    
    // ******** Mockup Mode ********
    private static void runMockupMode() {
        System.out.println("\n=== Running with Mockup Data ===\n");
        
        // Create users
        service.setUser(1, 5000.0);
        service.setUser(2, 10000.0);
        
        // User 1 tries booking Room 2 from 30/06/2026 to 07/07/2026 (7 nights)
        System.out.println("--- User 1 booking Room 2 from 30/06/2026 to 07/07/2026 ---");
        LocalDate checkIn1 = LocalDate.of(2026, 6, 30);
        LocalDate checkOut1 = LocalDate.of(2026, 7, 7);
        service.bookRoom(service.findUserById(1), service.findRoomByNumber(2), checkIn1, checkOut1);

        // User 1 tries booking Room 2 from 07/07/2026 to 30/06/2026 (invalid dates)
        System.out.println("\n--- User 1 booking Room 2 from 07/07/2026 to 30/06/2026 ---");
        LocalDate checkIn2 = LocalDate.of(2026, 7, 7);
        LocalDate checkOut2 = LocalDate.of(2026, 6, 30);
        service.bookRoom(service.findUserById(1), service.findRoomByNumber(2), checkIn2, checkOut2);

        // User 1 tries booking Room 1 from 07/07/2026 to 08/07/2026 (1 night)
        System.out.println("\n--- User 1 booking Room 1 from 07/07/2026 to 08/07/2026 ---");
        LocalDate checkIn3 = LocalDate.of(2026, 7, 7);
        LocalDate checkOut3 = LocalDate.of(2026, 7, 8);
        service.bookRoom(service.findUserById(1), service.findRoomByNumber(1), checkIn3, checkOut3);

        // User 2 tries booking Room 1 from 07/07/2026 to 09/07/2026 (2 nights)
        System.out.println("\n--- User 2 booking Room 1 from 07/07/2026 to 09/07/2026 ---");
        LocalDate checkIn4 = LocalDate.of(2026, 7, 7);
        LocalDate checkOut4 = LocalDate.of(2026, 7, 9);
        service.bookRoom(service.findUserById(2), service.findRoomByNumber(1), checkIn4, checkOut4);

        // User 2 tries booking Room 3 from 07/07/2026 to 08/07/2026 (1 night)
        System.out.println("\n--- User 2 booking Room 3 from 07/07/2026 to 08/07/2026 ---");
        LocalDate checkIn5 = LocalDate.of(2026, 7, 7);
        LocalDate checkOut5 = LocalDate.of(2026, 7, 8);
        service.bookRoom(service.findUserById(2), service.findRoomByNumber(3), checkIn5, checkOut5);

        // Try to create a room with existing type and price
        System.out.println("\n--- Trying to create a duplicate Room (type and price) ---");
        service.setRoom(4, RoomTypes.STANDARD, 1000.0);

        // Update existing room (Room 1)
        System.out.println("\n--- Updating existing Room 1 ---");
        service.setRoom(1, RoomTypes.MASTER, 10000.0);

        // Create a valid new room
        System.out.println("\n--- Creating a new valid Room 4 ---");
        service.setRoom(4, RoomTypes.MASTER, 8000.0);

        // Print all data
        System.out.println("\n\n=== FINAL RESULTS ===");
        System.out.println("\n=== All Rooms and Bookings ===");
        service.printAll();
        
        System.out.println("\n=== All Users ===");
        service.printAllUsers();
    }
    
    // ******** Interactive Mode ********
    private static void runInteractiveMode() {
        System.out.println("\n=== Interactive Mode ===");
        
        boolean running = true;
        while (running) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Create User");
            System.out.println("2. Book Room");
            System.out.println("3. View All Rooms and Bookings");
            System.out.println("4. View All Users");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    createUser();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    service.printAll();
                    break;
                case 4:
                    service.printAllUsers();
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using Hotel Booking System!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    // ******** Helper Methods for Interactive Mode ********
    private static void createUser() {
        System.out.println("\n--- Create User ---");
        System.out.print("Enter User ID: ");
        int id = getIntInput();
        
        System.out.print("Enter Initial Balance: ");
        double balance = getDoubleInput();
        
        service.setUser(id, balance);
    }
    
    private static void bookRoom() {
        System.out.println("\n--- Book Room ---");
        
        // Show available rooms
        System.out.println("\nAvailable Rooms:");
        service.printAll();
        
        System.out.print("\nEnter User ID: ");
        int userId = getIntInput();
        User user = service.findUserById(userId);
        
        if (user == null) {
            System.out.println("User not found. Please create user first.");
            return;
        }
        
        System.out.print("Enter Room Number (1, 2, or 3): ");
        int roomNumber = getIntInput();
        Room room = service.findRoomByNumber(roomNumber);
        
        if (room == null) {
            System.out.println("Room not found.");
            return;
        }
        
        System.out.print("Enter Check-In Date (DD/MM/YYYY): ");
        LocalDate checkIn = getDateInput();
        
        if (checkIn == null) {
            System.out.println("Invalid date format.");
            return;
        }
        
        System.out.print("Enter Check-Out Date (DD/MM/YYYY): ");
        LocalDate checkOut = getDateInput();
        
        if (checkOut == null) {
            System.out.println("Invalid date format.");
            return;
        }
        
        service.bookRoom(user, room, checkIn, checkOut);
    }
    
    private static int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please try again: ");
            }
        }
    }
    
    private static double getDoubleInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please try again: ");
            }
        }
    }
    
    private static LocalDate getDateInput() {
        try {
            String input = scanner.nextLine().trim();
            return LocalDate.parse(input, dateFormatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}