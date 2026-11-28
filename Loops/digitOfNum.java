package Loops;
import java.util.Scanner;
public class digitOfNum {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a Number:");
        int a=sc.nextInt();
        sc.close();
        if (a==0) System.out.println(1);
        int i=0;
        while(a!=0){
            a/=10;
            i++;
        }
        System.out.println(i);
    }
}
