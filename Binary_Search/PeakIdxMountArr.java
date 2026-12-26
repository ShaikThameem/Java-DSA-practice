package Binary_Search;

public class PeakIdxMountArr {
    public static void main(String[] args) {
        //best approach is to use binary search
        int []a={0,10,5,2};
        for (int i = 1; i < a.length-1; i++) {
            if (a[i-1]<a[i] && a[i]>a[i+1]) {
                System.out.println(i);
                break;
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
}
