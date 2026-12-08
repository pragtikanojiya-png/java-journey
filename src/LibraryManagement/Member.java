package LibraryManagement;

public class Member {
    private int id;
    private String name;
    public  Member(int id,String name){
        this.id=id;
        this.name=name;
    }
    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    @Override
    public String toString(){
        return "Member ID: " + id +
                ",Member Name" + name;
    }
}
