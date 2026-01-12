package dsa.searchinsorting;

import java.util.Arrays;

public class MergeSort {
    public static void split(int arr[],int start,int end){
        if(start<end){
            int mid=(start+end)/2;
            split(arr,start,mid);
            split(arr,mid+1,end);
            merge(arr,start,end);
        }

    }

    private static void merge(int[] arr, int start, int end) {
        int mid=(start+end)/2;
        int first=start,sec=mid+1;
        int pos=0;
        int []brr=new int[end-start+1];
        while(first<=mid && sec<=end){
            if(arr[first]<=arr[sec]){
                brr[pos]=arr[first];
                first++;
            }else{
                brr[pos]=arr[sec];
                sec++;
            }
            pos++;
        }
        while(first<=mid){
            brr[pos]=arr[first];
            first++;
            pos++;
        }
        while(sec<=end){
            brr[pos]=arr[sec];
            sec++;
            pos++;
        }
        for(int i=0,j=start;i<brr.length;i++,j++){
            arr[j]=brr[i];
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public static void main(String[] args) {
        int []arr={12,5,15,8,90,23,45,11};
        System.out.println("Before sorting:"+ Arrays.toString(arr));
        split(arr,0,arr.length-1);
        System.out.println("After sorting:"+Arrays.toString(arr));

    }
}
