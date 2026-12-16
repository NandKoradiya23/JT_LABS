import java.util.*;
public class p5{
    public static void main(String args[])
    {
        int arr[] = new int[100];
        int n=0;
        System.out.println("Enter the Number of element you want to enter : ");
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();

        for(int i = 0 ;i<n;i++)
        {
            System.out.println("Enter element number "+(i+1));
            arr[i]=sc.nextInt();
        }

        calculateSumOfEvenNumbers(arr);

    }
    public static void calculateSumOfEvenNumbers(int a[])
    {
        int evenSum=0;
        for(int i =0;i<a.length;i++)
        {
            if(a[i]%2==0)
            {
                evenSum = evenSum + a[i];
            }
        }

        System.out.println("The Sum of even number is : "+evenSum);
    }
}
