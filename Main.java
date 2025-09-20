// Filename: Main.java

import java.util.List;
import java.util.Scanner;

/**
 * The main class that runs the application.
 * It handles all user input and displays the main menu.
 */
public class Main {
    public static void main(String[] args) {
        HotelService hotelService = new HotelService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Hotel Management System =====");
            System.out.println("1. Search for Available Rooms");
            System.out.println("2. Make a Booking");
            System.out.println("3. View All Bookings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            try {
                 choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e){
                 System.out.println("Invalid input. Please enter a number.");
                 continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter room category (Single, Double, Suite): ");
                    String category = scanner.nextLine();
                    List<Room> rooms = hotelService.searchAvailableRooms(category);
                    if (rooms.isEmpty()) {
                        System.out.println("No available rooms found in this category.");
                    } else {
                        System.out.println("\n--- Available Rooms ---");
                        for (Room room : rooms) {
                            System.out.println(room);
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter room number to book: ");
                    int roomNumber = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter your full name: ");
                    String guestName = scanner.nextLine();
                    System.out.print("Enter check-in date (DD-MM-YYYY): ");
                    String checkIn = scanner.nextLine();
                    System.out.print("Enter check-out date (DD-MM-YYYY): ");
                    String checkOut = scanner.nextLine();

                    if (hotelService.makeBooking(roomNumber, guestName, checkIn, checkOut)) {
                        System.out.println("\nBooking successful!");
                    } else {
                        System.out.println("\nBooking failed. The room is either not available or the details are incorrect.");
                    }
                    break;
                case 3:
                    hotelService.viewAllBookings();
                    break;
                case 4:
                    System.out.println("Thank you for using the system. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }
        }
    }
}