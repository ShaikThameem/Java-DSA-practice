package Loops;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a numeber:");
        int a =sc.nextInt();
        sc.close();
        int result=1;
        if(a<0){
            System.out.println("factorial of negative number is not possible");
        }
        else if(a==0){
            System.out.println("factorial of 0 is 1");
        }
        else{
            for(int i=1;i<=a;i++){
                result*=i;
            }
            System.out.println(result);
        }
    }
        
}
