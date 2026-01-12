import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BookCopyManager {
    private static final String FILE_NAME = "bookCopy.txt";

    // Returns true only if the copyID exists AND is available (status == true)
    public static boolean isValidAndAvailableCopyID(String copyID) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String fileCopyID = parts[0].trim();
                    String status = parts[1].trim();

                    if (fileCopyID.equals(copyID) && status.equalsIgnoreCase("true")) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading BookCopy file: " + e.getMessage());
        }
        return false;
    }
}
