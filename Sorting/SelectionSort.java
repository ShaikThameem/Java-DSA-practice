package Sorting;

import java.util.Scanner;

public class SelectionSort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        } 
        sc.close();
        for ( int i=0; i < a.length-1; i++) {
            int min=mini(a, i);
            for (int j = i; j < a.length; j++) {
                if (j==min) {
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
            for (int l : a) {
            System.out.print(l+" ");
        }
        System.out.println();
        }
        
    }
    public static int mini(int []a,int i){
        int min=a[i];
        for (int k = i; k < a.length-1; k++) {
            if (a[k+1]<min) {
                min=a[k+1];
            }
        }
        int y=1;
        for (int j = i; j < a.length; j++) {
            if(min==a[j]) y= j;
        }
        return y;
    }
}