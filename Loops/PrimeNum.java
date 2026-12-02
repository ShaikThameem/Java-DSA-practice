package Loops;

import java.util.Scanner;

public class PrimeNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int num=sc.nextInt();
        sc.close();
        boolean isPrime=true;
        for (int i = 2; i <=(int)Math.sqrt(num); i++) {
            if(num%i==0){
                isPrime=false;
                break;
            }
        }
        System.out.println(isPrime ? num+" is a prime number" : num+" is not a prime number");
    }
}
