package Basics;
public class m { 
    public static void main(String[] args) {

        int n = 14;
        int m = 4;

        int lower = (n / m) * m;
        int upper;

        if (n >= 0) {
            upper = lower + m;
        } else {
            upper = lower - m;
        }

        if (Math.abs(n - lower) < Math.abs(n - upper)) {
            System.out.println(lower);
        } else {
            System.out.println(upper);
        }
    }
}