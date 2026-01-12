import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException; //error handling
import java.util.ArrayList;

public class BooksCopy {
    private String copyID;
    private boolean status;
    private Book book;

    //constructor
    public BooksCopy(String copyID, boolean status, Book book){
        this.copyID = copyID;
        this.status = status;
        this.book = book;
        
    }
    //setters
    public void setCopyID(String copyID) {
        this.copyID = copyID;
    } 

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setBook(Book book){
        this.book = book;
    }

    //getters
    public String getCopyID() {
        return this.copyID;
    }

    public boolean getStatus() {
        return this.status;
    }

    public Book getBook() {
        return this.book;
    }
}