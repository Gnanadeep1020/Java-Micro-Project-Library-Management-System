import java.util.ArrayList;
import java.util.Scanner;

//Library Management System

class Book {
    int id;
    String title;
    String author;
    boolean issued;
    String issuedTo;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
        this.issuedTo = "";
    }
}

public class Library {

    static ArrayList<Book> books = new ArrayList<Book>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        books.add(new Book(1, "Java Basics", "Herbert Schildt"));
        books.add(new Book(2, "C Programming", "Dennis Ritchie"));
        books.add(new Book(3, "Data Structures", "Seymour Lipschutz"));

        int choice = 0;

        while (choice != 6) {
            System.out.println();
            System.out.println("------- LIBRARY MENU -------");
            System.out.println("1. Add book");
            System.out.println("2. Show all books");
            System.out.println("3. Search book");
            System.out.println("4. Issue book");
            System.out.println("5. Return book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Please enter a number!");
                choice = 0;
                continue;
            }

            if (choice == 1) {
                addBook();
            } else if (choice == 2) {
                showBooks();
            } else if (choice == 3) {
                searchBook();
            } else if (choice == 4) {
                issueBook();
            } else if (choice == 5) {
                returnBook();
            } else if (choice == 6) {
                System.out.println("Thank you. Bye!");
            } else {
                System.out.println("Wrong choice, try again.");
            }
        }
    }

    static void addBook() {
        System.out.print("Enter book id: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Id must be a number!");
            return;
        }

        if (findBook(id) != null) {
            System.out.println("Book with this id already exists.");
            return;
        }

        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book added.");
    }

    static void showBooks() {
        if (books.size() == 0) {
            System.out.println("No books in library.");
            return;
        }

        System.out.println();
        System.out.println("ID\tTitle\t\t\tAuthor\t\t\tStatus");
        System.out.println("--------------------------------------------------------------");
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            String status;
            if (b.issued) {
                status = "Issued to " + b.issuedTo;
            } else {
                status = "Available";
            }
            System.out.println(b.id + "\t" + b.title + "\t\t" + b.author + "\t\t" + status);
        }
    }

    static void searchBook() {
        System.out.print("Enter title to search: ");
        String word = sc.nextLine().toLowerCase();
        boolean found = false;

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.title.toLowerCase().contains(word)) {
                System.out.println(b.id + " - " + b.title + " by " + b.author);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found.");
        }
    }

    static void issueBook() {
        System.out.print("Enter book id to issue: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Id must be a number!");
            return;
        }

        Book b = findBook(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else if (b.issued) {
            System.out.println("Sorry, book is already issued to " + b.issuedTo);
        } else {
            System.out.print("Enter student name: ");
            b.issuedTo = sc.nextLine();
            b.issued = true;
            System.out.println("Book issued to " + b.issuedTo);
        }
    }

    static void returnBook() {
        System.out.print("Enter book id to return: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Id must be a number!");
            return;
        }

        Book b = findBook(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else if (!b.issued) {
            System.out.println("This book was not issued.");
        } else {
            b.issued = false;
            b.issuedTo = "";
            System.out.println("Book returned. Thank you.");
        }
    }

    static Book findBook(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).id == id) {
                return books.get(i);
            }
        }
        return null;
    }
}
