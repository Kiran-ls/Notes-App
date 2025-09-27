import java.io.*;
import java.util.*;

public class NotesApp {
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Notes App ---");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Delete Note");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter your note: ");
                    String note = sc.nextLine();
                    writeNote(note);
                    break;

                case 2:
                    readNotes();
                    break;

                case 3:
                    deleteNote();
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Write note to file (append mode)
    private static void writeNote(String note) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(note);
            System.out.println("Note saved successfully.");

        } catch (IOException e) {
            System.out.println("Error writing note: " + e.getMessage());
        }
    }

    // Read notes from file
    private static List<String> getNotes() {
        List<String> notes = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return notes;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                notes.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading notes: " + e.getMessage());
        }
        return notes;
    }

    private static void readNotes() {
        List<String> notes = getNotes();

        if (notes.isEmpty()) {
            System.out.println("No notes found.");
            return;
        }

        System.out.println("\n--- Your Notes ---");
        for (int i = 0; i < notes.size(); i++) {
            System.out.println((i + 1) + ". " + notes.get(i));
        }
    }

    // Delete note from file
    private static void deleteNote() {
        List<String> notes = getNotes();

        if (notes.isEmpty()) {
            System.out.println("No notes to delete.");
            return;
        }

        readNotes(); // show current notes
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the note number to delete: ");
        int num = sc.nextInt();

        if (num < 1 || num > notes.size()) {
            System.out.println("Invalid note number.");
            return;
        }

        notes.remove(num - 1); // remove selected note

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (String note : notes) {
                pw.println(note);
            }
            System.out.println("Note deleted successfully.");
        } catch (IOException e) {
            System.out.println("Error deleting note: " + e.getMessage());
        }
    }
}
