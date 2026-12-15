package Resources;

import service.CustomerService;
import service.ReservationService;
import model.Customer;
import model.IRoom;
import java.util.Scanner;

public class HotelResResource {

    private static final CustomerService customerService = CustomerService.getInstance();
    private static final ReservationService reservationService = ReservationService.getInstance();
    private static final Scanner scanner = new Scanner(System.in);

    public void findAndReserveRoom() {
        // Logic for finding and reserving a room (existing logic from MainApp)
        // Calls ReservationService and CustomerService as needed
    }

    public void viewMyReservations() {
        System.out.println("Enter your email:");
        String email = scanner.nextLine();
        Customer customer = customerService.getCustomer(email);
        if (customer != null) {
            reservationService.getCustomerReservation(customer).forEach(System.out::println);
        } else {
            System.out.println("No customer found with this email.");
        }
    }

    public void createAccount() {
        System.out.println("Enter first name:");
        String firstName = scanner.nextLine();
        System.out.println("Enter last name:");
        String lastName = scanner.nextLine();
        System.out.println("Enter email:");
        String email = scanner.nextLine();
        customerService.addCustomer(email, firstName, lastName);
        System.out.println("Customer account created successfully.");
    }
}