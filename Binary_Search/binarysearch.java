package Binary_Search;

import java.util.Scanner;

public class binarysearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size:");
        int n=sc.nextInt();
        int [] a=new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        }
        System.out.print("enter target:");
        int k=sc.nextInt();
        sc.close();
        int r=binarYSearch(a,k);
        System.out.println(r!=-1 ? k + " is at index "+ r : "not present");
    }
    public static int binarYSearch(int[] a,int k){
        int l=0;
        int h=a.length-1;
        int idx=-1;
        // while(l<=h){
        //     int min=(l+h)/2;
        //     if (a[min]==k) return min;
        //     else if(a[min]<k) l=min+1;
        //     else h=min-1;
        // }

        
        while (l<=h) {
            int min=(l+h)/2;
            if (a[min]>k) h=min-1;
            else if (a[min]<k) l=min+1;
            else {
                idx=min;
                h=min-1;
            }
        }
        return idx;
    }
}
