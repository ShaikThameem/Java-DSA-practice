package Arrays;
import java.util.Scanner;
public class SumOfArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        int sum=0;
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
            sum+=a[i];
        }
        sc.close();
        System.out.println("sum: "+ sum);
    }
}
