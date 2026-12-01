package Loops;

import java.util.Scanner;

public class perfectNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a  number:");
        int num=sc.nextInt();
        sc.close();
        int sum=0;
        for (int i = 1; i <=num/2 ; i++) {
            if (num%i==0) sum+=i;
        }
        if(sum==num) System.out.println("Perfect Number");
        else System.out.println("not a Perfect Number");
    }
}
