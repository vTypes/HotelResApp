package Resources;

import service.CustomerService;
import service.ReservationService;
import model.IRoom;
import model.Room;
import model.FreeRoom;
import model.RoomType;

import java.util.Collection;
import java.util.Scanner;

public class AdminResource {

    private static final CustomerService customerService = CustomerService.getInstance();
    private static final ReservationService reservationService = ReservationService.getInstance();
    private static final Scanner scanner = new Scanner(System.in);

    public void viewAllCustomers() {
        customerService.getAllCustomers().forEach(System.out::println);
    }

    public void viewAllRooms() {
        // Fetch all rooms via ReservationService
        Collection<IRoom> allRooms = reservationService.getAllRooms();

        if (allRooms.isEmpty()) {
            System.out.println("No rooms available.");
        } else {
            for (IRoom room : allRooms) {
                System.out.println(room);
            }
        }
    }

    public void addRoom() {
        try {
            System.out.println("Enter room number:");
            String roomNumber = scanner.nextLine();

            // Loop until a valid price is entered
            Double price = null;
            while (price == null) {
                System.out.println("Enter price per night (enter 0 if free room):");
                String priceInput = scanner.nextLine();

                // Try to parse the price and handle any invalid input
                try {
                    price = Double.parseDouble(priceInput); // Attempt to parse the price
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid numeric value for the price.");
                    // Continue the loop as price remains null
                }
            }

            // Loop until a valid room type is entered
            RoomType roomType = null;
            while (roomType == null) {
                System.out.println("Enter room type (SINGLE/DOUBLE):");
                try {
                    roomType = RoomType.valueOf(scanner.nextLine().trim().toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid room type. Please enter SINGLE or DOUBLE.");
                    // Continue the loop as roomType remains null
                }
            }

            // Create the room based on whether it's a free room or a paid room
            IRoom room = (price == 0.0) ? new FreeRoom(roomNumber, roomType) : new Room(roomNumber, price, roomType);
            reservationService.addRoom(room);
            System.out.println("Room added successfully.");

        } catch (Exception e) {
            // Catch any unexpected errors to ensure no unhandled exceptions occur
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    public void viewAllReservations() {
        reservationService.printAllReservation();
    }

    public void populateTestData() {
        customerService.addCustomer("test1@domain.com", "Test1", "User1");
        customerService.addCustomer("test2@domain.com", "Test2", "User2");
        reservationService.addRoom(new Room("101", 100.0, RoomType.SINGLE));
        reservationService.addRoom(new FreeRoom("102", RoomType.DOUBLE));
        System.out.println("Test data populated.");
    }
}