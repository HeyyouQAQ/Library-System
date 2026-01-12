import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class LoanManager {
    private static final String LAST_LOAN_ID_FILE = "lastLoanID.txt";
    private static final String LOAN_FILE = "Loans.txt"; // Assuming this stores the loans

    // Function to get the next loanID (auto-incremented)
    public static String getNextLoanID() {
        int lastLoanID = loadLastLoanID();
        lastLoanID++;  // Increment last loan ID by 1
        saveLastLoanID(lastLoanID);  // Save the new loan ID
        return "L" + String.format("%04d", lastLoanID);  // Format as "L0001", "L0002", etc.
    }

    // Load the last loanID from the file
    private static int loadLastLoanID() {
        try {
            Path path = Paths.get(LAST_LOAN_ID_FILE);
            if (!Files.exists(path)) {
                return 0;  // If file doesn't exist, start from 0
            }

            List<String> lines = Files.readAllLines(path);
            if (lines.isEmpty()) {
                return 0;  // Start from 0 if the file is empty
            }

            return Integer.parseInt(lines.get(0)); // Read the last loanID number
        } catch (IOException e) {
            System.out.println("Error reading last loan ID: " + e.getMessage());
            return 0;
        }
    }

    // Save the new last loanID back to the file
    private static void saveLastLoanID(int newLoanID) {
        try {
            Files.write(Paths.get(LAST_LOAN_ID_FILE), (String.valueOf(newLoanID) + "\n").getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Error saving last loan ID: " + e.getMessage());
        }
    }

    // Add the loan to a file (assuming it's a text file for now)
    public static void addLoan(Loan loan) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOAN_FILE, true))) {
            writer.write(loan.toCSV());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving loan: " + e.getMessage());
        }
    }

    // Function to view all loans
    public static void viewLoans() {
        try (BufferedReader reader = new BufferedReader(new FileReader(LOAN_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Loan loan = Loan.fromCSV(line);
                loan.printDetails();
                System.out.println("--------------------------");
            }
        } catch (IOException e) {
            System.out.println("Error reading loan data: " + e.getMessage());
        }
    }

    public static void returnBook(String loanID) {
        List<Loan> loans = loadLoans();
        boolean loanFound = false;

        for (Loan loan : loans) {
            if (loan.getLoanID().equals(loanID)) {
                loanFound = true;
                loan.setStatus("returned");  // Set the loan status to "returned"
                loan.setReturnDate(LocalDate.now());  // Set return date to current date
                
                // Update the loan in the file
                updateLoanFile(loans);
                System.out.println("Book with Loan ID " + loanID + " has been returned successfully.");
                break;
            }
        }

        if (!loanFound) {
            System.out.println("Loan ID not found.");
        }
    }

    public static List<Loan> loadLoans() {
        List<Loan> loans = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(LOAN_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                loans.add(Loan.fromCSV(line));
            }
        } catch (IOException e) {
            System.out.println("Error reading loan data: " + e.getMessage());
        }
        return loans;
    }

    private static void updateLoanFile(List<Loan> loans) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOAN_FILE))) {
            for (Loan loan : loans) {
                writer.write(loan.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error updating loan file: " + e.getMessage());
        }
    }

    public static Loan getLoanByID(String loanID) {
        List<Loan> allLoans = loadLoans();
        for (Loan loan : allLoans) {
            if (loan.getLoanID().equals(loanID)) {
                return loan;
            }
        }
        return null;
    }
    
}
