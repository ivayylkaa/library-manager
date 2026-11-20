
public class Book {
    private int id;
    private String title;
    private String author;
    private String genre;
    private boolean isBorrowed;

    public Book(int id, String title, String author, String genre) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isBorrowed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public boolean IsBorrowed() {
        return isBorrowed;
    }

    public void borrowBook() {
        if (isBorrowed) {
            throw new IllegalArgumentException("Book is already borrowed");
        }

        this.isBorrowed = true;
    }

    public void returnBook() {
        if (!isBorrowed) {
            throw new IllegalArgumentException("Book has not been borrowed");
        }

        this.isBorrowed = false;
    }

    @Override
    public String toString() {
        return "Title is: " + title + ", author is: " + author + ", is borrowed: " + isBorrowed;
    }
}