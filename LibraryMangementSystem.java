package com.javaoopsprojects;

import java.util.*;

// ================= ABSTRACTION =================
abstract class User {
    protected int userId;
    protected String name;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    // Abstract method
    public abstract void showRole();
}

// ================= POLYMORPHISM =================
class Student extends User {
    public Student(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Student");
    }
}

class Librarian extends User {
    public Librarian(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Librarian");
    }
}

// ================= BOOK CLASS =================
class Book {
    private int bookId;
    private String title;
    private boolean issued = false;

    public Book(int bookId, String title) {
        this.bookId = bookId;
        this.title = title;
    }

    public int getBookId() {
        return bookId;
    }

    public boolean isIssued() {
        return issued;
    }

    public void issue() {
        issued = true;
    }
}

// ================= LIBRARY =================
class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    // Method Overloading (Polymorphism)
    public void issueBook(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId && !b.isIssued()) {
                b.issue();
                System.out.println("Book issued successfully");
                return;
            }
        }
        System.out.println("Book not available");
    }
}

// ================= MAIN CLASS =================
public class LibraryMangementSystem  {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter User Type:");
        System.out.println("1. Student");
        System.out.println("2. Librarian");
        int choice = sc.nextInt();

        User user;

        if (choice == 1) {
            user = new Student(1, "Alice");
        } else {
            user = new Librarian(2, "Mr. John");
        }

        // Runtime Polymorphism
        user.showRole();

        Library library = new Library();
        library.addBook(new Book(101, "Java Programming"));
        library.addBook(new Book(102, "OOP Concepts"));
        library.addBook(new Book(103, "DSA"));
        library.addBook(new Book(104, "DBMS"));
        library.addBook(new Book(105, "Data Science"));
        library.addBook(new Book(106, "webdevelopment"));

        System.out.print("Enter Book ID to issue: ");
        int bookId = sc.nextInt();

        library.issueBook(bookId);

        sc.close();
    }
}


