package Patterns;

import java.util.Scanner;

public class OddNumTri {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        sc.close();
        for (int i = 0; i < n; i++) {
            int a=1;
            for (int j = 0; j <=i; j++) {
                System.out.print(a+" ");
                a+=2;
            }
            System.out.println();
        }
        System.out.println();
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(2*j-1+" ");
            }
            System.out.println();
        }
    }
}
