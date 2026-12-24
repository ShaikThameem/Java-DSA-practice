package Binary_Search;

public class SearchRevArr {
    public static void main(String[] args) {
        int [] arr={5, 4, 4, 3, 2, 2, 2, 1};
        int x=2;
        int l=0,h=arr.length-1;
        int idx=-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(arr[mid]<x) h=mid-1;
            else if(arr[mid]>x) l=mid+1;
            else{
                idx=mid;
                h=mid-1;
            }
        }
        System.out.println("first Occurence at index "+idx);
        l=0;
        h=arr.length-1;
        idx=-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(arr[mid]<x) h=mid-1;
            else if(arr[mid]>x) l=mid+1;
            else{
                idx=mid;
                l=mid+1;
            }
        }
        System.out.println("last Occurence at index "+idx);
    }
}
