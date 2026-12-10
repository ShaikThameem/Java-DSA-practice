package Sorting;

import java.util.Scanner;
// import java.util.Vector;
public class Move_0_toEnd {
    public static void main(String[] args) {
        // int []a={1,0,2,0,3,0,4,5};
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        sc.close();
        // for (int i = 0; i < a.length-1; i++) {
        //     int swap=0;
        //     for (int j = 0; j < a.length-1-i; j++) {
        //         if (a[j]==0) {
        //             a[j]=a[j+1];
        //             a[j+1]=0;
        //             swap++;
        //         }
        //     }
        //     if(swap==0) break;
        // }
        // for (int i : a) System.out.print(i+" ");
        // System.out.println();

        //  TIME LIMIT EXCEDED FOR THE ABOVE CODE 

        // Vector<Integer> ar=new Vector<>();
        // int j=0;
        // for (int i = 0; i < a.length; i++) {
        //     if (a[i]!=0) {
        //         ar.add(j,a[i]);
        //         j++;
        //     }
        //     else {
        //         ar.add(a[i]);
        //     }
        // }
        // System.out.println(ar);
        // System.out.println();
        //  for(int i=0; i<n; i++){
        //     a[i]=ar.get(i);
        // }
        // for (int i : a) System.out.print(i+" ");
        // System.out.println();

        int j=0;
        for (int i = 0; i < a.length; i++) {
                if (a[i]!=0) {
                    if (i!=j) {
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                    }
                    j++;
                }
                 
        }
        for (int i : a) System.out.print(i+" ");
        System.out.println();
    }
}
