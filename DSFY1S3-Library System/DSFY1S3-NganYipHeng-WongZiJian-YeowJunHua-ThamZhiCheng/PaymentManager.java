import java.io.*;
import java.util.*;

public class PaymentManager {
    private static final String FILE_NAME = "payments.txt";

    public static void addPayment(String loanID, double amount) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(loanID + "," + amount);
            writer.newLine();
            System.out.println("Payment recorded.");
        } catch (IOException e) {
            System.out.println("Error adding payment: " + e.getMessage());
        }
    }

    public static List<Payment> loadPayments() {
        List<Payment> payments = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                payments.add(Payment.fromCSV(line));
            }
        } catch (IOException e) {
            System.out.println("Error reading payments: " + e.getMessage());
        }
        return payments;
    }

    public static void viewPayments() {
        List<Payment> payments = loadPayments();
        if (payments.isEmpty()) {
            System.out.println("No payments found.");
            return;
        }
    
        System.out.println("=== Payment Records ===");
        System.out.printf("%-10s %-15s%n", "Loan ID", "Amount (RM)");
        System.out.println("--------------------------");
        for (Payment p : payments) {
            p.printDetails();
            System.out.println("--------------------------");
        }
    }
}
