package Arrays;

import java.util.Scanner;

public class SecondMax {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        System.out.print("enter sum value:");
        sc.close();
        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            if (a[i]>max) {
                smax=max;
                max=a[i];
            }
            else if (a[i]!=max && a[i]>smax) {
                smax=a[i];
            }
        }
        System.out.println("max value:"+max);
        System.out.println("second max value:" +smax);
    }
}
