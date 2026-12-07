package Arrays;

import java.util.Scanner;

public class Segregate0and1 {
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
        //TWO POINTER METHOD
        int i=0;
        int j=n-1;
        while (i<j) {
            if (a[i]==0) i++;
            else if (a[j]==1) j--;
            else if (a[i]==1 && a[j]==0) {
                a[i]=0;
                a[j]=1;
                i++;
                j--;
            }
        }
        for (int ele : a) {
                System.out.print(ele+" ");
            }
        System.out.println();
    }
}