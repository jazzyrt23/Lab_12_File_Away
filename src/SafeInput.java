import java.util.Scanner;

public class SafeInput {

    private static Scanner in = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt) {
        String input = "";
        do {
            System.out.print(prompt);
            input = in.nextLine();
        } while (input.length() == 0);
        return input;
    }

    public static int getRangedInt(String prompt, int low, int high) {
        int result = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            if (in.hasNextInt()) {
                result = in.nextInt();
                if (result >= low && result <= high) {
                    valid = true;
                } else {
                    System.out.println("Error: Number must be between " + low + " and " + high);
                }
            } else {
                System.out.println("Error: Please enter a valid number.");
            }
            in.nextLine(); // clear buffer
        }
        return result;
    }

    public static boolean getYNConfirm(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = in.nextLine().toLowerCase();
            if (input.equals("y"))
                return true;
            else if (input.equals("n"))
                return false;
            else
                System.out.println("Enter Y or N.");
        }
    }
}
