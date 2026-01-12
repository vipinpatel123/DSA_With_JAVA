package dsa.searching;

public class BinarySearch {

    public static int binSearch(int arr[],int x){
        int low=0,high=arr.length-1,mid;
        while(low<=high){
            mid=(low+high)/2;
            if(x==arr[mid])
                return mid;
            if(x>arr[mid])
                low=mid+1;
            else
                high=mid-1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[]={10,34,38,43,47,50,53,59,64,69,72};
        System.out.println(binSearch(arr,29));
    }
}
