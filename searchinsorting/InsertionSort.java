package dsa.searchinsorting;

import java.util.Arrays;

public class InsertionSort {
    public static void insertionSort(int arr[]){
        int i,j;
        for(i=0;i<arr.length-1;i++){

            for(j=i+1;j>0;j--){
                if(arr[j-1]>arr[j]){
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
        int []arr={12,5,15,8,90,23,45,11};
        System.out.println("Before sorting:"+ Arrays.toString(arr));
        insertionSort(arr);
        System.out.println("After sorting:"+Arrays.toString(arr));

    }
}
