import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Reservation {
    private int reservationId;
    private String reservationStatus;
    
    // Relationships
    private String book; // Using book name instead of Book object reference
    private int memberId; // Using memberId instead of LibraryMember object reference
    
    private static final String RESERVATION_FILE = "reservations.txt";
    
    public Reservation() {
        this.reservationStatus = "Pending";
    }
    
    /**
     * Parameterized constructor to create a new reservation
     * 
     * @param reservationId the unique identifier for this reservation
     * @param memberId the ID of the library member making the reservation
     * @param book the name of the book being reserved
     */
    public Reservation(int reservationId, int memberId, String book) {
        this.reservationId = reservationId;
        this.memberId = memberId;
        this.book = book;
        this.reservationStatus = "Pending";
    }
    
    /**
     * Fully parameterized constructor
     * 
     * @param reservationId the unique identifier for this reservation
     * @param reservationStatus the current status of the reservation
     * @param memberId the ID of the library member making the reservation
     * @param book the name of the book being reserved
     */
    public Reservation(int reservationId, String reservationStatus,
                       int memberId, String book) {
        this.reservationId = reservationId;
        this.reservationStatus = reservationStatus;
        this.memberId = memberId;
        this.book = book;
    }
    
    // Getters and Setters
    
    public int getReservationId() {
        return reservationId;
    }
    
    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }
    
    public String getReservationStatus() {
        return reservationStatus;
    }
    
    public void setReservationStatus(String reservationStatus) {
        this.reservationStatus = reservationStatus;
    }
    
    public String getBook() {
        return book;
    }
    
    public void setBook(String book) {
        this.book = book;
    }
    
    public int getMemberId() {
        return memberId;
    }
    
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
    
    /**
     * Updates the status of the reservation
     * 
     * @param newStatus the new status to set
     */
    public void updateStatus(String newStatus) {
        this.reservationStatus = newStatus;
        updateReservationFile();
    }
    
    /**
     * Cancels the reservation
     */
    public void cancelReservation() {
        this.reservationStatus = "Cancelled";
        updateReservationFile();
    }
    
    /**
     * Confirms the reservation
     */
    public void confirmReservation() {
        this.reservationStatus = "Confirmed";
        updateReservationFile();
    }
    
    /**
     * View the current reservation by reading from the reservations file
     */
    public void viewReservation() {
        // If this is an existing reservation (has an ID), fetch its data from file
        if (this.reservationId > 0) {
            Reservation foundReservation = findReservationById(this.reservationId);
            if (foundReservation != null) {
                System.out.println("========= Reservation Details =========");
                System.out.println("Reservation ID: " + foundReservation.getReservationId());
                System.out.println("Member ID: " + foundReservation.getMemberId());
                System.out.println("Book: " + foundReservation.getBook());
                System.out.println("Reservation Status: " + foundReservation.getReservationStatus());
            } else {
                System.out.println("No reservation found with ID: " + this.reservationId);
            }
        } else {
            System.out.println("No reservation ID specified.");
        }
    }

    /**
     * Display all reservations in the system
     */
    public static void viewAllReservations() {
        List<Reservation> reservations = loadAllReservations();
        
        if (reservations.isEmpty()) {
            System.out.println("No reservations found in the system.");
            return;
        }
        
        System.out.println("========= All Reservations =========");
        for (Reservation reservation : reservations) {
            System.out.println("ID: " + reservation.getReservationId() + 
                              " | Member: " + reservation.getMemberId() + 
                              " | Book: " + reservation.getBook() + 
                              " | Status: " + reservation.getReservationStatus());
        }
    }
    
    /**
     * View all reservations for a specific member
     * 
     * @param memberId the ID of the member whose reservations to display
     */
    public static void viewReservationsByMemberId(int memberId) {
        List<Reservation> reservations = loadAllReservations();
        boolean found = false;
        
        System.out.println("========= Reservations for Member ID: " + memberId + " =========");
        
        for (Reservation reservation : reservations) {
            if (reservation.getMemberId() == memberId) {
                System.out.println("ID: " + reservation.getReservationId() + 
                                 " | Book: " + reservation.getBook() + 
                                 " | Status: " + reservation.getReservationStatus());
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No reservations found for this member.");
        }
    }
    
    /**
     * Make a new reservation
     */
    public void makeReservation() {
        Scanner scanner = new Scanner(System.in);
        
        // Check if reservations file exists, create it if not
        initializeReservationFile();
        
        // Get the highest reservation ID to generate a new unique ID
        int newReservationId = getNextReservationId();
        
        System.out.println("Creating new reservation with ID: " + newReservationId);
        
        System.out.println("Please enter Member ID: ");
        int memberId = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        System.out.println("Please enter Book name: ");
        String bookName = scanner.nextLine();
        
        // Set the properties
        this.reservationId = newReservationId;
        this.memberId = memberId;
        this.book = bookName;
        this.reservationStatus = "Pending";
        
        // Save to reservations file
        saveReservation();
        
        System.out.println("Reservation created successfully!");
    }
    
    /**
     * Save this reservation to the file
     */
    private void saveReservation() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RESERVATION_FILE, true))) {
            // Format: reservationId,memberId,book,status
            writer.write(reservationId + "," + memberId + "," + book + "," + reservationStatus);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving reservation: " + e.getMessage());
        }
    }
    
    /**
     * Update reservation details in the file
     */
    private void updateReservationFile() {
        List<Reservation> reservations = loadAllReservations();
        boolean found = false;
        
        // Update the reservation with matching ID
        for (int i = 0; i < reservations.size(); i++) {
            if (reservations.get(i).getReservationId() == this.reservationId) {
                reservations.set(i, this);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Reservation not found in system. Cannot update.");
            return;
        }
        
        // Write all reservations back to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RESERVATION_FILE))) {
            for (Reservation r : reservations) {
                writer.write(r.getReservationId() + "," + r.getMemberId() + "," + 
                            r.getBook() + "," + r.getReservationStatus());
                writer.newLine();
            }
            System.out.println("Reservation updated successfully.");
        } catch (IOException e) {
            System.out.println("Error updating reservation file: " + e.getMessage());
        }
    }
    
    /**
     * Find a reservation by its ID
     * 
     * @param id the reservation ID to look for
     * @return the Reservation object if found, null otherwise
     */
    private Reservation findReservationById(int id) {
        List<Reservation> reservations = loadAllReservations();
        
        for (Reservation r : reservations) {
            if (r.getReservationId() == id) {
                return r;
            }
        }
        
        return null;
    }
    
    /**
     * Load all reservations from the file
     * 
     * @return List of all reservations
     */
    private static List<Reservation> loadAllReservations() {
        List<Reservation> reservations = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(RESERVATION_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    int member = Integer.parseInt(parts[1]);
                    String bookName = parts[2];
                    String status = parts[3];
                    
                    reservations.add(new Reservation(id, status, member, bookName));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading reservations: " + e.getMessage());
        }
        
        return reservations;
    }
    
    /**
     * Initialize the reservation file if it doesn't exist
     */
    private void initializeReservationFile() {
        File file = new File(RESERVATION_FILE);
        if (!file.exists()) {
            try {
                file.createNewFile();
                System.out.println("Created new reservations file.");
            } catch (IOException e) {
                System.out.println("Error creating reservations file: " + e.getMessage());
            }
        }
    }
    
    /**
     * Get the next available reservation ID
     * 
     * @return the next reservation ID
     */
    private int getNextReservationId() {
        List<Reservation> reservations = loadAllReservations();
        
        if (reservations.isEmpty()) {
            return 1; // Start with ID 1 if no reservations exist
        }
        
        int maxId = 0;
        for (Reservation r : reservations) {
            if (r.getReservationId() > maxId) {
                maxId = r.getReservationId();
            }
        }
        
        return maxId + 1;
    }
    
    /**
       * Shows all reservations and then removes reservations for a chosen member ID
     */
    public static void removeReservationsInterface() {
        Scanner scanner = new Scanner(System.in);
        
        // First, display all reservations so user can see which members have reservations
        System.out.println("\n========= All Current Reservations =========");
        List<Reservation> allReservations = loadAllReservations();
        
        if (allReservations.isEmpty()) {
            System.out.println("No reservations found in the system.");
            return;
        }
        
        // Group reservations by member ID for better display
        java.util.Map<Integer, List<Reservation>> reservationsByMember = new java.util.HashMap<>();
        
        for (Reservation r : allReservations) {
            int memberId = r.getMemberId();
            if (!reservationsByMember.containsKey(memberId)) {
                reservationsByMember.put(memberId, new ArrayList<>());
            }
            reservationsByMember.get(memberId).add(r);
        }
        
        // Display reservations grouped by member
        for (java.util.Map.Entry<Integer, List<Reservation>> entry : reservationsByMember.entrySet()) {
            int memberId = entry.getKey();
            List<Reservation> memberReservations = entry.getValue();
            
            System.out.println("\nMember ID: " + memberId + " (" + memberReservations.size() + " reservations)");
            for (Reservation r : memberReservations) {
                System.out.println("  - ID: " + r.getReservationId() + 
                                 " | Book: " + r.getBook() + 
                                 " | Status: " + r.getReservationStatus());
            }
        }
        
        // Ask which member's reservations to remove
        System.out.print("\nEnter Member ID to remove all their reservations (or 0 to cancel): ");
        int memberIdToRemove;
        
        try {
            memberIdToRemove = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            
            if (memberIdToRemove == 0) {
                System.out.println("Operation cancelled.");
                return;
            }
            
            // Check if this member has any reservations
            if (!reservationsByMember.containsKey(memberIdToRemove)) {
                System.out.println("Member ID " + memberIdToRemove + " has no reservations.");
                return;
            }
            
            // Confirm removal
            System.out.print("Are you sure you want to remove all reservations for Member ID " + 
                           memberIdToRemove + "? (y/n): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();
            
            if (confirmation.equals("y") || confirmation.equals("yes")) {
                int removedCount = removeReservationsByMemberId(memberIdToRemove);
                System.out.println("Successfully removed " + removedCount + 
                                 " reservation(s) for Member ID " + memberIdToRemove);
            } else {
                System.out.println("Operation cancelled.");
            }
            
        } catch (Exception e) {
            System.out.println("Invalid input. Operation cancelled.");
            scanner.nextLine(); // Clear the input buffer
        }
    }
    
    /**
     * Removes all reservations for a specific member ID
     * 
     * @param memberId the ID of the member whose reservations should be removed
     * @return the number of reservations that were removed
     */
    private static int removeReservationsByMemberId(int memberId) {
        List<Reservation> allReservations = loadAllReservations();
        List<Reservation> remainingReservations = new ArrayList<>();
        int removedCount = 0;
        
        // Find reservations that don't belong to this member
        for (Reservation r : allReservations) {
            if (r.getMemberId() != memberId) {
                remainingReservations.add(r);
            } else {
                removedCount++;
            }
        }
        
        // If no reservations were found for this member
        if (removedCount == 0) {
            System.out.println("No reservations found for member ID: " + memberId);
            return 0;
        }
        
        // Write the remaining reservations back to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RESERVATION_FILE))) {
            for (Reservation r : remainingReservations) {
                writer.write(r.getReservationId() + "," + r.getMemberId() + "," + 
                            r.getBook() + "," + r.getReservationStatus());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error updating reservation file: " + e.getMessage());
            return 0;
        }
        
        return removedCount;
    }
}