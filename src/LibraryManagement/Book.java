package LibraryManagement;
import java.util.*;
public class Book {
    private int id;
    private String title;
    private String author;
    public  Book(int id,String title,String author){
       this.id=id;
        this.title=title;
        this.author=author;
    }
    public int getId(){
        return this.id;
    }
    public String getAuthor() {
        return this.author;
    }
    public String getTitle() {
        return this.title;
    }
    @Override
    public String toString() {

            return "Book ID: " + id +
                    ", Title: " + title +
                    ", Author: " + author;
        }


}

