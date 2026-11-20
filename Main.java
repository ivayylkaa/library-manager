public class Main {
    public static void main(String[] args) {
        Book b1=new Book(1,"The Girl on the Train","Paula Hawkins","Thriller"); 
        Book b2=new Book(2, "Frankenstein", "Mary Shelley", "Horror");
        Book b3=new Book(3,"The Book Thief","Markus Zusak","Historical Fiction");
        Book b4=new Book(4,"The Jungle Book","Rudyard Kipling","Children's Fiction");
        Book b5=new Book(5,"The Alchemist","Paulo Coelho","Fantasy");

      System.out.println(b1.toString());
      b1.borrowBook();
      System.out.println(b1.toString());  
      b1.returnBook();
      System.out.println(b1.toString());   
    }
}
