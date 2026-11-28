package Loops;
import java.util.Scanner;
public class power {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the base: ");
        int a=sc.nextInt();
        System.out.print("Enter the exponent: ");
        int b=sc.nextInt();
        sc.close();
        int result=1;
        for(int i=1;i<=b;i++){
            result*=a;
        }
        System.out.println("Result: " + result);
    }
}
