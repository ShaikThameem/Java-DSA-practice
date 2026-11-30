package Loops;
import java.util.Scanner;
public class PalindromNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a odd number:");
        int n=sc.nextInt();
        sc.close();
        int r=0;
        int d=n;
        while(n!=0){
            r=r*10+(n%10);
            n/=10;
        }
        if (r==d) System.out.println("Palindrome number");
        else System.out.println("not a Palindrome number");
    }
}
