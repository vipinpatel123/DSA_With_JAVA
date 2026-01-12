package dsa.sorting;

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
            if(j<n){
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
        int arr[]={0,10,3,11,5,7,12,9,1,6};
        System.out.println("Before sorting:");
        System.out.println(Arrays.toString(arr));

        for(int i=1;i<=arr.length-1;i++){
            int val=arr[i];
            insHeap(arr,i,val);
        }
        System.out.println("After converting to heap:");
        System.out.println(Arrays.toString(arr));
        for(int i=arr.length-1;i>=1;i--){
            int top=delHeap(arr,i);
            arr[i]=top;

        }
        System.out.println("After sorting:");
        System.out.println(Arrays.toString(arr));
    }
}
