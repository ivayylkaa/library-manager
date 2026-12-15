import java.util.ArrayList;

public class Main {

  public static void printForList(ArrayList<LibraryItem> items){
    if(items.isEmpty()) {
      System.out.println("No results found");
    }

    for(LibraryItem x:items){
      System.out.println(x);
    }
  }
    public static void main(String[] args) {
        Book b1=new Book(1,"The Girl on the Train","Paula Hawkins","Thriller"); 
        Book b2=new Book(2, "Frankenstein", "Mary Shelley", "Horror");
        Book b3=new Book(3,"The Book Thief","Markus Zusak","Historical Fiction");
        Book b4=new Book(4,"The Jungle Book","Rudyard Kipling","Children's Fiction");
        Book b5=new Book(5,"The Alchemist","Paulo Coelho","Fantasy");
        Magazine m1=new Magazine(6,"Scientific American","Dr. Julian Thorne",4912);

       Library library=new Library();
       library.addItem(b1);
       library.addItem(b2);
       library.addItem(b3);
       library.addItem(b4);
       library.addItem(b5);
       library.addItem(m1);

      ArrayList<LibraryItem> titleResult=library.searchByTitle("book");
      printForList(titleResult);

      ArrayList<LibraryItem> titleResult2=library.searchByTitle("BOOK");
      printForList(titleResult2);

      ArrayList<LibraryItem> titleResult3=library.searchByTitle("xyz");
      printForList(titleResult3);

       ArrayList<LibraryItem> authorResult=library.searchByAuthor("paula");
       printForList(authorResult);


        b1.borrow();
      try{
        b1.borrow();
      }catch(IllegalStateException e){
        System.out.println(e.getMessage());
      }
    }
}
