package Loops;

import java.util.Scanner;

public class StrongNUm {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int n=sc.nextInt();
        sc.close();
        int k=n;
        int sum=0;
        while (k!=0) {
            int h=k%10;
            int f=1;
            for (int i =1; i <=h; i++) {
                f*=i;
            }
            sum+=f;
            k/=10;
        }
        System.out.println(n==sum? "Strong NUmber" : "Not a Strong Number");
    }
}
