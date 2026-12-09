package Sorting;

import java.util.Scanner;

public class bubbleSort{
    public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        sc.close();
        for (int i = 0; i < a.length-1; i++) {
            int swap=0;
            for (int j = 0; j < a.length-1-j; j++) {
                if (a[j]>a[j+1]) {
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                    swap++;
                }
            }
            if (swap==0) break;
        }
        for (int j : a) {
                System.out.print(j+" ");
            }
        System.out.println();
    }
}