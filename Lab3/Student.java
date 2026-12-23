package Lab3;

public class Student extends Person{
    private int rollno;
    private double marks[];

    static int count;

    static {
        count = 0;
    }

    Student() {
        this(0, "", 0, new double[0]);
    }

    Student(int rollno) {
        this(rollno, "", 0, new double[0]);
    }

    Student(int rollno, double marks[]) {
        this(rollno, "", 0, marks);
    }

    Student(int rollno, String name, int age, double marks[]) {
        super(name, age);
        this.rollno = rollno;
        this.marks = marks;
        count++;
    }

    int getRollno() {
        return rollno;
    }

    double[] getMarks() {
        return marks;
    }

    void setRollno(int rollno) {
        this.rollno = rollno;
    }

    void setMarks(double marks[]) {
        this.marks = marks;
    }

    public String toString() {
        return "RollNo = " + rollno + "\n" + super.toString();
    }

    void displayDetails() {
        System.out.println(toString());
        System.out.print("Marks = ");

        for (double m : marks) {
            System.out.print(m + " ");
        }

        System.out.println();
    }

    static String getCount() {
        return "Number of Student objects created = " + count;
    }
}
