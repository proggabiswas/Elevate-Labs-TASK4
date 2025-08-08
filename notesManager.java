import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class notesManager {
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== Text-Based Notes Manager ====");
            System.out.println("1. Add Note");
            System.out.println("2. View All Notes");
            System.out.println("3. Search Notes");
            System.out.println("4. Delete Note");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> addNote(sc);
                case 2 -> viewNotes();
                case 3 -> searchNotes(sc);
                case 4 -> deleteNote(sc);
                case 5 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }

    // Write a note to the file
    private static void addNote(Scanner sc) {
        System.out.println("\nEnter your note (single line):");
        String note = sc.nextLine();

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) { // true = append mode
            fw.write(note + System.lineSeparator());
            System.out.println("Note saved successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Read and display notes from the file
    private static void viewNotes() {
        System.out.println("\n==== Your Notes ====");

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("(No notes found. Add some first!)");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int lineNum = 1;
            while ((line = br.readLine()) != null) {
                System.out.println(lineNum++ + ". " + line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Search notes by keyword
    private static void searchNotes(Scanner sc) {
        System.out.print("\nEnter keyword to search: ");
        String keyword = sc.nextLine().toLowerCase();

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("(No notes found. Add some first!)");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int lineNum = 1;
            boolean found = false;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(keyword)) {
                    System.out.println(lineNum + ". " + line);
                    found = true;
                }
                lineNum++;
            }
            if (!found) {
                System.out.println("No matching notes found.");
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Delete a specific note
    private static void deleteNote(Scanner sc) {
        List<String> notes = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("(No notes found to delete!)");
            return;
        }
    
        // Read all notes into list
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                notes.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        // Display notes
        if (notes.isEmpty()) {
            System.out.println("(No notes found to delete!)");
            return;
        }

        System.out.println("\n==== Your Notes ====");
        for (int i = 0; i < notes.size(); i++) {
            System.out.println((i + 1) + ". " + notes.get(i));
        }

        // Ask for note number to delete
        System.out.print("\nEnter note number to delete: ");
        int noteNum;
        try {
            noteNum = Integer.parseInt(sc.nextLine());
            if (noteNum < 1 || noteNum > notes.size()) {
                System.out.println("Invalid note number.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Enter a number.");
            return;
        }

        // Remove and save back to file
        notes.remove(noteNum - 1);

        try (FileWriter fw = new FileWriter(FILE_NAME, false)) { // overwrite mode
            for (String n : notes) {
                fw.write(n + System.lineSeparator());
            }
            System.out.println("Note deleted successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
