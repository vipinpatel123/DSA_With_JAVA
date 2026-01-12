package dsa.searchinsorting;

import java.util.Arrays;

public class QuickSort {
    public static void quickSort(int arr[],int low,int high){
        if(low<high){
            int j=partition(arr,low,high);
            quickSort(arr,low,j);
            quickSort(arr,j+1,high);

        }

    }

    private static int partition(int[] arr, int low, int high) {
        int pivot=arr[low];
        int i=low,j=high;
        do{
             do{
                 i++;
             }while(arr[i]<=pivot);
             do{
                 j--;
             }while(arr[j]>pivot);
             if(i<j)
                 swap(arr,i,j);

        }while(i<j);
        swap(arr,j,low);
        return j;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public static void main(String[] args) {
        int []arr={12,5,15,8,90,23,45,11,10000};
        System.out.println("Before sorting:"+ Arrays.toString(arr));
        quickSort(arr,0,arr.length-1);
        System.out.println("After sorting:"+Arrays.toString(arr));

    }
}
