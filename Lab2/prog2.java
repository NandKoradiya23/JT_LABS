import java.util.Scanner;

public class prog2{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        String reversed = new StringBuilder(input).reverse().toString();

        if(input.equalsIgnoreCase(reversed))
        {
            System.out.println("String is Pallindrome");
        }
        else{
            System.out.println("String is not Pallindrome");
        }
        

        scanner.close();
    }
}
