package Sorting;

import java.util.Scanner;
import java.util.Arrays;
public class twoSum {
    public static void main(String[] args) {
        //Time complexity O(nlog n)
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter number:");
            a[i]=sc.nextInt();
        } 
        Arrays.sort(a);
        System.out.print("enter target sum:");
        int target=sc.nextInt();
        sc.close();
        int i=0;
        int j=a.length-1;
        while(i<j){
            int sum=a[i]+a[j];
            if(sum==target){
                System.out.println("indices are:"+i+" "+j);
                // break;
                i++;
                j--;
            }
            else if(sum<target){
                i++;
            }
            else{
                j--;
            }
        }

    }
}
