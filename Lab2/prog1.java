import java.util.*;
public class prog1 {
    public static void main(String[] args) {
        String str="" ;
        int count=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string : ");
        str=sc.next();
        
               
        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == 'h' && str.charAt(i + 1) == 'i') {
                count++;
            }
        }
        System.out.println("The number of hi in the string '"+str+"' are "+count);
    }

}
