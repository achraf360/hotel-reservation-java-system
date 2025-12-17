
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Booking {
    // Relationships
    private User user;
    private Room room;

    // User fields
    private int userId;
    private double userBalance;

    // Room fields
    private int roomNumber;
    private RoomTypes roomType;
    private double roomPricePerNight;

    // Booking fields
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int nights;
    private double totalCost;
    private Date createdAt;

    public Booking(User user, Room room, LocalDate checkInDate, LocalDate checkOutDate) {
        this.user = user;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.nights = calculateNights(checkInDate, checkOutDate);
        this.totalCost = calculateTotalCost(room, nights);
        this.userId = user.getId();
        this.userBalance = user.getBalance();
        this.roomNumber = room.getRoomNumber();
        this.roomType = room.getType();
        this.roomPricePerNight = room.getPricePerNight();
        this.createdAt = new Date();
    }

    public User getUser() {
        return user;
    }
    
    public Room getRoom() {
        return room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public int getNights() {
        return nights;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public int getUserId() {
        return userId;
    }

    public double getUserBalance() {
        return userBalance;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public RoomTypes getRoomType() {
        return roomType;
    }

    public double getRoomPricePerNight() {
        return roomPricePerNight;
    }

    public Date getCreatedAt() {
        return createdAt;
    }
    
    public static Booking createBooking(User user, Room room, LocalDate checkInDate, LocalDate checkOutDate) {
        Booking booking = new Booking(user, room, checkInDate, checkOutDate);
        user.setBalance(user.getBalance() - booking.getTotalCost());
        return booking;
    }

    // Static helper methods
    public static int calculateNights(LocalDate checkInDate, LocalDate checkOutDate) {
        if (checkInDate == null || checkOutDate == null) {
            return 0;
        }
        return (int) ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }

    public static double calculateTotalCost(Room room, int nights) {
        if (room == null) {
            return 0.0;
        }
        return room.getPricePerNight() * nights;
    }

    public static boolean isRoomAvailable(LocalDate checkInDate, LocalDate checkOutDate, 
                                         LocalDate existingCheckIn, LocalDate existingCheckOut) {
        return checkOutDate.isBefore(existingCheckIn) || 
               checkInDate.isAfter(existingCheckOut) ||
               checkOutDate.isEqual(existingCheckIn);
    }
}
