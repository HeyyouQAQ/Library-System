import java.util.List;
import java.util.Scanner;

public class LoginPage extends User {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("============================================================");
            System.out.println("                   Bombadiro University                     ");
            System.out.println("                    Library Login Page                      ");
            System.out.println("============================================================");
            System.out.println("Enter User ID (or type 'esc' to exit): ");
            String userID = scanner.nextLine();
            
            // Check if user wants to exit
            if (userID.equalsIgnoreCase("esc")) {
                System.out.println("Exiting system...");
                System.exit(0);
            }

            System.out.println("Enter Password (or type 'esc' to exit): ");
            String password = scanner.nextLine();
            
            // Check if user wants to exit
            if (password.equalsIgnoreCase("esc")) {
                System.out.println("Exiting system...");
                System.exit(0);
            }

            if (UserManager.authenticate(userID, password)) {
                User user = UserManager.getUser(userID);
                System.out.println("Login successful as " + user.getRole() + "\n");

                if (user.getRole().equalsIgnoreCase("member")) {
                    Member member = MemberManager.getMember(user.getUserID());
                    if (member == null) {
                        System.out.println("Member record not found!");
                        continue;  // Go back to login
                    }
                    MemberPage.display(member);
                } else if (user.getRole().equalsIgnoreCase("staff")) {
                    StaffPage.display(user);
                }
            } else {
                System.out.println("Invalid User ID or Password");
            }
        }
    }
}