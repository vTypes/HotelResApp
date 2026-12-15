package UI;
import Resources.AdminResource;
import java.util.Scanner;

public class AdminMenu {

    private static final AdminResource adminResource = new AdminResource();  // Create an instance
    private static final Scanner scanner = new Scanner(System.in);

    public static void displayAdminMenu() {
        boolean adminRunning = true;
        while (adminRunning) {
            try {
                System.out.println("Admin Menu:");
                System.out.println("1. View All Customers");
                System.out.println("2. View All Rooms");
                System.out.println("3. Add Room");
                System.out.println("4. View All Reservations");
                System.out.println("5. Populate with Test Data");
                System.out.println("6. Go Back to Main Menu");

                String adminChoice = scanner.nextLine();
                switch (adminChoice) {
                    case "1":
                        adminResource.viewAllCustomers();
                        break;
                    case "2":
                        adminResource.viewAllRooms();
                        break;
                    case "3":
                        adminResource.addRoom();
                        break;
                    case "4":
                        adminResource.viewAllReservations();
                        break;
                    case "5":
                        adminResource.populateTestData();
                        break;
                    case "6":
                        adminRunning = false;
                        break;
                    default:
                        System.out.println("Invalid option, please try again.");
                }
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }
}