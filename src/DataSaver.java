import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DataSaver {
    public static void main(String[] args) {
        ArrayList<String> records = new ArrayList<>();
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\n--- Enter New Record ---");

            String firstName = SafeInput.getNonZeroLenString("Enter First Name: ");
            String lastName = SafeInput.getNonZeroLenString("Enter Last Name: ");

            // Zero-padded ID (000001, 000002...)
            int id = SafeInput.getRangedInt("Enter ID Number (1-999999): ", 1, 999999);
            String formattedID = String.format("%06d", id);

            String email = SafeInput.getNonZeroLenString("Enter Email: ");
            int year = SafeInput.getRangedInt("Enter Year of Birth: ", 1900, 2025);

            // Create CSV line
            String csvLine = firstName + ", " + lastName + ", " + formattedID + ", " + email + ", " + year;
            records.add(csvLine);

            keepGoing = SafeInput.getYNConfirm("Add another record? (Y/N): ");
        }

        // Ask user for filename
        String fileName = SafeInput.getNonZeroLenString("Enter CSV file name (without extension): ") + ".csv";

        // Write file to src directory
        String filePath = System.getProperty("user.dir") + "/src/" + fileName;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String record : records) {
                writer.write(record);
                writer.newLine();
            }
            System.out.println("\nRecords saved successfully to: " + filePath);

        } catch (IOException e) {
            System.out.println("Error writing to file.");
            e.printStackTrace();
        }
    }
}
