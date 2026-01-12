package dsa.sorting;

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
              pos++;
              first++;
          }
        while(sec<=end){
            brr[pos]=arr[sec];
            pos++;
            sec++;
        }
        for(int i=0,j=start;i<brr.length;i++,j++){
            arr[j]=brr[i];
        }
    }
    public static void main(String[] args) {
        int []arr={3,11,7,89,21,34,5,67,90,10};
        System.out.println("Before sorting:"+ Arrays.toString(arr));
        split(arr,0,arr.length-1);
        System.out.println("After sorting:"+ Arrays.toString(arr));
    }


}
