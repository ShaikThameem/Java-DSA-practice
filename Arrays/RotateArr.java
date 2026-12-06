package Arrays;

import java.util.Scanner;

public class RotateArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        System.out.print("enter the rotation of array:");
        int r=sc.nextInt();
        sc.close();
        r%=n;
        Rev(a,0,r-1);
        Rev(a, r, n-1);
        Rev(a,0,n-1);
        for (int i : a) {
            System.out.print(i+" ");
        }
    }
    public static int [] Rev(int []a,int i,int j){
        while(i<j){
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
            i++;
            j--;
        }
        return a;
    }
}
