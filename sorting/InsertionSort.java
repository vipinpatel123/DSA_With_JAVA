package dsa.sorting;

import java.util.Arrays;

public class InsertionSort {
    public static void insSort(int []arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(arr[j]<arr[j-1]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }else{
                    break;
                }
            }
        }
    }
    public static void main(String[] args) {
        int []arr={3,11,7,89,21,34,5,67,90,10};
        System.out.println("Before sorting:"+ Arrays.toString(arr));
        insSort(arr);
        System.out.println("After sorting:"+ Arrays.toString(arr));
    }
}
