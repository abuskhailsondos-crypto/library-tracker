import java.util.List;
import java.util.Scanner;

public class App {
    private static final BookRepository repo = new BookRepository("books.json");

    public static void main(String[] args) {
        printBanner();
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println();
            System.out.println("1) Add book");
            System.out.println("2) List books");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1" -> addBook(in);
                case "2" -> listBooks();
                case "0" -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void printBanner() {
        System.out.println("=== Library Tracker ===");
    }

    static void addBook(Scanner in) {
        System.out.print("Title: ");
        String title = in.nextLine().trim();
        System.out.print("Author: ");
        String author = in.nextLine().trim();
               if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Title and author cannot be empty");
            return;
        }
        List<Book> books = repo.load();
        books.add(new Book(title, author));
        repo.save(books);
        System.out.println("Book added.");
    }

    static void listBooks() {
        List<Book> books = repo.load();
        if (books.isEmpty()) {
            System.out.println("No books yet.");
            return;
        }
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }
}