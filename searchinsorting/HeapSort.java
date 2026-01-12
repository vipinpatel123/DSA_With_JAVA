package dsa.searchinsorting;

import java.util.Arrays;

public class HeapSort {
    public static void insHeap(int arr[],int childIndex,int val){
        int parIndex;
        while(childIndex>1){
            parIndex=childIndex/2;
            if(arr[parIndex]>val){
                arr[childIndex]=val;
                return;
            }
            arr[childIndex]=arr[parIndex];
            childIndex=parIndex;
        }
        arr[1]=val;

    }
    public static int delHeap(int arr[],int n){
     int top=arr[1];
     arr[1]=arr[n];
     n--;
     int i=1,j=2*i;
     while(j<=n){
         if(i<n){
             if(arr[j+1]>arr[j]){
                 j=j+1;
             }
         }
         if(arr[i]<arr[j]){
             int temp=arr[i];
             arr[i]=arr[j];
             arr[j]=temp;
             i=j;
             j=2*i;
         }else{
             break;
         }
     }


     return top;
    }


    public static void main(String[] args) {
        int []arr={0,12,5,15,8,90,23,94,45,11};
        System.out.println("Before creating heap :"+ Arrays.toString(arr));
        for(int i=1;i<arr.length;i++){
            insHeap(arr,i,arr[i]);
        }
        System.out.println("After creating heap:"+Arrays.toString(arr));
        for(int i=arr.length-1;i>=1;i--){
            int last=delHeap(arr,i);
            arr[i]=last;
        }
        System.out.println("After sorting:"+Arrays.toString(arr));
    }
}
