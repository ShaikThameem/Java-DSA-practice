package Arrays;
import java.util.Scanner;
import java.util.Vector;
public class AddingOne {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size:");
        int n=sc.nextInt();
        Vector <Integer> a=new Vector<>();
        for (int i = 0; i < n; i++) {
            System.out.print("enter number:");
            a.add(sc.nextInt());
        }
        sc.close();
        for (int i = n - 1; i >= 0; i--) {
        if (a.get(i) < 9) {
            a.set(i, a.get(i) + 1);
            break;
        } else {
            a.set(i, 0);

            if (i == 0) {
                a.add(0, 1);
            }
        }
        }
        System.out.println(a);
    }
}
