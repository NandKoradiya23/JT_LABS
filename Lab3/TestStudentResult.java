package Lab3;
import java.util.*;
public class TestStudentResult {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

    //    Student s1 = new Student(100, "ABC", 20,
    //             new double[]{78, 86, 88, 67, 92});

    //    Student s2 = new Student(101, "XYZ", 21,
    //             new double[]{85, 90, 76, 88, 95});

    //    Student s3 = new Student(102, "PQR", 19,
    //             new double[]{65, 70, 75, 80, 85});

        Student s[] = new Student[3];
        for (int i = 0; i < 3; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Enter Roll Number: ");
            int rollno = sc.nextInt();

            System.out.print("Enter Name: ");
            String name = sc.next();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            double marks[] = new double[5];

            System.out.println("Enter marks of 5 subjects:");

            for (int j = 0; j < 5; j++) {
                marks[j] = sc.nextDouble();
            }

            s[i] = new Student(rollno, name, age, marks);
        }

        StudentResult result = new StudentResult();

        try {
            double avg = result.calculateAverage(s[2]);
            System.out.println("Average of Student 1 is : "+avg);
        } catch (InvalidMarksException e) {
            System.out.println("Error : "+e.getMessage());
        }
        finally{
            System.out.println("Average calculation of student 1 is completed (Finally Block)");
        }
    }
}
