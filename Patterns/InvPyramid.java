package Patterns;

import java.util.Scanner;

public class InvPyramid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        sc.close();
        int a=n;
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j<i; j++) {
                System.out.print("  ");
            } 
            for (int j = 1; j <=2*a-1; j++) {
                System.out.print("* ");
            }
            a--;
            System.out.println();
        }
    }
}
