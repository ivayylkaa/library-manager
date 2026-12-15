import java.util.ArrayList;

public class Library {
    private ArrayList<LibraryItem> items;
    private ArrayList<Member> members;

    public Library(){
        this.items=new ArrayList<>();
        this.members=new ArrayList<>();
    }

    public void addItem(LibraryItem item){
      items.add(item);
    }

    public void addMember(Member member){
     members.add(member);
    }

    public void printAll(){
     for(LibraryItem x:items){
        System.out.println(x.toString());
     }
    }

    public ArrayList<LibraryItem> searchByTitle(String text){
     String lowerText=text.toLowerCase();
     ArrayList<LibraryItem> foundByTitle=new ArrayList<>();

     for(LibraryItem x:items){
        if(x.getTitle().toLowerCase().contains(lowerText)){
         foundByTitle.add(x);
        }
     }

     return foundByTitle;

    }

    public ArrayList<LibraryItem> searchByAuthor(String text){
    String lowerText=text.toLowerCase();
    ArrayList<LibraryItem> foundByAuthor=new ArrayList<>();
    
    for(LibraryItem x:items){
        if(x.getAuthor().toLowerCase().contains(lowerText)){
            foundByAuthor.add(x);
        }
    }

    return foundByAuthor;

    }


}
