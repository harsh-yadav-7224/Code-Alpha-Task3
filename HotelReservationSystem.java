import java.io.*;
import java.util.*;

class Room {
    int roomNumber;
    String category;
    boolean available;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.available = true;
    }
}

class Booking {
    String customerName;
    int roomNumber;
    String category;

    Booking(String customerName, int roomNumber, String category) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
    }

    @Override
    public String toString() {
        return customerName + "," + roomNumber + "," + category;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        initializeRooms();
        loadBookings();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    searchRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelReservation();
                    break;
                case 4:
                    viewBookings();
                    break;
                case 5:
                    saveBookings();
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void initializeRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    static void searchRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room room : rooms) {
            if (room.available) {
                System.out.println("Room " + room.roomNumber +
                        " | Category: " + room.category);
            }
        }
    }

    static void bookRoom() {

        searchRooms();

        System.out.print("\nEnter your name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter room number: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {
            if (room.roomNumber == roomNo && room.available) {

                System.out.println("Payment Simulation");
                System.out.print("Enter amount: ₹");
                double amount = sc.nextDouble();

                System.out.println("Payment of ₹" + amount + " Successful!");

                room.available = false;

                bookings.add(new Booking(name, roomNo, room.category));

                saveBookings();

                System.out.println("Room Booked Successfully!");
                return;
            }
        }

        System.out.println("Room not available.");
    }

    static void cancelReservation() {

        System.out.print("Enter room number to cancel: ");
        int roomNo = sc.nextInt();

        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {
            Booking booking = iterator.next();

            if (booking.roomNumber == roomNo) {

                iterator.remove();

                for (Room room : rooms) {
                    if (room.roomNumber == roomNo) {
                        room.available = true;
                    }
                }

                saveBookings();

                System.out.println("Reservation Cancelled.");
                return;
            }
        }

        System.out.println("Booking not found.");
    }

    static void viewBookings() {

        System.out.println("\nBooking Details:");

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {
            System.out.println("Customer: " + booking.customerName +
                    " | Room: " + booking.roomNumber +
                    " | Category: " + booking.category);
        }
    }

    static void saveBookings() {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter("bookings.txt"))) {

            for (Booking booking : bookings) {
                bw.write(booking.toString());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving bookings.");
        }
    }

    static void loadBookings() {

        File file = new File("bookings.txt");

        if (!file.exists())
            return;

        try (BufferedReader br = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String name = data[0];
                int roomNo = Integer.parseInt(data[1]);
                String category = data[2];

                bookings.add(new Booking(name, roomNo, category));

                for (Room room : rooms) {
                    if (room.roomNumber == roomNo) {
                        room.available = false;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading bookings.");
        }
    }
}