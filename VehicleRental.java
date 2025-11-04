import java.util.*;
class Vehicle {
    String model;
    boolean available;
    Vehicle(String model) {
        this.model = model;
        this.available = true;
    }
    void rent() {
        available = false;
    }
    void returnVehicle() {
        available = true;
    }
}
public class VehicleRental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        // Adding some default vehicles
        vehicles.add(new Vehicle("Car"));
        vehicles.add(new Vehicle("Bike"));
        vehicles.add(new Vehicle("Truck"));
        while (true) {
            System.out.println("\n--- Vehicle Rental System ---");
            System.out.println("1. Rent Vehicle");
            System.out.println("2. Return Vehicle");
            System.out.println("3. Show Available Vehicles");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1 -> {
                    System.out.print("Enter vehicle type: ");
                    String v = sc.nextLine();
                    boolean rented = false;
                    for (Vehicle ve : vehicles) {
                        if (ve.model.equalsIgnoreCase(v) && ve.available) {
                            ve.rent();
                            System.out.println("Rented: " + v);
                            rented = true;
                            break;
                        }
                    }
                    if (!rented) System.out.println("Not available or already rented!");
                }
                case 2 -> {
                    System.out.print("Enter vehicle type: ");
                    String v = sc.nextLine();
                    boolean returned = false;
                    for (Vehicle ve : vehicles) {
                        if (ve.model.equalsIgnoreCase(v) && !ve.available) {
                            ve.returnVehicle();
                            System.out.println("Returned: " + v);
                            returned = true;
                            break;
                        }
                    }
                    if (!returned) System.out.println("Invalid return or vehicle not rented!");
                }
                case 3 -> {
                    System.out.println("\n1" +
                            "Available Vehicles:");
                    boolean anyAvailable = false;
                    for (Vehicle ve : vehicles) {
                        if (ve.available) {
                            System.out.println("- " + ve.model);
                            anyAvailable = true;
                        }
                    }
                    if (!anyAvailable) System.out.println("No vehicles available right now!");
                }
                case 4 -> {
                    System.out.println("Thank you for using the Vehicle Rental System!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
