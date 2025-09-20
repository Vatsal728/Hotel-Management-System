// Filename: HotelService.java

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages all hotel operations, acting as the central service layer.
 * This class demonstrates encapsulation by holding the lists of rooms and bookings.
 */
public class HotelService {
    private List<Room> rooms;
    private List<Booking> bookings;

    public HotelService() {
        this.rooms = new ArrayList<>();
        this.bookings = new ArrayList<>();
        initializeRooms(); // Add default rooms when the hotel is created
    }

    /** Populates the hotel with a default set of rooms. */
    private void initializeRooms() {
        rooms.add(new Room(101, "Single", 2500.00));
        rooms.add(new Room(102, "Single", 2500.00));
        rooms.add(new Room(201, "Double", 4000.00));
        rooms.add(new Room(202, "Double", 4000.00));
        rooms.add(new Room(301, "Suite", 7500.00));
    }

    /** Searches for available rooms of a specific category. */
    public List<Room> searchAvailableRooms(String category) {
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.getCategory().equalsIgnoreCase(category) && room.isAvailable()) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

    /** Makes a booking for a guest in a specific room. */
    public boolean makeBooking(int roomNumber, String guestName, String checkInStr, String checkOutStr) {
        Room roomToBook = null;
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && room.isAvailable()) {
                roomToBook = room;
                break;
            }
        }

        if (roomToBook != null) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                LocalDate checkInDate = LocalDate.parse(checkInStr, formatter);
                LocalDate checkOutDate = LocalDate.parse(checkOutStr, formatter);

                if (checkOutDate.isAfter(checkInDate)) {
                    Booking newBooking = new Booking(guestName, roomToBook, checkInDate, checkOutDate);
                    bookings.add(newBooking);
                    roomToBook.setAvailable(false);
                    return true;
                } else {
                     System.out.println("Error: Check-out date must be after check-in date.");
                     return false;
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid date format. Please use DD-MM-YYYY.");
                return false;
            }
        }
        return false; // Room not found or not available
    }

    /** Displays all current bookings. */
    public void viewAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings have been made yet.");
        } else {
            System.out.println("\n--- All Current Bookings ---");
            for (Booking booking : bookings) {
                System.out.println(booking);
            }
        }
    }
}