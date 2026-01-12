import java.util.List;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader; //like a getter
import java.io.BufferedWriter;
import java.io.FileWriter; //like a setter
import java.io.IOException; //error handling
import java.util.ArrayList; //Pass lists

public class Member extends User{
    private String name;
    private String contact;
    private List<String> borrowHistory;
    private boolean hasFine;

    public Member(String userID, String password, String name, String contact, List<String> borrowHistory) {
        super(userID, password, "member");
        this.name = name;
        this.contact = contact;
        this.borrowHistory = borrowHistory;
        this.hasFine = false;
    }
        
    public String getName(){ 
        return name;
    }

    public String getContact(){ 
        return contact;
    }

    public List<String> getBorrowHistory(){ 
        return borrowHistory;
    }

    public void addToBorrowHIstory(String bookTitle){
        borrowHistory.add(bookTitle);
    }

    public void setFine(boolean hasFine){
        this.hasFine = hasFine;
    }

    public void viewProfile(){
        System.out.println("===== Member Profile =====");
        System.out.println("User ID: " + getUserID());
        System.out.println("Name : " + getName());
        System.out.println("Contact :" + getContact());
        System.out.println("Fine : "+ (hasFine ? "Yes" : "No"));
        System.out.println("Borrow History: ");
        
        if (borrowHistory.isEmpty()){
            System.out.println("No records found.");
        } else{
            for (String book : borrowHistory){
                System.out.println(" - " + book);
            }
        }
        System.out.println("==========================");
 
    }

    public static void addMember(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Name of the New Member:");
        String mName = scanner.nextLine();

        System.out.print("\nEnter user ID(member01):");
        String mID = scanner.nextLine();

        System.out.print("\nEnter Password:");
        String mPass = scanner.nextLine();

        System.out.print("\nEnter Contact Number:");
        String contact = scanner.nextLine();
        Member newMember = new Member(mID, mPass, mName, contact, new ArrayList<String>());

        System.out.print("\nNew member created: " + newMember.getName());

        // Save to users.txt
            try (BufferedWriter userWriter = new BufferedWriter(new FileWriter("users.txt", true))) 
                {
                userWriter.newLine();
                userWriter.write(mID + "," + mPass + ",member");
                } 
                
                catch (IOException e) {
                System.out.println("Error writing to users.txt: " + e.getMessage());
                }

                // Save to members.txt
                try (BufferedWriter memberWriter = new BufferedWriter(new FileWriter("members.txt", true))) {
                memberWriter.newLine();
                memberWriter.write(mID + "," + mPass + "," + contact + ",");

                System.out.println("\nNew staff created and saved.");
                } 
                
                catch (IOException e) {
                System.out.println("Error writing to staff.txt: " + e.getMessage());
                }
    }

}

