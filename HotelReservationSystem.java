import java.io.*;
import java.util.*;

class Room {
    private int roomNumber;
    private String category;
    private double price;
    private boolean available;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

class Reservation {
    private String customerName;
    private int roomNumber;
    private String category;
    private int nights;
    private double amount;

    public Reservation(String customerName, int roomNumber,
                       String category, int nights, double amount) {

        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.nights = nights;
        this.amount = amount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getNights() {
        return nights;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName
                + " | Room: " + roomNumber
                + " | Category: " + category
                + " | Nights: " + nights
                + " | Amount: Rs."
                + String.format("%.2f", amount);
    }
}

public class HotelReservationSystem {

    private static final String FILE_NAME = "reservations.txt";

    private static final ArrayList<Room> rooms =
            new ArrayList<>();

    private static final ArrayList<Reservation> reservations =
            new ArrayList<>();

    private static final Scanner sc =
            new Scanner(System.in);

    public static void main(String[] args) {

        createRooms();
        loadReservations();

        int choice;

        do {
            System.out.println(
                    "\n===== HOTEL RESERVATION SYSTEM =====");

            System.out.println("1. View available rooms");
            System.out.println("2. Search rooms by category");
            System.out.println("3. Book a room");
            System.out.println("4. Cancel reservation");
            System.out.println("5. View booking details");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    viewAvailableRooms();
                    break;

                case 2:
                    searchRooms();
                    break;

                case 3:
                    bookRoom();
                    break;

                case 4:
                    cancelReservation();
                    break;

                case 5:
                    viewReservations();
                    break;

                case 6:
                    System.out.println(
                            "Thank you for using the Hotel Reservation System.");
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    private static void createRooms() {

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));

        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));

        rooms.add(new Room(301, "Suite", 4000));
        rooms.add(new Room(302, "Suite", 4000));
    }

    private static void viewAvailableRooms() {

        System.out.println("\n--- AVAILABLE ROOMS ---");

        boolean found = false;

        for (Room room : rooms) {

            if (room.isAvailable()) {

                System.out.printf(
                        "Room %d | %s | Rs.%.2f per night%n",
                        room.getRoomNumber(),
                        room.getCategory(),
                        room.getPrice());

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No rooms are currently available.");
        }
    }

    private static void searchRooms() {

        System.out.print(
                "Enter category (Standard/Deluxe/Suite): ");

        String category = sc.nextLine().trim();

        boolean found = false;

        System.out.println("\n--- SEARCH RESULTS ---");

        for (Room room : rooms) {

            if (room.isAvailable()
                    && room.getCategory()
                    .equalsIgnoreCase(category)) {

                System.out.printf(
                        "Room %d | %s | Rs.%.2f per night%n",
                        room.getRoomNumber(),
                        room.getCategory(),
                        room.getPrice());

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No available rooms found in this category.");
        }
    }

    private static void bookRoom() {

        viewAvailableRooms();

        System.out.print(
                "Enter room number to book: ");

        int roomNumber = readInt();

        Room selectedRoom = findRoom(roomNumber);

        if (selectedRoom == null) {
            System.out.println("Room not found.");
            return;
        }

        if (!selectedRoom.isAvailable()) {
            System.out.println("Room is already booked.");
            return;
        }

        System.out.print("Enter customer name: ");

        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println(
                    "Customer name cannot be empty.");
            return;
        }

        System.out.print("Enter number of nights: ");

        int nights = readInt();

        if (nights <= 0) {
            System.out.println(
                    "Number of nights must be greater than 0.");
            return;
        }

        double amount =
                selectedRoom.getPrice() * nights;

        System.out.printf(
                "Total amount: Rs.%.2f%n",
                amount);

        System.out.print(
                "Confirm payment? (Y/N): ");

        String payment = sc.nextLine().trim();

        if (!payment.equalsIgnoreCase("Y")) {

            System.out.println(
                    "Payment cancelled. Booking was not created.");

            return;
        }

        Reservation reservation =
                new Reservation(
                        name,
                        roomNumber,
                        selectedRoom.getCategory(),
                        nights,
                        amount);

        reservations.add(reservation);

        selectedRoom.setAvailable(false);

        saveReservations();

        System.out.println("Payment successful.");

        System.out.println(
                "Room booked successfully!");

        System.out.println(reservation);
    }

    private static void cancelReservation() {

        if (reservations.isEmpty()) {

            System.out.println(
                    "No reservations found.");

            return;
        }

        viewReservations();

        System.out.print(
                "Enter room number to cancel: ");

        int roomNumber = readInt();

        Reservation foundReservation = null;

        for (Reservation reservation : reservations) {

            if (reservation.getRoomNumber()
                    == roomNumber) {

                foundReservation = reservation;
                break;
            }
        }

        if (foundReservation == null) {

            System.out.println(
                    "Reservation not found.");

            return;
        }

        reservations.remove(foundReservation);

        Room room = findRoom(roomNumber);

        if (room != null) {
            room.setAvailable(true);
        }

        saveReservations();

        System.out.println(
                "Reservation cancelled successfully.");
    }

    private static void viewReservations() {

        System.out.println(
                "\n--- BOOKING DETAILS ---");

        if (reservations.isEmpty()) {

            System.out.println(
                    "No reservations found.");

            return;
        }

        for (Reservation reservation : reservations) {

            System.out.println(reservation);
        }
    }

    private static Room findRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber()
                    == roomNumber) {

                return room;
            }
        }

        return null;
    }

    private static int readInt() {

        while (!sc.hasNextInt()) {

            System.out.print(
                    "Please enter a valid number: ");

            sc.next();
        }

        int value = sc.nextInt();

        sc.nextLine();

        return value;
    }

    private static void saveReservations() {

        try (PrintWriter writer =
                     new PrintWriter(
                             new FileWriter(FILE_NAME))) {

            for (Reservation reservation : reservations) {

                writer.println(
                        reservation.getCustomerName()
                                + "|"
                                + reservation.getRoomNumber()
                                + "|"
                                + reservation.getNights()
                                + "|"
                                + reservation.getAmount());
            }

        } catch (IOException e) {

            System.out.println(
                    "Could not save reservation data: "
                            + e.getMessage());
        }
    }

    private static void loadReservations() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts =
                        line.split("\\|");

                if (parts.length != 4) {
                    continue;
                }

                String name = parts[0];

                int roomNumber =
                        Integer.parseInt(parts[1]);

                int nights =
                        Integer.parseInt(parts[2]);

                double amount =
                        Double.parseDouble(parts[3]);

                Room room =
                        findRoom(roomNumber);

                if (room != null) {

                    reservations.add(
                            new Reservation(
                                    name,
                                    roomNumber,
                                    room.getCategory(),
                                    nights,
                                    amount));

                    room.setAvailable(false);
                }
            }

        } catch (IOException
                 | NumberFormatException e) {

            System.out.println(
                    "Could not load reservation data.");
        }
    }
}