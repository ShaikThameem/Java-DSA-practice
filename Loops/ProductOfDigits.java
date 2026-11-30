package Loops;
import java.util.Scanner;
public class ProductOfDigits {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        sc.close();
        int pro=1;
        while(n!=0){
            pro*=n%10;
            n/=10;
        }
        System.out.println("Product: " + pro);
    }
}
