import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FineManager {
    private static final String FILE_NAME = "fines.txt";
    private static final double DAILY_FINE = 1.50;

    public static void addFine(Fine fine) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(fine.toCSV());
            writer.newLine();
            System.out.println("Fine recorded.");
        } catch (IOException e) {
            System.out.println("Error adding fine: " + e.getMessage());
        }
    }

    public static List<Fine> loadFines() {
        List<Fine> fines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Fine fine = Fine.fromCSV(line);
                if (fine != null) {
                    fines.add(fine);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading fines: " + e.getMessage());
        }
        return fines;
    }
    

    public static void viewFines() {
        List<Fine> fines = loadFines();
        if (fines.isEmpty()) {
            System.out.println("No fines found.");
            return;
        }
    
        System.out.println("=== Fine Records ===");
        System.out.printf("%-10s %-15s%n", "Loan ID", "Amount (RM)");
        System.out.println("--------------------------");
        for (Fine f : fines) {
            f.printDetails();
            System.out.println("--------------------------");
        }
    }
    
    public static void generateFinesForOverdueLoans() {
        List<Loan> loans = LoanManager.loadLoans();
        List<Fine> existingFines = loadFines();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (Loan loan : loans) {
            if (loan.getStatus().equalsIgnoreCase("active")) {
                LocalDate dueDate = loan.getDueDate();
                LocalDate today = LocalDate.now();

                if (today.isAfter(dueDate)) {
                    long daysLate = java.time.temporal.ChronoUnit.DAYS.between(dueDate, today);
                    double fineAmount = daysLate * DAILY_FINE;

                    boolean alreadyFined = existingFines.stream()
                        .anyMatch(f -> f.getLoanID().equals(loan.getLoanID()));

                    if (!alreadyFined) {
                        // Create new fine
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
                            writer.write(loan.getLoanID() + "," + fineAmount);
                            writer.newLine();
                        } catch (IOException e) {
                            System.out.println("Error writing fine: " + e.getMessage());
                        }
                    }
                }
            }
        }
    }
}
