package Sorting;
import java.util.Vector;
public class UnionOf2SortedArr {
    public static void main(String[] args) {
        int []a ={2,2,3,4,4};
        int []b={2,2,3,7};
        int i=0,j=0;
        Vector<Integer> arr=new Vector<>();
        int num=0;
        while(i<a.length && j<b.length){
            
            if(a[i]==b[j]){
                num=a[i];
                i++;
                j++;
            }
            else if(a[i]<b[j]){
                num=a[i];
                i++;
            }
            else if(a[i]>b[j]){
                num=b[j];
                j++;
            }
            if (arr.isEmpty() || arr.lastElement() != num) {
                arr.add(num);
            }
        }
        while(i<a.length){
            if (arr.lastElement() != a[i]) {
                arr.add(a[i]);
            }
            i++;
        }
        while(j<b.length){
            if (arr.lastElement() != b[j]) {
                arr.add(b[j]);
            }
            j++;
        }
        System.out.println(arr);
    }
}
