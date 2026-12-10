package Sorting;

public class selectionSort {
    public static void main(String[] args) {
        int []a={5,4,3,2,1};
        for (int i = 0; i < a.length-1; i++) {
            int min=i;
            for (int j = i; j < a.length; j++) {
                if (a[j]<a[min]) {
                    min=j;
                }
            }
            int temp=a[i];
            a[i]=a[min];
            a[min]=temp;
        }
        for (int i : a) System.out.print(i+" ");
        System.out.println();
    }
}
