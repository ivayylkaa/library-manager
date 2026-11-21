
public class Book extends LibraryItem {
    private String genre;

    public Book(int id, String title, String author, String genre) {
        super(id, title, author);
        this.genre = genre;
    }

    public String getGenre(){
        return genre;
    } 

     @Override
    public String toString() {
        return super.toString()+", genre: "+genre;
    }

    
}