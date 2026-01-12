import java.util.*;
import java.io.*;

public class MemberManager {
    private static HashMap<String, Member> members = new HashMap<>();

    static {
        loadMembersFromFile("members.txt");
    }

    private static void loadMembersFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 5);
                if (parts.length == 5) {
                    String userID = parts[0];
                    String password = parts[1];
                    String name = parts[2];
                    String contact = parts[3];
                    List<String> borrowHistory = new ArrayList<>();
                    if (!parts[4].isEmpty()) {
                        borrowHistory = Arrays.asList(parts[4].split("\\|"));
                    }

                    Member member = new Member(userID, password, name, contact, borrowHistory);
                    members.put(userID, member);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }
    }

    public static Member getMember(String userID) {
        return members.get(userID);
    }

    public static void addMember() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Name of the New Member: ");
        String mName = scanner.nextLine();

        System.out.print("Enter User ID (e.g., member01): ");
        String mID = scanner.nextLine();

        System.out.print("Enter Password: ");
        String mPass = scanner.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine();

        Member newMember = new Member(mID, mPass, mName, contact, new ArrayList<>());

        // Save to users.txt
        try (BufferedWriter userWriter = new BufferedWriter(new FileWriter("users.txt", true))) {
            userWriter.newLine();
            userWriter.write(mID + "," + mPass + ",member");
        } catch (IOException e) {
            System.out.println("Error writing to users.txt: " + e.getMessage());
        }

        // Save to members.txt
        try (BufferedWriter memberWriter = new BufferedWriter(new FileWriter("members.txt", true))) {
            memberWriter.newLine();
            memberWriter.write(mID + "," + mPass + "," + mName + "," + contact + ","); // empty borrowHistory
            System.out.println("New member created and saved.");
        } catch (IOException e) {
            System.out.println("Error writing to members.txt: " + e.getMessage());
        }

        // Add to in-memory map
        members.put(mID, newMember);
    }
}
