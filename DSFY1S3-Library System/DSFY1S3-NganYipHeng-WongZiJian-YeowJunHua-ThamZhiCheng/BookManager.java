import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookManager{
    
    public static void displayBooks(){
    try(BufferedReader bookReader = new BufferedReader(new FileReader("books.txt"))){
                     String line;
                     int count = 1;//Counter

                    System.out.println("=============List of Books=============");
                    while ((line = bookReader.readLine()) != null) {
                        String[] parts = line.split(",");

                        if(parts.length >= 5){
                            String bName = parts[0];
                            String bAuthor = parts[1];
                            String bGenre = parts[2];
                            int bYear = Integer.parseInt(parts[3]);
                            double bPrice = Double.parseDouble(parts[4]);

                            System.out.println("Book #" + count++);
                            System.out.println("Name: " + bName);
                            System.out.println("Author: " + bAuthor);
                            System.out.println("Genre: " + bGenre);
                            System.out.println("Publication Year: " + bYear);
                            System.out.println("Price: RM" + String.format("%.2f", bPrice));
                            System.out.println("-----------------------------------"); 
                        }
                    }
                }

                catch(IOException e) {
                        System.out.println("An Error Occured Reading books.txt." + e.getMessage());
                }
    }

    // Delete a book by number from books.txt and bookcopy.txt
    public static void deleteBookByIndex(int bookIndex) {
        List<String> allBooks = new ArrayList<>();
        String bookNameToDelete = null;

        // Read all books into memory
        try (BufferedReader bookReader = new BufferedReader(new FileReader("books.txt"))) {
            String line;
            while ((line = bookReader.readLine()) != null) {
                allBooks.add(line);
            }
        } catch (IOException e) {
            System.out.println("Failed to read books.txt: " + e.getMessage());
            return;
        }

        // error handling
        if (bookIndex < 1 || bookIndex > allBooks.size()) {
            System.out.println("Invalid book number selected.");
            return;
        }

        // Get book name to delete for matching in bookcopy.txt
        String[] parts = allBooks.get(bookIndex - 1).split(",");
        if (parts.length >= 1) {
            bookNameToDelete = parts[0];
        }

        // Remove book from list and rewrite books.txt
        allBooks.remove(bookIndex - 1);
        try (BufferedWriter bookWriter = new BufferedWriter(new FileWriter("books.txt"))) {
            for (String b : allBooks) {
                bookWriter.write(b);
                bookWriter.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to update books.txt: " + e.getMessage());
            return;
        }

        // Now remove corresponding bookcopies
        if (bookNameToDelete != null) {
            List<String> updatedCopies = new ArrayList<>();
            try (BufferedReader copyReader = new BufferedReader(new FileReader("book_copies.txt"))) {
                String line;
                while ((line = copyReader.readLine()) != null) {
                    // Format: copyID,status,bookName
                    String[] copyParts = line.split(",");
                    if (copyParts.length >= 3 && !copyParts[2].equalsIgnoreCase(bookNameToDelete)) {
                        updatedCopies.add(line);
                    }
                }
            } catch (IOException e) {
                System.out.println("Failed to read bookcopy.txt: " + e.getMessage());
                return;
            }

            try (BufferedWriter copyWriter = new BufferedWriter(new FileWriter("bookcopy.txt"))) {
                for (String copyLine : updatedCopies) {
                    copyWriter.write(copyLine);
                    copyWriter.newLine();
                }
            } catch (IOException e) {
                System.out.println("Failed to update bookcopy.txt: " + e.getMessage());
                return;
            }

            System.out.println("Book and all its copies were successfully deleted.");
        }
    }

    public static void addBook(){
                Scanner scanner = new Scanner(System.in);
                System.out.print("\nEnter The Name of the Book:");
                String bookName = scanner.nextLine();

                System.out.print("\nEnter the Name of the Author:");
                String author = scanner.nextLine();

                System.out.print("\nEnter the Genre of the Book:");
                String genre = scanner.nextLine();

                System.out.print("\nEnter the Publication Year of the book:");
                int publicationYear = scanner.nextInt();
                scanner.nextLine();

                System.out.print("\nEnter the Price of the book:");
                double price = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("\nEnter the Quantity of the book:");
                int quantity = scanner.nextInt();
                scanner.nextLine();

                Book newBook = new Book(bookName, author, genre, publicationYear, price, quantity);
                //Make a Counter for CopyID
                for (int i = 1; i <= quantity; i++) {
                String copyID = newBook.getName() + "-copy" + i;
                BooksCopy newBookCopy = new BooksCopy(copyID, true, newBook); // Assuming true means available
                
                // Save to copyID file
                try (BufferedWriter copyWriter = new BufferedWriter(new FileWriter("book_copies.txt", true))) {
                copyWriter.newLine();
                copyWriter.write(copyID + "," + true + "," + bookName + "," + author + "," + genre + "," + publicationYear + "," + price);
                System.out.println("New book copy created: " + copyID);
                }       
                
                catch (IOException e) {
                System.out.println("Error writing to book_copies.txt: " + e.getMessage());
                }
    }
                // Save to books.txt
                try (BufferedWriter bookWriter = new BufferedWriter(new FileWriter("books.txt", true))) {
                bookWriter.newLine();
                bookWriter.write(bookName + "," + author + "," + genre + "," + publicationYear + "," + price + "," + quantity);
                System.out.println("New book added and saved to books.txt.");
                } 
                
                catch (IOException e) {
                System.out.println("Error writing to books.txt: " + e.getMessage());
                }
    }
}