public class LibraryItem {
    private int id;
    private String title;
    private String author;
    private boolean isBorrowed;

    public LibraryItem(int id,String title,String author){
        this.id=id;
        this.title=title;
        this.author=author;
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

    public boolean isBorrowed() {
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


