package Sorting;
import java.util.Vector;
public class UnionOf2SortedArr {
    public static void main(String[] args) {
        int []a ={3,2,2,4,4};
        int []b={3,2,2,7};
        int i=0,j=0;
        Vector<Integer> arr=new Vector<>();
        while(i<a.length && j<b.length){
            int s=arr.size();
            if (a[i]==b[j]) {
                if (s>1 && arr.get(s-1)!=a[i]) {
                   arr.add(a[i]); 
                }
            }
            i++;
            j++;
        }
        System.out.println(arr);
    }
}
