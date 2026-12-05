package Arrays;

import java.util.Scanner;

public class MinOfArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        sc.close();
        int min=a[0];
        // int min=Integer.MAX_VALUE;
        for (int i = 0; i < a.length; i++) {
            if (a[i]<min) {
                min=a[i];
            }
        }
        System.out.println("minimun value: "+min);
    }
}
