package Loops;
import java.util.Scanner;
public class ReverseNum {
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("enter a number:");
    int r=0;
    int n=sc.nextInt();
    sc.close();
    while(n!=0){
      r=r*10+n%10;
      n/=10;
    }
    System.out.println("reverse of the number is: " + r);
   }
}