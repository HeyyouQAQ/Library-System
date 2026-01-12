import java.util.Scanner;
import java.io.IOException;
import java.time.LocalDate;

public class StaffPage {
    public static void display(User user) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please make a choice.");
        System.out.println("1. Create a New Staff");
        System.out.println("2. Create a New Member");
        System.out.println("3. Add a New Book");
        System.out.println("4. Add a New Loan");
        System.out.println("5. Return Book"); 
        System.out.println("6. View Loan Status");
        System.out.println("7. View Fines and Payments");
        System.out.println("8. Check Reservation");
        System.out.println("9. Remove Books");
        System.out.println("10. Book List");
        System.out.println("11. Removing Reservations");
        System.out.println("12. Logout");
        System.out.println("Make a choice (1-12):");

        int choice = scanner.nextInt();
        scanner.nextLine(); // clear newline

        switch (choice) {
            case 1:
                StaffManager.addStaff();
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;

            case 2:
                MemberManager.addMember();
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;

            case 3:
                BookManager.addBook();
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;

            case 4: // Add Loan
                // Get the next loanID
                String loanId = LoanManager.getNextLoanID(); // Automatically incremented loanID
                
                // Verify if the userID is valid
                System.out.print("Enter User ID: ");
                String userId = scanner.nextLine();
                
                if (UserManager.getUser(userId) == null) {
                    System.out.println("Invalid User ID. Please check the ID and try again.");
                    break;
                }
            
                System.out.print("Enter Book Copy ID: ");
                String bookCopyId = scanner.nextLine();
            
                // Verify if the book copy is valid and available
                if (!BookCopyManager.isValidAndAvailableCopyID(bookCopyId)) {
                    System.out.println("Invalid or unavailable Book Copy ID. Please choose another.");
                    break;
                }
            
                // Proceed with creating the loan
                LocalDate loanDate = LocalDate.now();
                LocalDate dueDate = loanDate.plusDays(14); // Two-week loan period
            
                Loan loan = new Loan(loanId, userId, bookCopyId, loanDate, dueDate, null, "active");
                LoanManager.addLoan(loan);
                System.out.println("Loan added successfully with Loan ID: " + loanId);

                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;
            
            case 5:  // Return a book
                System.out.print("Enter Loan ID of the book to return: ");
                String loanToReturnId = scanner.nextLine();
                LoanManager.returnBook(loanToReturnId);
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;

            case 6: // View Loans
                LoanManager.viewLoans();
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;

            case 7: // View Fines and Payments
                StaffPageHelper.viewFinesAndPayments();
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;

            case 8:
                Reservation.viewAllReservations();
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;

            case 9:
                BookManager.displayBooks();
                System.out.print("Enter the number of the book to delete: ");
                int index = scanner.nextInt();
                BookManager.deleteBookByIndex(index);
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;

            case 10:
                BookManager.displayBooks();
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;

            case 11:
                Reservation.removeReservationsInterface();
                System.out.println("Pres ENTER to return...");
                scanner.nextLine();
                display(user);
                break;
            
            case 12:
                System.out.println("Logging out...");
                return; // exit back to LoginPage

            default:
                System.out.println("Invalid Option, Please Make a Choice Again.");
                break;
        }
    }
}
