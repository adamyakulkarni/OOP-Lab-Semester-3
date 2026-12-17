import java.util.Scanner;

class Book {
    private int bookId;
    private String title;
    private String author;
    private double price;

    private static int totalBooks = 0;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public void display() {
        System.out.println("Book ID : " + bookId);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
        System.out.printf("Price   : Rs. %.2f%n", price);
    }

    public boolean search(int bookId) {
        return this.bookId == bookId;
    }

    public boolean search(String title) {
        return this.title.equalsIgnoreCase(title);
    }

    public Book getCostlierBook(Book other) {
        if (this.price >= other.price) {
            return this;
        }
        return other;
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Book " + (i + 1) + ":");
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            System.out.print("Enter Price (Rs.): ");
            double price = sc.nextDouble();
            sc.nextLine();

            books[i] = new Book(id, title, author, price);
        }

        System.out.println("\nAll Book Details:");
        for (int i = 0; i < n; i++) {
            System.out.println("\nBook " + (i + 1) + ":");
            books[i].display();
        }

        System.out.println("\nTotal Books Created: " + Book.getTotalBooks());

        System.out.print("\nEnter Book ID to search: ");
        int searchId = sc.nextInt();
        sc.nextLine();
        boolean foundById = false;
        for (Book b : books) {
            if (b.search(searchId)) {
                System.out.println("Book found by ID:");
                b.display();
                foundById = true;
                break;
            }
        }
        if (!foundById) {
            System.out.println("Book with ID " + searchId + " not found.");
        }

        System.out.print("\nEnter Book Title to search: ");
        String searchTitle = sc.nextLine();
        boolean foundByTitle = false;
        for (Book b : books) {
            if (b.search(searchTitle)) {
                System.out.println("Book found by Title:");
                b.display();
                foundByTitle = true;
                break;
            }
        }
        if (!foundByTitle) {
            System.out.println("Book with Title \"" + searchTitle + "\" not found.");
        }

        if (n >= 2) {
            Book costlier = books[0];
            for (int i = 1; i < n; i++) {
                costlier = costlier.getCostlierBook(books[i]);
            }
            System.out.println("\nCostliest Book:");
            costlier.display();
        }

        sc.close();
    }
}
