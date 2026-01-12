public class Fine {
    private String loanID;
    private double amount;

    public Fine(String loanID, double amount) {
        this.loanID = loanID;
        this.amount = amount;
    }

    public static Fine fromCSV(String line) {
        // Check if the line is empty or improperly formatted
        if (line == null || line.trim().isEmpty()) {
            return null;  // Skip this line if it's empty or invalid
        }
    
        String[] parts = line.split(",");
        if (parts.length < 2) {
            return null;  // Skip lines that don't have enough data
        }
    
        return new Fine(parts[0], Double.parseDouble(parts[1]));
    }    

    public String toCSV() {
        return loanID + "," + amount;
    }

    public void printDetails() {
        System.out.println("Loan ID: " + loanID);
        System.out.println("Fine Amount: RM" + amount);
    }

    public String getLoanID() {
        return loanID;
    }

    public double getAmount() {
        return amount;
    }
  
}
