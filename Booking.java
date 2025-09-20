// Filename: Booking.java

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single booking made by a guest.
 */
public class Booking {
    private static int nextBookingId = 1;
    private int bookingId;
    private String guestName;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    public Booking(String guestName, Room room, LocalDate checkInDate, LocalDate checkOutDate) {
        this.bookingId = nextBookingId++;
        this.guestName = guestName;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    // --- Getters ---
    public int getBookingId() { return bookingId; }
    public String getGuestName() { return guestName; }
    public Room getRoom() { return room; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return String.format("Booking ID: %-5d | Guest: %-20s | Room: %-5d (%s) | Check-in: %s | Check-out: %s",
                bookingId, guestName, room.getRoomNumber(), room.getCategory(),
                checkInDate.format(formatter), checkOutDate.format(formatter));
    }
}