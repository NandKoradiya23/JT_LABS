import java.util.Scanner;

public class prog4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the word in which you want to remove whitespace");
        String str = sc.nextLine();
        String updatedString = removeWhiteSpaces(str);
        System.out.println("Updated String :"+updatedString);
    }
    public static String removeWhiteSpaces(String str)
    {
    
        return str.replaceAll("\\s+", "");
    }
}
