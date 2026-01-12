import java.util.List;

public class StaffPageHelper {
    public static void viewFinesAndPayments() {
        // Generate overdue fines before showing
        FineManager.generateFinesForOverdueLoans();

        System.out.println("=== Viewing Fines ===");
        FineManager.viewFines();

        System.out.println("\n=== Viewing Payments ===");
        List<Payment> payments = PaymentManager.loadPayments();
        for (Payment p : payments) {
            p.printDetails();
            System.out.println("----");
        }
    }
}

