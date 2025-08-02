package libraryManagement;

import java.util.Scanner;



public class LibrarySystem {
    static String[] books = new String[100];
    static boolean[] isIssued = new boolean[100];
    static int bookCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addBook(sc);
                    break;
                case 2:
                    viewBooks();
                    break;
                case 3:
                    borrowBook(sc);
                    break;
                case 4:
                    returnBook(sc);
                    break;
                case 5:
                    System.out.println("Exiting system. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }

    // Method to add a book
    public static void addBook(Scanner sc) {
        if (bookCount < books.length) {
            System.out.print("Enter book name: ");
            String bookName = sc.nextLine();
            books[bookCount] = bookName;
            isIssued[bookCount] = false;
            bookCount++;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full. Cannot add more books.");
        }
    }

    // Method to view all books
    public static void viewBooks() {
        if (bookCount == 0) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("\nList of Books:");
            for (int i = 0; i < bookCount; i++) {
                String status = isIssued[i] ? "Issued" : "Available";
                System.out.println((i + 1) + ". " + books[i] + " - " + status);
            }
        }
    }

    // Method to borrow a book
    public static void borrowBook(Scanner sc) {
        viewBooks();
        System.out.print("Enter book number to borrow: ");
        int num = sc.nextInt();
        if (num >= 1 && num <= bookCount) {
            if (!isIssued[num - 1]) {
                isIssued[num - 1] = true;
                System.out.println("You have borrowed: " + books[num - 1]);
            } else {
                System.out.println("Book is already issued.");
            }
        } else {
            System.out.println("Invalid book number.");
        }
    }

    // Method to return a book
    public static void returnBook(Scanner sc) {
        viewBooks();
        System.out.print("Enter book number to return: ");
        int num = sc.nextInt();
        if (num >= 1 && num <= bookCount) {
            if (isIssued[num - 1]) {
                isIssued[num - 1] = false;
                System.out.println("You have returned: " + books[num - 1]);
            } else {
                System.out.println("Book was not issued.");
            }
        } else {
            System.out.println("Invalid book number.");
        }
    }
}