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
            System.out.println("3) Search books");
            System.out.println("4) Remove book");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1" -> addBook(in);
                case "2" -> listBooks();
                case "3" -> searchBooks(in);
                case "4" -> removeBook(in);
                case "0" -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
    static void printBanner() {
        System.out.println("*** Welcome to Library Tracker v1.0 ***");
        System.out.println("Your personal book manager - manage your books easily");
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
            System.out.println("Total: " + books.size() + " books");
        }
    }

        static void searchBooks(Scanner in) {
        System.out.print("Search title: ");
        String keyword = in.nextLine().trim().toLowerCase();
                if (keyword.isEmpty()) {
            System.out.println("Please enter a title to search.");
            return;
        }
        List<Book> books = repo.load();
        int found = 0;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword)) {
                System.out.println("- " + book);
                found++;
            }
        }
        if (found == 0) {
            System.out.println("No books found.");
        }
    }

        static void removeBook(Scanner in) {
        System.out.print("Title to remove: ");
        String title = in.nextLine().trim();
        List<Book> books = repo.load();
        boolean removed = books.removeIf(book -> book.getTitle().equalsIgnoreCase(title));
        if (removed) {
            repo.save(books);
            System.out.println("Book removed.");
            System.out.println("Books left: " + books.size());
        } else {
            System.out.println("Book not found.");
        }
    }
}