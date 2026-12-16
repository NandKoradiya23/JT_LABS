// Write a Java program that takes Name, Roll No and marks of 5 subjects as input and gives a formatted output as:
// Name: ABCD
// Roll No. : 1
// Average: 84
// Also display the grade (e.g. A, B, C…etc) using the average.
import java.util.*;
public class p4{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String name,grade;
        int rollno,sum=0;
        int marks[] = new int[10];
        System.out.println("Enter your Name : ");
        name = sc.next();
        System.out.println("ENter your roll no : ");
        rollno = sc.nextInt();
        for(int i=0;i<5;i++)
        {
            System.out.println("Enter marks for subject number : "+i);
            marks[i] = sc.nextInt();
            sum = sum + marks[i];
            
        }
        float average = sum/5;

        if(average>90&&average<100)
        {
            grade="A";
        }
        else if(average>70&&average<90)
        {
            grade="B";
        }
        else if(average>50&&average<70)
        {
            grade="C";
        }
         else if(average>30&&average<50)
        {
            grade="D";
        }
        else (average>0&&average<30)
        {
            grade="F";
        }
        System.out.println("Name : "+name);
        System.out.println("Rollno : "+ rollno);
        System.out.println("Average : "+average);
        System.out.println("Grade : "+grade );
        
    }
}