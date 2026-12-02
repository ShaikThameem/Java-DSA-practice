package Loops;

import java.util.Scanner;

public class PrimNumBtwIntrv {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int num1=sc.nextInt();
        System.out.print("enter a number:");
        int num2=sc.nextInt();
        sc.close();

        System.out.println("Prime numbers between" +num1 +"and"+ num2 +" are:");
        int count=0;
        for (int i = num1+1; i <num2; i++) {
            boolean isPrime=true;
            for (int j = 2; j <=i/2; j++) {
                if (i%j==0) isPrime=false;
            }
            if(isPrime==true) {
                count++;
                System.out.print(i+" ");
            }
        }
        System.out.println();
        System.out.println("number of prime numbers:"+ count);
    }
}
