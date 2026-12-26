package Binary_Search;

public class PeakIdxMountArr {
    public static void main(String[] args) {
        //best approach is to use binary search
        int []a={0,10,5,2};
            int l=0,h=a.length-1;
        while(l<=h){
           int mid=(l+h)/2;
        if(a[mid]>a[mid+1] && a[mid]>a[mid-1]){
             System.out.println(mid);
             break;
        }
        else if(a[mid]<a[mid+1] && a[mid]>a[mid-1]) l=mid+1;
        else h=mid-1;
    }
        }
    }
    // public int peakIndexInMountainArray(int[] arr) {
    //     int i;
    //     for(i=1; i<arr.length; i++){
    //         if(arr[i-1]<arr[i] && arr[i]> arr[i+1]){
    //             break;
    //         }
    //     }
    //     return i;
    // }


    // public int peakIndexInMountainArray(int[] arr) {
    //     int l=0,h=arr.length-1;
    //     while(l<=h){
    //        int mid=(l+h)/2;
    //      if(arr[mid]<arr[mid+1]){
    //          l=mid+1;
    //      }
    //      else{
    //          h=mid-1;
    //      }
    // }
    //     return i;
    // }
