package Sorting;
import java.util.Vector;
import java.util.Arrays;
public class commonElements {
    public static void main(String[] args) {
        int []a ={3,4,2,2,4};
        int []b={3,2,2,7};
        Arrays.sort(a);
        Arrays.sort(b);
        int i=0,j=0;
        Vector<Integer> c=new Vector<>();
        while(i<a.length-1 && j<b.length-1){
            if(a[i]==b[j]){
                c.add(a[i]);
                i++;
                j++;
            }
            else if(a[i]<b[j]) i++;
            else if(a[i]>b[j]) j++;
        }
        System.out.println(c);
    }
}
