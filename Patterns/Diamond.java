package Patterns;

import java.util.Scanner;

public class Diamond {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        sc.close();
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <n+1-i; j++) System.out.print(" ");
            for (int j = 1; j <=2*i-1; j++) System.out.print("*");
            System.out.println();
        }
        int a=n-1;
        for (int i = 1; i <=n-1; i++) {
            for (int j = 0; j <i; j++) System.out.print(" ");
            for (int j =2*a-1; j>=1; j--) System.out.print("*");
            a--;
            System.out.println();
        }
        System.out.println();
        //
        int nsp=n-1;
        int nst=1;
        for (int i=1;i<=n; i++) {
            for (int j = 1; j <=nsp; j++) System.out.print(" ");
            for (int j = 1; j <=nst; j++) System.out.print("*");
            nsp--;
            nst+=2;
            System.out.println();
        }
        nsp=1;
        nst=2*(n-1)-1;
        for (int j =1; j <=n-1; j++) {
            for (int j2 = 1; j2 <=nsp; j2++) System.out.print(" ");
            for (int k =1; k <=nst; k++) System.out.print("*");
            nst-=2;
            nsp++;
            System.out.println();
        }
    }
}
