import java.util.*;
class Item {
    String name;
    int stock;
    Item(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }
}
class Warehouse {
    ArrayList<Item> items = new ArrayList<>();
    void addItem(String name, int qty) {
        for (Item i : items) {
            if (i.name.equalsIgnoreCase(name)) {
                i.stock += qty;
                System.out.println("Item already exists. Quantity updated.");
                return;
            }
        }
        items.add(new Item(name, qty));
        System.out.println("Item added successfully!");
    }
    void updateStock(String name, int qty) {
        for (Item i : items) {
            if (i.name.equalsIgnoreCase(name)) {
                i.stock += qty;
                if (i.stock < 0) i.stock = 0;
                System.out.println("Stock updated for " + name + ".");
                return;
            }
        }
        System.out.println("Item not found in inventory.");
    }
    void report() {
        System.out.println("\nInventory Report:");
        if (items.isEmpty()) {
            System.out.println("No items in the warehouse.");
            return;
        }
        for (Item i : items)
            System.out.println("- " + i.name + " | Quantity: " + i.stock);
    }
}
public class WarehouseInventory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Warehouse w = new Warehouse();
        while (true) {
            System.out.println("\n--- Warehouse Inventory System ---");
            System.out.println("1. Add Item");
            System.out.println("2. Update Stock");
            System.out.println("3. View Report");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1 -> {
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int q = sc.nextInt();
                    w.addItem(name, q);
                }
                case 2 -> {
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter quantity to add/remove (+/-): ");
                    int q = sc.nextInt();
                    w.updateStock(name, q);
                }
                case 3 -> w.report();
                case 4 -> {
                    System.out.println("Thank you for using the Warehouse Inventory System!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
