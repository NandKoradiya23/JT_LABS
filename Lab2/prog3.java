import java.util.*;
public class prog3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your full Name");
        String fullName = sc.nextLine().trim();


        String[] nameParts = fullName.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < nameParts.length - 1; i++) {
            result.append(Character.toUpperCase(nameParts[i].charAt(0))).append(".");
        }

        if (nameParts.length > 0) {
            result.append(nameParts[nameParts.length - 1]);
        }

        System.out.println("Output: " + result.toString());


    }
}
