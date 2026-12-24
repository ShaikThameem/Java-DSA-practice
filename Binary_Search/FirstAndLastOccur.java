package Binary_Search;

import java.util.ArrayList;

public class FirstAndLastOccur {
    public static void main(String[] args) {
        int [] arr={1, 2, 2, 2, 3, 4, 4, 5};
        int x=2;
        FirstAndLastOccur obj=new FirstAndLastOccur();
        ArrayList<Integer> result=obj.find(arr, x);
        System.out.println(result);
    }
    ArrayList<Integer> find(int arr[], int x) {
        ArrayList<Integer> a= new ArrayList<>();
        int l=0,h=arr.length-1;
        int idx=-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(arr[mid]<x) l=mid+1;
            else if(arr[mid]>x) h=mid-1;
            else{
                idx=mid;
                h=mid-1;
            }
        }
        a.add(idx);
        l=0;
        h=arr.length-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(arr[mid]<x) l=mid+1;
            else if(arr[mid]>x) h=mid-1;
            else{
                idx=mid;
                l=mid+1;
            }
        }
        a.add(idx);
        return a;
    }
}
