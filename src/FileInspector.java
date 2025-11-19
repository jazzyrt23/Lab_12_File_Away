import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileInspector {
    public static void main(String[] args) {

        // Create file chooser and set it to open in the src folder
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File(System.getProperty("user.dir") + "/src"));

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            String fileName = selectedFile.getName();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            // TRY/CATCH required for NIO/File reading
            try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile))) {
                String line;

                while ((line = reader.readLine()) != null) {
                    System.out.println(line); // echo line to screen
                    lineCount++;

                    // count words
                    String[] words = line.trim().split("\\s+");
                    if (!line.trim().isEmpty()) {
                        wordCount += words.length;
                    }

                    // count characters
                    charCount += line.length();
                }

                // Summary Report
                System.out.println("\n----- FILE SUMMARY -----");
                System.out.println("File Name: " + fileName);
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);

            } catch (IOException e) {
                System.out.println("Error reading the file.");
                e.printStackTrace();
            }
        } else {
            System.out.println("No file selected.");
        }
    }
}
