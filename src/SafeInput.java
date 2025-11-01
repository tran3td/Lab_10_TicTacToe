import java.util.Scanner;

public class SafeInput {

    public static int getRangedInt(Scanner in, String prompt, int low, int high) {
        int result;
        do {
            System.out.print(prompt);
            while (!in.hasNextInt()) {
                in.nextLine();
                System.out.print("Please enter a number: ");
            }
            result = in.nextInt();
            in.nextLine(); // clear
            if (result < low || result > high) {
                System.out.println("Number must be between " + low + " and " + high);
            }
        } while (result < low || result > high);
        return result;
    }

    public static boolean getYNConfirm(Scanner in, String prompt) {
        String resp;
        while (true) {
            System.out.print(prompt);
            resp = in.nextLine().trim().toUpperCase();
            if (resp.equals("Y") || resp.equals("YES")) {
                return true;
            } else if (resp.equals("N") || resp.equals("NO")) {
                return false;
            } else {
                System.out.println("Please enter Y or N.");
            }
        }
    }
}