package Loops;

import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number:");
        int a=sc.nextInt();
        System.out.print("enter a number:");
        int b=sc.nextInt();
        sc.close();
        System.out.println("LCM:"+lcm(a,b));
    }
    public static int lcm(int a, int b) {
    int max = Math.max(a, b);
    // while (max % a != 0 || max % b != 0) {
    //     max += Math.max(a, b);
    //     // max++;
    // }
    // return max;

    while (true) {
        if (max % a == 0 && max % b == 0) 
            {
            return max;
            }
        // max++;
        max += Math.max(a, b);
        }
    
    }
}
