package Arrays;

import java.util.Scanner;
import java.util.Arrays;
public class MissingInArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length-1; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        sc.close();
        Arrays.sort(a);
        int sum=0;
        for (int i = 0; i < a.length; i++) {
            sum+=a[i];
        }
        int s=(n*(n+1))/2;
        System.out.println("Missing Element: "+(s-sum));
    }
}
