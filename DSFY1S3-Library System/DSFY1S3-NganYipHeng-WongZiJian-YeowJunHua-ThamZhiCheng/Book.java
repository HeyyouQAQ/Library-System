import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader; //like a getter
import java.io.BufferedWriter;
import java.io.FileWriter; //like a setter
import java.io.IOException; //error handling

public class Book {
    private String name;
    private String author;
    private String genre;
    private int publicationYear;
    private double price;
    private int quantity;

    //constructor
    public Book(String name, String author, String genre, int publicationYear, double price, int quantity){
        this.name = name;
        this.author = author;
        this.genre = genre;
        this.publicationYear = publicationYear;
        this.price = price;
        this.quantity = quantity;
    }
    //setters

    public void setName(String name){
        this.name = name;
    }

    public void setAuthor(String author){
        this.author = author;
    }
    
    public void setGenre(String genre){
        this.genre = genre;
    }
    
    public void setPublicationYear(int publicationYear){
        this.publicationYear = publicationYear;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }


    //getters

    public String getName(){
        return this.name;
    }

    public String getGenre(){
        return this.genre;
    }

    public String getAuthor(){
        return this.author;
    }
    
    public int getPublicationYear(){
        return this.publicationYear;
    }

    public double getPrice(){
        return this.price;
    }

    public int getQuantity(){
        return this.quantity;
    }
}