public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int id,String title,String author,int issueNumber){
        super(id,title,author);
        this.issueNumber=issueNumber;
    }

    public int getIssueNumber(){
        return this.issueNumber;
    }

    @Override
    public String toString() {
        return super.toString()+", issueNumber: "+issueNumber;
    }
}
