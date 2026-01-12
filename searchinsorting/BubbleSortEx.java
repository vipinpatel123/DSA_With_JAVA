package dsa.searchinsorting;

import java.util.Arrays;

public class BubbleSortEx {
    public static void bubbleSort(int arr[]){
        int i,j,temp;
        for(i=0;i<arr.length-1;i++){
            boolean isSwapped=false;
            for(j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    isSwapped=true;
                }
            }
            if(isSwapped==false){
                break;
            }
        }
    }

    public static void main(String[] args) {
        int []arr={12,5,15,8,90,23,45,11};
        System.out.println("Before sorting:"+Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("After sorting:"+Arrays.toString(arr));

    }
}
