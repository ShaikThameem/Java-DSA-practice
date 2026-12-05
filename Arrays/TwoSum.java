package Arrays;

import java.util.Scanner;

public class TwoSum {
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
        int sum=sc.nextInt();
        sc.close();
        boolean found=false;
        for (int i = 0; i < a.length-1; i++) {
            for (int j = i+1; j < a.length; j++) {
                if (a[i]+a[j]==sum) {
                    System.out.println("requred sum acheived with index no:"+i+"and"+j);
                    found=true;
                    break;
                }
            }
        }
        if (found==false) System.out.println("no required sum acheived");
    }
}
