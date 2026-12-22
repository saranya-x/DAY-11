import java.util.Scanner;
class Book {
    int bookId;
    String bookName;
    String authorName;
    boolean isAvailable;
    String borrowedBy;
    Book(int bookId, String bookName, String authorName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.isAvailable = true;
        this.borrowedBy = "None";
    }
}
class Library {
    ArrayList<Book> books = new ArrayList<>();
    Queue<String> waitingList = new LinkedList<>();
    Scanner sc = new Scanner(System.in);
    void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();
        books.add(new Book(id, name, author));
        System.out.println("Book Added Successfully!");
    }
    void viewBooks() {
        for (Book b : books) {
            System.out.println("\nBook ID: " + b.bookId);
            System.out.println("Book Name: " + b.bookName);
            System.out.println("Author: " + b.authorName);
            System.out.println("Status: " +
                (b.isAvailable ? "Available" : "Borrowed"));
            System.out.println("Borrowed By: " + b.borrowedBy);
        }
    }
    void borrowBook() {
        System.out.print("Enter Student Name: ");
        String student = sc.nextLine();
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        Book selected = null;
        for (Book b : books) {
            if (b.bookId == id) {
                selected = b;
                break;
            }
        }
        if (selected == null) {
            System.out.println("Book Not Found!");
        }
        else if (selected.isAvailable) {
            selected.isAvailable = false;
            selected.borrowedBy = student;
            System.out.println("Book Borrowed Successfully!");
        }
        else {
            waitingList.add(student);
            System.out.println("Book Already Borrowed!");
            System.out.println("Added to Waiting List.");
        }
    }
    void returnBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Book b : books) {
            if (b.bookId == id) {
                if (!b.isAvailable) {
                    if (!waitingList.isEmpty()) {
                        String nextStudent = waitingList.poll();
                        b.borrowedBy = nextStudent;
                        b.isAvailable = false;
                        System.out.println("Book returned!");
                        System.out.println("Next issued to: " + nextStudent);
                    }
                    else {
                        b.isAvailable = true;
                        b.borrowedBy = "None";
                        System.out.println("Book Returned Successfully!");
                    }
                }
                else {
                    System.out.println("This Book is Already Available!");
                }
                return;
            }
        }
        System.out.println("Book Not Found!");
    }
    void checkAvailability() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Book b : books) {
            if (b.bookId == id) {
                if (b.isAvailable) {
                    System.out.println("Book is Available");
                }
                else {
                    System.out.println("Book is Borrowed by " + b.borrowedBy);
                }
                return;
            }
        }
        System.out.println("Book Not Found!");
    }
    void libraryReport() {
        int available = 0;
        int borrowed = 0;
        for (Book b : books) {
            if (b.isAvailable) {
                available++;
            }
            else {
                borrowed++;
            }
        }
        System.out.println(" LIBRARY REPORT");
        System.out.println("Total Books: " + books.size());
        System.out.println("Available Books: " + available);
        System.out.println("Borrowed Books: " + borrowed);
    }
}
public class Task1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        int choice;
        do {
            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Check Availability");
            System.out.println("6. Library Report");
            System.out.println("7. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    lib.addBook();
                    break;
                case 2:
                    lib.viewBooks();
                    break;
                case 3:
                    lib.borrowBook();
                    break;
                case 4:
                    lib.returnBook();
                    break;
                case 5:
                    lib.checkAvailability();
                    break;
                case 6:
                    lib.libraryReport();
                    break;
                case 7:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 7);
        sc.close();
    }
}