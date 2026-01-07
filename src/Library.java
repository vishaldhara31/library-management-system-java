import java.io.*;
import java.util.HashMap;

public class Library {
    private HashMap<Integer, Book> books = new HashMap<>();
    private final String FILE_PATH = "data/books.txt";

    public Library() {
        loadBooks();
    }

    public void addBook(Book book) {
        books.put(book.getId(), book);
        saveBooks();
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }

    public void issueBook(int id) {
        Book book = books.get(id);
        if (book != null && !book.isIssued()) {
            book.issueBook();
            saveBooks();
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book not available.");
        }
    }

    public void returnBook(int id) {
        Book book = books.get(id);
        if (book != null && book.isIssued()) {
            book.returnBook();
            saveBooks();
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Invalid operation.");
        }
    }

    private void loadBooks() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                Book book = Book.fromString(line);
                books.put(book.getId(), book);
            }
        } catch (IOException ignored) {}
    }

    private void saveBooks() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Book book : books.values()) {
                bw.write(book.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
