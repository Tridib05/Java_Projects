import java.util.*;
class Room {
    int number;
    boolean booked;
    Room(int number) {
        this.number = number;
        this.booked = false;
    }
}
class Hotel {
    ArrayList<Room> rooms = new ArrayList<>();
    Hotel(int totalRooms) {
        for (int i = 1; i <= totalRooms; i++)
            rooms.add(new Room(i));
    }
    void bookRoom(int number) {
        for (Room r : rooms) {
            if (r.number == number) {
                if (!r.booked) {
                    r.booked = true;
                    System.out.println("Room " + number + " booked successfully!");
                } else {
                    System.out.println("Room " + number + " is already booked!");
                }
                return;
            }
        }
        System.out.println("Invalid room number!");
    }
    void checkAvailability() {
        System.out.println("\nAvailable Rooms:");
        boolean anyAvailable = false;
        for (Room r : rooms) {
            if (!r.booked) {
                System.out.println("Room " + r.number);
                anyAvailable = true;
            }
        }
        if (!anyAvailable)
            System.out.println("No rooms available right now!");
    }
}
public class HotelBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel(5);
        while (true) {
            System.out.println("\n--- Hotel Booking System ---");
            System.out.println("1. Check Availability");
            System.out.println("2. Book Room");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> hotel.checkAvailability();
                case 2 -> {
                    System.out.print("Enter room number to book: ");
                    int roomNo = sc.nextInt();
                    hotel.bookRoom(roomNo);
                }
                case 3 -> {
                    System.out.println("Thank you for using the Hotel Booking System!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
