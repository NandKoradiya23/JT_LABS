package Lab3;

import java.util.*;

public class TestStudent {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Student s[] = new Student[3];

     
        
        s[0] = new Student(100, "ABC", 20,
                new double[]{78, 86, 88, 67, 92});

        s[1] = new Student(101, "XYZ", 21,
                new double[]{85, 90, 76, 88, 95});

        s[2] = new Student(102, "PQR", 19,
                new double[]{65, 70, 75, 80, 85});
        

        // for (int i = 0; i < 3; i++) {

        //     System.out.println("\nEnter details of Student " + (i + 1));

        //     System.out.print("Enter Roll Number: ");
        //     int rollno = sc.nextInt();

        //     System.out.print("Enter Name: ");
        //     String name = sc.next();

        //     System.out.print("Enter Age: ");
        //     int age = sc.nextInt();

        //     double marks[] = new double[5];

        //     System.out.println("Enter marks of 5 subjects:");

        //     for (int j = 0; j < 5; j++) {
        //         marks[j] = sc.nextDouble();
        //     }

        //     s[i] = new Student(rollno, name, age, marks);
        // }

        double maxAvg = -1;
        int index = 0;

        for (int i = 0; i < 3; i++) {

            double sum = 0;

            for (double m : s[i].getMarks()) {
                sum += m;
            }

            double avg = sum / s[i].getMarks().length;

            if (avg > maxAvg) {
                maxAvg = avg;
                index = i;
            }
        }

        System.out.println("\nStudent with Highest Average:");
        s[index].displayDetails();

        System.out.println("Average Marks = " + maxAvg);
        Student s4 = new Student(23,"Nand",19,new double[]{89,78,56,79,95});
        System.out.println(Student.getCount());

        sc.close();
    }
}