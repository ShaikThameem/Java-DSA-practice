package Arrays;
import java.util.Scanner;
import java.util.Arrays;
public class WaveArr {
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
        Arrays.sort(a);
        Arrays.sort(a);

        for (int i = 0; i < n-1; i += 2) {
        int temp = a[i];
        a[i] = a[i+1];
        a[i+1] = temp;
        }
        // int i=0;
        // int j=1;
        // while (j<n) {
        //     int temp=a[i];
        //     a[i]=a[j];
        //     a[j]=temp;
        //     i+=2;
        //     j+=2;
        // }
        for (int l : a) {
            System.out.print(l+" ");
        }
    }
}
