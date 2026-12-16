public class studentClass {
    public int rollno;
    public String name;
    public int[] marks;

    public studentClass(int rollno,String name,int marks[]){
        this.rollno=rollno;
        this.name=name;
        this.marks=marks;
    }

    float findAverage()
    {
        int sum=0;
        float average=0;
        for(int i=0;i<marks.length;i++)
        {
            sum+=marks[i];
        }
            average=sum/(marks.length);
            return average;
    }

    void displayStudent()
    {
        System.out.println("Name :"+name);
        System.out.println("Rollno :"+rollno);
        System.out.println("Marks : ");
        for(int i=0;i<marks.length;i++)
        {
            System.out.println("Mark of subject "+i+" is "+marks[i]);
        }
    }
}
