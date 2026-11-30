package Patterns;
import java.util.Scanner;
public class hollowBox {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number:");
        int n=sc.nextInt();
        System.out.print("enter number:");
        int m=sc.nextInt();
        sc.close();
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=m;j++){
        //         if (i>1 && i<n) {
        //             if (j==1 || j==m) System.out.print("* ");
        //             else System.out.print("  ");
        //         }
        //         else System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=m; j++) {
                if ((i==1 || i==n)|| (j==1 || j==m)){
                    System.out.print("*"+" ");
                }
                else System.out.print(" "+" ");
            }
            System.out.println();
        }
    }
}
