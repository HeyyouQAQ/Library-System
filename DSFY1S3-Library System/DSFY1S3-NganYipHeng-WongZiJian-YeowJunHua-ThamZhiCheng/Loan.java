import java.time.LocalDate;

public class Loan {
    private String loanID;
    private String userID;
    private String bookCopyID;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String status;

    public Loan(String loanID, String userID, String bookCopyID, LocalDate loanDate, LocalDate dueDate, LocalDate returnDate, String status) {
        this.loanID = loanID;
        this.userID = userID;
        this.bookCopyID = bookCopyID;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public static Loan fromCSV(String line) {
        String[] parts = line.split(",");
        return new Loan(
            parts[0],
            parts[1],
            parts[2],
            LocalDate.parse(parts[3]),
            LocalDate.parse(parts[4]),
            parts[5].equals("null") ? null : LocalDate.parse(parts[5]),
            parts[6]
        );
    }

    public String toCSV() {
        return loanID + "," + userID + "," + bookCopyID + "," + loanDate + "," + dueDate + "," +
               (returnDate == null ? "null" : returnDate) + "," + status;
    }    
    
    public void printDetails() {
        System.out.println("Loan ID: " + loanID);
        System.out.println("User ID: " + userID);
        System.out.println("Book Copy ID: " + bookCopyID);
        System.out.println("Loan Date: " + loanDate);
        System.out.println("Due Date: " + dueDate);
        System.out.println("Return Date: " + (returnDate == null ? "Not Returned" : returnDate));
        System.out.println("Status: " + status);
    }

    public String getUserID() {
        return userID;
    }

    public String getLoanID() {
        return loanID;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public String getStatus() {
        return status;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public String getBookCopyID() {
        return bookCopyID;
    }
    

    @Override
    public String toString() {
        return toCSV();
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    


}
