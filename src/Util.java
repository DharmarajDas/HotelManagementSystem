import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Util {
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

    public static int validateInt(String msg) {
        int val;
        while (true) {
            System.out.print(msg);
            try {
                val = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Enter number.");
            }
        }
        return val;
    }

    public static String validateName(String msg) {
        String name;
        while (true) {
            System.out.print(msg);
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) break;
            System.out.println("❌ Name cannot be empty.");
        }
        return name;
    }

    public static String validateMobile(String msg) {
        String mobile;
        while (true) {
            System.out.print(msg);
            mobile = scanner.nextLine().trim();
            if (mobile.matches("\\d{10}")) break;
            System.out.println("❌ Mobile must be 10 digits.");
        }
        return mobile;
    }

    public static String validateIdProof(String msg) {
        String id;
        while (true) {
            System.out.print(msg);
            id = scanner.nextLine().trim();
            if (!id.isEmpty()) break;
            System.out.println("❌ ID cannot be empty.");
        }
        return id;
    }

    public static String formatDate(LocalDateTime dt) {
        if (dt == null) return "-";
        return dt.format(formatter);
    }

    public static void printHeader(String... headers) {
        for (String h : headers) System.out.printf("%-12s", h);
        System.out.println();
        for (int i = 0; i < headers.length; i++) System.out.print("------------");
        System.out.println();
    }

    public static void printRow(String... values) {
        for (String v : values) System.out.printf("%-12s", v);
        System.out.println();
    }
}