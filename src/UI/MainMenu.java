package UI;

import Resources.HotelResResource;
import java.util.Scanner;

public class MainMenu {

    private static final HotelResResource hotelReservationResource = new HotelResResource();
    private static final Scanner scanner = new Scanner(System.in);

    public static void displayMainMenu() {
        boolean running = true;
        while (running) {
            try {
                System.out.println("Welcome to the Hotel Reservation Application");
                System.out.println("--------------------------------------------------");
                System.out.println("1. Find and reserve a room");
                System.out.println("2. See my reservations");
                System.out.println("3. Create an Account");
                System.out.println("4. Admin Menu");
                System.out.println("5. Exit");
                System.out.println("--------------------------------------------------");
                System.out.println("Please select a number for the menu option");

                String choice = scanner.nextLine();
                switch (choice) {
                    case "1":
                        hotelReservationResource.findAndReserveRoom();
                        break;
                    case "2":
                        hotelReservationResource.viewMyReservations();
                        break;
                    case "3":
                        hotelReservationResource.createAccount();
                        break;
                    case "4":
                        AdminMenu.displayAdminMenu();
                        break;
                    case "5":
                        running = false;
                        System.out.println("Exiting application. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option, please try again.");
                }
            }catch (Exception e) { System.out.println("An unexpected error occurred: " + e.getMessage());}
        }
    }
}
