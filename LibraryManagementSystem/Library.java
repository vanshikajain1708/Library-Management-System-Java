import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    void addBook(int id, String name, String author) {
        books.add(new Book(id, name, author));
        System.out.println("Book added successfully!");
    }

    void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            System.out.println(
                b.id + " | " + b.name + " | " + b.author +
                " | Issued: " + b.isIssued
            );
        }
    }

    void issueBook(int id) {
        for (Book b : books) {
            if (b.id == id && !b.isIssued) {
                b.isIssued = true;
                System.out.println("Book issued!");
                return;
            }
        }
        System.out.println("Book not found or already issued.");
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.isIssued) {
                b.isIssued = false;
                System.out.println("Book returned!");
                return;
            }
        }
        System.out.println("Invalid book ID.");
    }
}
