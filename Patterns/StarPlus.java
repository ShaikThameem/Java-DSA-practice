package Patterns;
import java.util.Scanner;
public class StarPlus {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a odd number:");
        int n=sc.nextInt();
        sc.close();
        if (n%2==0) {
            System.out.println("Only odd numbers are allowed ");
        }
        else {
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if (i==(n+1)/2 || j==(n+1)/2)  System.out.print("* ");   
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
}
