import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Book b1=new Book(1,"The Girl on the Train","Paula Hawkins","Thriller"); 
        Book b2=new Book(2, "Frankenstein", "Mary Shelley", "Horror");
        Book b3=new Book(3,"The Book Thief","Markus Zusak","Historical Fiction");
        Book b4=new Book(4,"The Jungle Book","Rudyard Kipling","Children's Fiction");
        Book b5=new Book(5,"The Alchemist","Paulo Coelho","Fantasy");
        Magazine m1=new Magazine(6,"Scientific American","Dr. Julian Thorne",4912);
        ArrayList<LibraryItem> list=new ArrayList<>();
        list.add(b1);
        list.add(b2);
        list.add(b3);
        list.add(b4);
        list.add(b5);
        list.add(m1);

        for(LibraryItem item:list){
         System.out.println(item.toString());
        }

        b1.borrow();
      try{
        b1.borrow();
      }catch(IllegalStateException e){
        System.out.println(e.getMessage());
      }
    }
}
