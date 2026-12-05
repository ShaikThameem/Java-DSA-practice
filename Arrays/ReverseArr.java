package Arrays;

import java.util.Scanner;

public class ReverseArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        int s=a.length;
        sc.close();
        for (int i = 0; i < a.length/2; i++) {
            int temp=a[i];
            a[i]=a[s-i-1];
            a[s-i-1]=temp;
        }
        // int i=0;
        // int j=s-1;
        // while (i<j) {
        //     int temp=a[i];
        //     a[i]=a[j];
        //     a[j]=temp;
        //     i++;
        //     j--;
        // }
        System.out.print("Reversed array:");
        for (int k : a) {
            System.out.print(k+" ");
        }
        System.out.println();
    }
}
