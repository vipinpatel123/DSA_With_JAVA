package dsa.searchinsorting;

import java.util.Arrays;

public class BinarySearchEx {
    public static int binarySearch(int arr[],int x){
        int low=0,high=arr.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==x){
                return mid;
            }
            else if(x>arr[mid]){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int []arr={10,14,25,36,67,78,82,95};
        int pos=binarySearch(arr,24);
        System.out.println("Array values:"+Arrays.toString(arr));
        System.out.println("Pos:"+pos);
    }
}
