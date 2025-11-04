import java.util.*;
class Book {
    String title;
    boolean isIssued;
    Book(String title) {
        this.title = title;
        this.isIssued = false;
    }
}
class Library {
    ArrayList<Book> books = new ArrayList<>();
    void addBook(String title) {
        books.add(new Book(title));
    }
    void issueBook(String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title) && !b.isIssued) {
                b.isIssued = true;
                System.out.println("Book issued successfully!");
                return;
            }
        }
        System.out.println("Book not available or already issued.");
    }
    void returnBook(String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title) && b.isIssued) {
                b.isIssued = false;
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Invalid return. Book was not issued.");
    }
    void displayAvailableBooks() {
        System.out.println("\nAvailable Books:");
        boolean anyAvailable = false;
        for (Book b : books) {
            if (!b.isIssued) {
                System.out.println("- " + b.title);
                anyAvailable = true;
            }
        }
        if (!anyAvailable)
            System.out.println("No books available right now!");
    }
}
public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        lib.addBook("Java Basics");
        lib.addBook("OOP Concepts");
        lib.addBook("Data Structures");
        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. Display Available Books");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1 -> {
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    lib.issueBook(title);
                }
                case 2 -> {
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    lib.returnBook(title);
                }
                case 3 -> lib.displayAvailableBooks();
                case 4 -> {
                    System.out.println("Thank you for using the Library Management System!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
