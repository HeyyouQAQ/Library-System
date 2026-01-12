import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class StaffManager {

    private static final int HOURLYPAY = 12;

    public static void addStaff() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the Name of the New Staff: ");
        String name = scanner.nextLine();

        System.out.print("Enter User ID (e.g., staff01): ");
        String userID = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        System.out.print("Enter Hours Worked in a Week (MAX 48 hours): ");
        int hoursWorked = scanner.nextInt();
        scanner.nextLine(); // consume newline

        double salary = hoursWorked * HOURLYPAY;

        Staff newStaff = new Staff(userID, password, "staff", name, hoursWorked, salary);
        System.out.println("\nNew Staff Created: " + newStaff.getName());

        // Save to users.txt
        try (BufferedWriter userWriter = new BufferedWriter(new FileWriter("users.txt", true))) {
            userWriter.newLine();
            userWriter.write(userID + "," + password + ",staff");
        } catch (IOException e) {
            System.out.println("Error writing to users.txt: " + e.getMessage());
        }

        // Save to staff.txt
        try (BufferedWriter staffWriter = new BufferedWriter(new FileWriter("staff.txt", true))) {
            staffWriter.newLine();
            staffWriter.write(userID + "," + name + "," + hoursWorked + "," + salary);
            System.out.println("New staff created and saved.");
        } catch (IOException e) {
            System.out.println("Error writing to staff.txt: " + e.getMessage());
        }
    }
}
