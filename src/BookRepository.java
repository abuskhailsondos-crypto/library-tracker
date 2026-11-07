import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class BookRepository {
    private static final Pattern BOOK_PATTERN = Pattern.compile(
            "\\{\\s*\"title\"\\s*:\\s*\"(.*?)\"\\s*,\\s*\"author\"\\s*:\\s*\"(.*?)\"\\s*\\}");

    private final Path file;

    public BookRepository(String fileName) {
        this.file = Paths.get(fileName);
    }

    public List<Book> load() {
        List<Book> books = new ArrayList<>();
        if (!Files.exists(file)) {
            return books;
        }
        try {
            String json = Files.readString(file, StandardCharsets.UTF_8);
            Matcher matcher = BOOK_PATTERN.matcher(json);
            while (matcher.find()) {
                books.add(new Book(matcher.group(1), matcher.group(2)));
            }
        } catch (IOException e) {
            System.out.println("Could not read " + file);
        }
        return books;
    }

    public void save(List<Book> books) {
        StringBuilder json = new StringBuilder("[\n");
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            json.append("  {\"title\": \"").append(clean(book.getTitle()))
                .append("\", \"author\": \"").append(clean(book.getAuthor())).append("\"}");
            if (i < books.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("]\n");
        try {
            Files.writeString(file, json.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Could not save " + file);
        }
    }

    private String clean(String text) {
        return text.replace("\"", "'");
    }
}