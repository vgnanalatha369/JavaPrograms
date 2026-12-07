import java.util.ArrayList;
import java.util.Scanner;

class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean available;

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.available = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Availability: " +
                (available ? "Available" : "Issued"));
    }
}

class Member {

    private int memberId;
    private String memberName;

    Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public void borrowBook(Book book) {

        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(memberName + " borrowed " + book.getBookName());
        } else {
            System.out.println("Book is already issued. Cannot borrow.");
        }
    }

    public void returnBook(Book book) {

        if (!book.isAvailable()) {
            book.setAvailable(true);
            System.out.println(memberName + " returned " + book.getBookName());
        } else {
            System.out.println("This book was not issued.");
        }
    }

    public void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
    }
}

class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available in library.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
            System.out.println("--------------------");
        }
    }

    public Book searchBook(int bookId) {

        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        library.addBook(new Book(101, "Java Programming", "James Gosling"));
        library.addBook(new Book(102, "Python Basics", "Guido van Rossum"));
        library.addBook(new Book(103, "C Programming", "Dennis Ritchie"));

        Member member = new Member(1, "Rahul");

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Member Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.displayBooks();
                    break;

                case 2:
                    System.out.print("Enter Book ID to borrow: ");
                    int borrowId = sc.nextInt();

                    Book borrowBook = library.searchBook(borrowId);

                    if (borrowBook != null) {
                        member.borrowBook(borrowBook);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();

                    Book returnBook = library.searchBook(returnId);

                    if (returnBook != null) {
                        member.returnBook(returnBook);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    member.displayMember();
                    break;

                case 5:
                    System.out.println("Thank you for using Library Management System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}