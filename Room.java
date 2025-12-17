
import java.util.Date;

public class Room {
    private int roomNumber;
    private RoomTypes type;
    private double pricePerNight;
    private Date createdAt;

    public Room(RoomTypes type, double pricePerNight, int roomNumber) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.createdAt = new Date();
    }

    
    public int getRoomNumber() {
        return roomNumber;
    }

    public RoomTypes getType() {
        return type;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setType(RoomTypes type) {
        this.type = type;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
}
