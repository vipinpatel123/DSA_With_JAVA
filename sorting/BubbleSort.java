package dsa.sorting;

import java.util.Arrays;

public class BubbleSort {
    public static void bubbleSort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void bubbleSort2(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            boolean isSwapped=false;
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    isSwapped=true;
                }
                if(!isSwapped)
                    break;
            }

        }
    }
    public static void main(String[] args) {
        int []arr={3,11,7,89,21,34,5,67,90,10};
        System.out.println("Before sorting:"+ Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("After sorting:"+ Arrays.toString(arr));
    }
}
