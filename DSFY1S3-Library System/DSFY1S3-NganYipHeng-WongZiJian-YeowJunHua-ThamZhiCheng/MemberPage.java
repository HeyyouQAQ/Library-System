import java.util.List;
import java.util.Scanner;

public class MemberPage {
    public static void display(Member member){
        Scanner scanner = new Scanner(System.in);

        System.out.println("============================================================");
        System.out.println("                       Member Dashboard                     ");
        System.out.println("============================================================");
        System.out.println("            Welcome To Bombadiro Library System!            ");
        System.out.println("                  << 1.Book Reservation >>                  ");
        System.out.println("                   << 2.Check Due Date >>                   ");
        System.out.println("               << 3.View Reservation Record >>              ");
        System.out.println("                       << 4.Pay Fine >>                     ");
        System.out.println("                      << 5.View Profile >>                  ");
        System.out.println("                     << 6.Back To Login >>                  ");
        System.out.println("                 << Type esc to Exit System >>              ");
        System.out.println("\nSelect an option (1-7):");

        String input = scanner.nextLine().trim();

        try {
            int choice = Integer.parseInt(input);

            switch (choice){
                case 1:
                    Reservation res1 = new Reservation();
                    res1.makeReservation();
                    System.out.println("Pres ENTER to return...");
                    scanner.nextLine();
                    display(member);
                    break;
                    
                case 2:
                    List<Loan> allLoans = LoanManager.loadLoans();
                    boolean foundLoans = false;
                    System.out.println("Your Current Loans:");
                    for (Loan loan : allLoans) {
                        if (loan.getUserID().equals(member.getUserID()) && loan.getStatus().equalsIgnoreCase("active")) {
                            System.out.println("Loan ID: " + loan.getLoanID());
                            System.out.println("Book Copy ID: " + loan.getBookCopyID());
                            System.out.println("Due Date: " + loan.getDueDate());
                            System.out.println("---------------------------");
                            foundLoans = true;
                        }
                    }
                    if (!foundLoans) {
                        System.out.println("No active loans found.");
                    }
                    System.out.println("Pres ENTER to return...");
                    scanner.nextLine();
                    display(member);
                    break;

                case 3:
                    Reservation.viewAllReservations();
                    System.out.println("Pres ENTER to return...");
                    scanner.nextLine();
                    display(member);
                    break;

                case 4:
                    List<Fine> fines = FineManager.loadFines();
                    boolean hasFine = false;
                    for (Fine fine : fines) {
                        Loan loan = LoanManager.getLoanByID(fine.getLoanID());
                        if (loan != null && loan.getUserID().equals(member.getUserID())) {
                            System.out.println("Loan ID: " + fine.getLoanID());
                            System.out.println("Fine Amount: RM" + fine.getAmount());
                            hasFine = true;
            
                            System.out.print("Would you like to pay this fine? (yes/no): ");
                            String payChoice = scanner.nextLine().trim();
                            if (payChoice.equalsIgnoreCase("yes")) {
                                PaymentManager.addPayment(fine.getLoanID(), fine.getAmount());
                            }
                        }
                    }
                    if (!hasFine) {
                        System.out.println("You have no outstanding fines.");
                    }
                    System.out.println("Pres ENTER to return...");
                    scanner.nextLine();
                    display(member);
                    break;
            
                case 5:
                    member.viewProfile();
                    System.out.println("Pres ENTER to return...");
                    scanner.nextLine();
                    display(member);
                    break;

                case 6:
                    System.out.println("Logging out");
                    return;

                case 7:
                    break;

                default :
                    System.out.println("Invalid option. Please try again.");
            }
        } catch (NumberFormatException e){
            if (input.equalsIgnoreCase("esc")){
                System.out.println("Exiting System.....");
                System.exit(0);
            } else {
                System.out.println("Invalid input. Please enter a number (1-6) or 'esc' to exit.");
            }
        }
    }
}  
   