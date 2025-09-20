// Filename: Room.java

/**
 * Represents a single hotel room.
 * This is a model class (POJO) to hold room data.
 */
public class Room {
    private int roomNumber;
    private String category; // e.g., "Single", "Double", "Suite"
    private double price;
    private boolean isAvailable;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isAvailable = true; // All rooms are initially available
    }

    // --- Getters and Setters ---
    public int getRoomNumber() { return roomNumber; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return String.format("Room #%-5d | Category: %-10s | Price: Rs. %.2f/night | Available: %s",
                roomNumber, category, price, (isAvailable ? "Yes" : "No"));
    }
}