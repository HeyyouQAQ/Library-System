public class Payment {
    private String loanID;
    private double amount;

    public Payment(String loanID, double amount) {
        this.loanID = loanID;
        this.amount = amount;
    }

    public static Payment fromCSV(String line) {
        String[] parts = line.split(",");
        return new Payment(parts[0], Double.parseDouble(parts[1]));
    }

    public String toCSV() {
        return loanID + "," + amount;
    }

    public void printDetails() {
        System.out.println("Loan ID: " + loanID);
        System.out.println("Payment Amount: RM" + amount);
    }
}
