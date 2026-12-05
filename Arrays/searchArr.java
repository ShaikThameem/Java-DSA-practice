package Arrays;

import java.util.Scanner;

public class searchArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        System.out.print("enter the number:");
        int k=sc.nextInt();
        sc.close();
        boolean found=false;
        for (int i = 0; i < a.length; i++) {
            if (k==a[i]) {
                found=true;
                break;
            }
        }
        System.out.println(found ? k+" is found in the array" : k+" is not found in the array");
    }
}
