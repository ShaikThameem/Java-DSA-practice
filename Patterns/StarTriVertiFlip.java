package Patterns;

import java.util.Scanner;

public class StarTriVertiFlip {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        sc.close();
        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j<n-i; j++) {
        //         System.out.print("  ");
        //     }
        //     for (int k = 0; k <=i; k++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=n; j++) {
                System.out.print((i+j)>n ? "* ":"  ");
            }
            System.out.println();
        }
    }
}
