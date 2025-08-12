import java.io.*;      // For FileReader, FileWriter, BufferedReader, BufferedWriter
import java.util.Scanner; // For user input

public class NotesApp {

    // File where notes will be stored
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        // Menu runs until user selects Exit
        do {
            System.out.println("\n===== Notes Manager =====");
            System.out.println("1. View Notes");
            System.out.println("2. Add Note");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            // Read integer choice from user
            choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    // Show all saved notes
                    viewNotes();
                    break;
                case 2:
                    // Add a new note
                    System.out.print("Enter your note: ");
                    String note = sc.nextLine();
                    addNote(note);
                    break;
                case 3:
                    System.out.println("Exiting program... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 3); // Repeat menu until Exit

        sc.close(); // Close Scanner to free resources
    }

    /**
     * Reads all notes from the file and prints them.
     */
    private static void viewNotes() {
        try (
            FileReader fr = new FileReader(FILE_NAME); // Reads characters from file
            BufferedReader br = new BufferedReader(fr) // Reads efficiently line by line
        ) {
            String line;
            System.out.println("\n--- Your Notes ---");
            boolean empty = true; // To check if file has content

            while ((line = br.readLine()) != null) { // Read until no more lines
                System.out.println("- " + line);
                empty = false;
            }

            if (empty) {
                System.out.println("(No notes found)");
            }

        } catch (FileNotFoundException e) {
            // File doesn't exist yet
            System.out.println("(No notes file found. Add a note first.)");
        } catch (IOException e) {
            // Problem reading file
            System.out.println("Error reading notes: " + e.getMessage());
        }
    }

    /**
     * Writes a note to the file in append mode so old notes are not erased.
     */
    private static void addNote(String note) {
        try (
            FileWriter fw = new FileWriter(FILE_NAME, true); // true = append mode
            BufferedWriter bw = new BufferedWriter(fw)       // Efficient writing
        ) {
            bw.write(note); // Write note
            bw.newLine();   // Add newline after each note
            System.out.println("Note saved successfully!");

        } catch (IOException e) {
            // Problem writing file
            System.out.println("Error writing note: " + e.getMessage());
        }
    }
}
