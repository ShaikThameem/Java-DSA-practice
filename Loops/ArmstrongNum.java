package Loops;

import java.util.Scanner;

public class ArmstrongNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a  number:");
        int num=sc.nextInt();
        sc.close();
        int dup=num;
        int count=0;
        do{
            dup/=10;
            count++;
        }while (dup!=0);
        dup=num;
        int sum=0;
        while (dup!=0) {
            sum+=(int)Math.pow((dup%10),count);
            dup/=10;
        }
        if (sum == num) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is not an Armstrong number.");
        }
    }
}
