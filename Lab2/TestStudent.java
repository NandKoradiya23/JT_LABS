import java.util.Scanner;

public class TestStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studentClass s1 = new studentClass(23,"Nand",new int[]{45,32,45,34,39});
        s1.displayStudent();

        studentClass s[] = new studentClass[3];
              for (int i = 0; i < 3; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            int marks[] = new int[5];

            System.out.println("Enter marks of 5 subjects:");
            for (int j = 0; j < 5; j++) {
                marks[j] = sc.nextInt();
            }

            s[i] = new studentClass(roll, name, marks);
        }

        float avg1=s[0].findAverage(),avg2=s[1].findAverage(),avg3=s[2].findAverage();
        if(avg1>avg2&&avg1>avg3)
        {
            System.out.println("Student "+s[0].name+" has highest average");
        }
        else if(avg2>avg1&&avg2>avg3)
        {
            System.out.println("Student "+s[1].name+" has highest average");
        }
        else{
            System.out.println("Student "+s[2].name+" has highest average");
        }

    }
}
