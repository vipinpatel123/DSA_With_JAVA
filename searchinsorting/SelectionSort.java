package dsa.searchinsorting;

import java.util.Arrays;

public class SelectionSort {
    public static void selectionSort(int arr[]){
        int i,j;
        for(i=0;i<arr.length-1;i++){
            int min=i;
            for(j=i+1;j<arr.length;j++){
                if(arr[min]>arr[j]){
                    min=j;
                }
            }
            if(i!=min) {
                int temp = arr[min];
                arr[min] = arr[i];
                arr[i] = temp;
            }

        }
    }

    public static void main(String[] args) {
        int []arr={12,5,15,8,90,23,45,11};
        System.out.println("Before sorting:"+ Arrays.toString(arr));
        selectionSort(arr);
        System.out.println("After sorting:"+Arrays.toString(arr));

    }
}
