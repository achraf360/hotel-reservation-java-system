
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Service {
    private List<Room> rooms = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    // Find user by ID
    public User findUserById(int id) {
        return users.stream()
            .filter(u -> u.getId() == id)
            .findFirst()
            .orElse(null);
    }

    // Find room by room number
    public Room findRoomByNumber(int roomNumber) {
        return rooms.stream()
            .filter(r -> r.getRoomNumber() == roomNumber)
            .findFirst()
            .orElse(null);
    }

    // Create or update room
    void setRoom(int roomNumber, RoomTypes type, double pricePerNight) {
        try {
            // Validate inputs
            if (roomNumber <= 0) {
                throw new IllegalArgumentException("Room number must be positive.");
            }
            if (pricePerNight <= 0) {
                throw new IllegalArgumentException("Price per night must be positive.");
            }

            // Check for duplicate room type and price combination
            if(rooms.stream().anyMatch(r -> r.getType().equals(type.getDisplayName()) && r.getPricePerNight() == pricePerNight)){
                throw new IllegalArgumentException("Cannot create more than 1 room of type: " + type.getDisplayName() + " and price: " + pricePerNight);
            }

            // Check for duplicate room number and update if exists
            if (rooms.stream().anyMatch(r -> r.getRoomNumber() == roomNumber)) {
                Room existingRoom = findRoomByNumber(roomNumber);
                existingRoom.setType(type);
                existingRoom.setPricePerNight(pricePerNight);
                System.out.println("Room updated with number: " + roomNumber + ", new type: " + type.getDisplayName() + ", new price per night: " + pricePerNight);
                return;
            }

            // Create and add room
            Room room = new Room(type, pricePerNight, roomNumber);
            rooms.add(room);
            System.out.println("Room created with number: " + roomNumber + ", type: " + type.getDisplayName() + ", price per night: " + pricePerNight);
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating room: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error creating room: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Create or update user
    void setUser(int id, double initialBalance) {
        try {
            // Validate inputs
            if (id <= 0) {
                throw new IllegalArgumentException("User ID must be positive.");
            }
            if (initialBalance < 0) {
                throw new IllegalArgumentException("Initial balance cannot be negative.");
            }

            // Check for duplicate user ID
            if (users.stream().anyMatch(u -> u.getId() == id)) {
                User existingUser = findUserById(id);
                existingUser.setBalance(initialBalance);
                System.out.println("User updated with ID: " + id + ", new balance: " + initialBalance);
                return;
            }

            // Create and add user
            User user = new User(id, initialBalance);
            users.add(user);
            System.out.println("User created with ID: " + id);
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating user: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error creating user: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Book room
    void bookRoom(User user, Room room, LocalDate checkInDate, LocalDate checkOutDate) {
        try {
            // Validate inputs
            if (user == null) {
                throw new IllegalArgumentException("User cannot be null.");
            }
            if (room == null) {
                throw new IllegalArgumentException("Room cannot be null.");
            }
            if (checkInDate == null || checkOutDate == null) {
                throw new IllegalArgumentException("Check-in and check-out dates cannot be null.");
            }
            if (checkOutDate.isBefore(checkInDate) || checkOutDate.isEqual(checkInDate)) {
                throw new IllegalArgumentException("Check-out date must be after check-in date.");
            }

            // Calculate nights and total cost
            int nights = Booking.calculateNights(checkInDate, checkOutDate);
            double totalCost = Booking.calculateTotalCost(room, nights);

            // Check balance
            if (user.getBalance() < totalCost) {
                System.out.println("Insufficient balance for booking. Required: " + totalCost + ", Available: " + user.getBalance());
                return;
            }

            // Check room availability for this specific room
            boolean isAvailable = bookings.stream()
                .filter(b -> b.getRoom().getRoomNumber() == room.getRoomNumber())
                .allMatch(b -> Booking.isRoomAvailable(checkInDate, checkOutDate, b.getCheckInDate(), b.getCheckOutDate()));

            if (!isAvailable) {
                System.out.println("Room is not available for the selected dates.");
                return;
            }

            // Proceed with booking
            Booking booking = Booking.createBooking(user, room, checkInDate, checkOutDate);
            bookings.add(booking);
            System.out.println("Booking successful for " + nights + " nights. Total cost: " + totalCost);

        } catch (IllegalArgumentException e) {
            System.out.println("Booking error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error during booking: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Print all rooms and bookings
    void printAll(){
        // Sort rooms and bookings by creation date descending
        rooms.sort((r1, r2) -> r2.getCreatedAt().compareTo(r1.getCreatedAt()));
        bookings.sort((b1, b2) -> b2.getCreatedAt().compareTo(b1.getCreatedAt()));

        // Print rooms
        for(Room room : rooms){
            System.out.println("Room - Number: " + room.getRoomNumber() + 
                               ", Type: " + room.getType().getDisplayName() + 
                               ", Price per Night: " + room.getPricePerNight());
        }

        // Print bookings
        for(Booking booking : bookings){
            System.out.println("Booking - User : (User ID: " + booking.getUserId() + ", User Balance: " + booking.getUserBalance() + "), " +
                               "Room : (Room Number: " + booking.getRoomNumber() + ", Room Type: " + booking.getRoomType().getDisplayName() + ", Price per Night: " + booking.getRoomPricePerNight() + "), " +
                               "Nights: " + booking.getNights() + ", Check-In: " + booking.getCheckInDate() + ", Check-Out: " + booking.getCheckOutDate() + ", Total Cost: " + booking.getTotalCost());
        }
    }
    
    // Print all users
    void printAllUsers(){
        // Sort users by creation date descending
        users.sort((u1, u2) -> u2.getCreatedAt().compareTo(u1.getCreatedAt()));

        // Print users
        for(User user : users){
            System.out.println("User - ID: " + user.getId() + 
                               ", Balance: " + user.getBalance());
        }
    }
}
