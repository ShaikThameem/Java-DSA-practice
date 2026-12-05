package Patterns;

import java.util.Scanner;

public class HollowPyramid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        sc.close();
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <n+1-i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <=2*i-1; j++) {
                // System.out.print(j==1|| j==2*i-1 || i==n || j==i? "* " : "  ");
                System.out.print(j==1 || i==n || j==2*i-1 ? "* " : "  ");
            }
            System.out.println();
        }
    }
}
