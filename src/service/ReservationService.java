package service;


import model.IRoom;
import model.Reservation;
import model.Customer;
import java.util.*;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ReservationService {
    private static ReservationService instance = null;
    private final Map<String, IRoom> rooms = new HashMap<>();
    private final Set<Reservation> reservations = new HashSet<>();

    // Singleton instance
    private ReservationService() {}

    public static ReservationService getInstance() {
        if (instance == null) {
            instance = new ReservationService();
        }
        return instance;
    }

    // Method to add a room
    public void addRoom(IRoom room) {
        rooms.put(room.getRoomNumber(), room);
    }

    // Method to reserve a room
    public Reservation reserveRoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        // Check if the room is available for the given date range
        for (Reservation reservation : reservations) {
            if (reservation.getRoom().equals(room) &&
                    !(checkOutDate.before(reservation.getCheckInDate()) || checkInDate.after(reservation.getCheckOutDate()))) {
                System.out.println("Room is already booked for the selected date range.");
                return null;
            }
        }

        // Create the reservation
        Reservation newReservation = new Reservation(customer, room, checkInDate, checkOutDate);
        reservations.add(newReservation); // Add the reservation to the Set
        return newReservation;
    }
    // Method to retrieve all reservations made by a specific customer
    public Collection<Reservation> getCustomerReservation(Customer customer) {
        List<Reservation> customerReservations = new ArrayList<>();

        for (Reservation reservation : reservations) {
            if (reservation.getCustomer().equals(customer)) {
                customerReservations.add(reservation);
            }
        }
        return customerReservations;
    }
    // Method to retrieve all reservations
    public Collection<Reservation> getAllReservations() {
        return reservations;
    }

    // Method to print all reservations
    public void printAllReservation() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations available.");
        } else {
            for (Reservation reservation : reservations) {
                System.out.println(reservation);
            }
        }
    }

    // Method to get a room by room number
    public IRoom getRoom(String roomId) {
        return rooms.get(roomId);  // 'rooms' is the HashMap storing all rooms with room number as key
    }
    // Method to retrieve all rooms
    public Collection<IRoom> getAllRooms() {
        return rooms.values();  // Return all the room objects as a collection
    }

    // Method to find rooms available for a given date range
    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        List<IRoom> availableRooms = new ArrayList<>(rooms.values());

        for (Reservation reservation : reservations) {
            if (!(checkOutDate.before(reservation.getCheckInDate()) || checkInDate.after(reservation.getCheckOutDate()))) {
                availableRooms.remove(reservation.getRoom());
            }
        }
        return availableRooms;
    }
}