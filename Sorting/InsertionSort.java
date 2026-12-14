package Sorting;

public class InsertionSort {
    public static void main(String[] args) {
        int []a={4,1,7,31,9,2,0,8};
        for (int i = 0; i < a.length-1; i++) {
            int j=i+1;
            while (j!=0) {
                if (a[j]<a[j-1]) {
                    int temp=a[j];
                    a[j]=a[j-1];
                    a[j-1]=temp;
                }
                else break;
                j--;
            }
        }
        for (int i : a) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
