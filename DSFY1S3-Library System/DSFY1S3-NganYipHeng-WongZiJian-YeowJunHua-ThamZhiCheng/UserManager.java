import java.util.HashMap;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class UserManager{
    private static HashMap<String, User> users = new HashMap<>();

    static {
        loadUsersFromFile("users.txt");
    }

    private static void loadUsersFromFile(String filename){
        try (BufferedReader br = new BufferedReader(new FileReader(filename))){
            String line;
            while ((line = br.readLine()) != null){
                String[] parts = line.split(",");
                if (parts.length == 3){
                        String userID = parts[0];
                        String password = parts[1];
                        String role = parts[2];
                        users.put(userID, new User(userID,password,role));
                }
            }
        } catch (IOException e){
            System.out.println("Error loading users: " + e.getMessage());
        }
    
    }

    public static User getUser(String userID){
        return users.get(userID);
    }

    public static boolean authenticate(String userID,String password){
        User user = users.get(userID);
        return user != null && user.getPassword().equals(password);
    }
}