import java.util.ArrayList;
import java.util.Scanner;

class Book {

    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void borrow() {
        isBorrowed = true;
    }

    public void returnBook() {
        isBorrowed = false;
    }

    public String describe() {
        String status;

        if (isBorrowed) {
            status = "Borrowed";
        } else {
            status = "Available";
        }

        return "Title: " + title +
                " | Author: " + author +
                " | Status: " + status;
    }
}

class Library {

    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void listBooks() {

        if (books.isEmpty()) {
            System.out.println("\nNo books in the library.");
            return;
        }

        System.out.println("\n========== BOOK LIST ==========");

        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i).describe());
        }
    }

    public void borrowBook(String title) {

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {

                if (!book.isBorrowed()) {
                    book.borrow();
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Book is already borrowed.");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public void returnBook(String title) {

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {

                if (book.isBorrowed()) {
                    book.returnBook();
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book is already available.");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public void searchBook(String title) {

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("\nBook Found!");
                System.out.println(book.describe());
                return;
            }
        }

        System.out.println("Book not found.");
    }
}

public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        try (Scanner sc = new Scanner(System.in)) {

            int choice;

            do {

                String menu = """
                        ===== LIBRARY INFORMATION SYSTEM =====
                        1. Add Book
                        2. List All Books
                        3. Borrow Book
                        4. Return Book
                        5. Search Book
                        0. Exit
                                """;
                System.out.println(menu);
                System.out.print("Please enter your choice: ");
                choice = sc.nextInt();

                while (!sc.hasNextInt()) {
                    System.out.print("Invalid input. Enter a number: ");
                    sc.next();
                }

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        Book book = new Book(title, author);
                        library.addBook(book);

                        break;

                    case 2:

                        library.listBooks();

                        break;

                    case 3:

                        System.out.print("Enter Book Title to Borrow: ");
                        title = sc.nextLine();

                        library.borrowBook(title);

                        break;

                    case 4:

                        System.out.print("Enter Book Title to Return: ");
                        title = sc.nextLine();

                        library.returnBook(title);

                        break;

                    case 5:

                        System.out.print("Enter Book Title to Search: ");
                        title = sc.nextLine();

                        library.searchBook(title);

                        break;

                    case 0:

                        System.out.println("\nThank you for using the Library Information System!");
                        System.out.println("Goodbye!");

                        break;

                    default:

                        System.out.println("Invalid choice. Please try again.");
                }

            } while (choice != 0);
        }
    }
}