package Arrays;

import java.util.Scanner;

public class ReverPartOfArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        System.out.print("enter the indexes of array to reverse:");
        int f=sc.nextInt();
        int l=sc.nextInt();
        sc.close();
        int s=a.length;
        if (f<s && l<s && f<l){
            while (f<l) {
                int temp=a[f];
                a[f]=a[l];
                a[l]=temp;
                f++;
                l--;
            }
            for (int h : a) {
            System.out.print(h+" ");
            }
            System.out.println();
        }
        else {
            System.out.println( "enter the interval of indexes less than array length" );
        }
    }
}
