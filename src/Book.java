public class Book {
    private int id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(int id, String title, String author, boolean isIssued) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = isIssued;
    }

    public int getId() {
        return id;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void issueBook() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }

    @Override
    public String toString() {
        return id + "," + title + "," + author + "," + isIssued;
    }

    public static Book fromString(String line) {
        String[] parts = line.split(",");
        return new Book(
                Integer.parseInt(parts[0]),
                parts[1],
                parts[2],
                Boolean.parseBoolean(parts[3])
        );
    }
}
