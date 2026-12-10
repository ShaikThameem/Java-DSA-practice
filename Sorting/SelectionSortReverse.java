package Sorting;

import java.util.Scanner;

public class SelectionSortReverse {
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
        for (int i = 0; i < a.length-1; i++) {
            int max=i;
            for (int j = i; j < a.length; j++) {
                if (a[j]>a[max]) {
                    max=j;
                }
            }
            int temp=a[i];
            a[i]=a[max];
            a[max]=temp;
        }
        for (int l : a) {
            System.out.print(l+" ");
        }
    }
}
