package Conditionals;
import java.util.Scanner;
public class leapYear {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a year: ");
        int a=sc.nextInt();
        sc.close();
        if(a%4==0 && a%100!=0 || a%400==0){
            System.out.println(a + " is a leap year.");
        }
        else{
            System.out.println(a + " is not a leap year.");
        }

    }
}
