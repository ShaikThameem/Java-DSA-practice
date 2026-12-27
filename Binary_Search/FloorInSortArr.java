package Binary_Search;

public class FloorInSortArr {
    public static void main(String[] args) {
        int []a={1,2,8,10,10,12,19};
        int x=5;
        int l=0,h=a.length-1;
        int idx=-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(a[mid]<x){
                idx=mid;
                l=mid+1;
            }
            else h=mid-1;
        }
        System.out.println(idx);
    }
}
