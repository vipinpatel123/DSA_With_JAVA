package dsa.sorting;

import java.util.Arrays;

public class SelectionSort {
    public static void selSort(int []arr){
        for(int i=0;i<arr.length-1;i++){
            int min=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[min])
                    min=j;
            }
            int temp;
            temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;

        }
    }
    public static void main(String[] args) {
        int []arr={3,11,7,89,21,34,5,67,90,10};
        System.out.println("Before sorting:"+ Arrays.toString(arr));
        selSort(arr);
        System.out.println("After sorting:"+ Arrays.toString(arr));
    }
}
