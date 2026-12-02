package Patterns;

import java.util.Scanner;

public class Pyramid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        sc.close();
        // int a=1;
        // for (int i = 1; i <=n; i++) {
        //     for (int j = 1; j <n+1-i; j++) {
        //         System.out.print("  ");
        //     }
        //     for (int j = 1; j <=a; j++) {
        //         System.out.print("* ");
        //     }
        //     a+=2;
        //     System.out.println();
        // }
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <n+1-i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <=1+2*(i-1); j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
