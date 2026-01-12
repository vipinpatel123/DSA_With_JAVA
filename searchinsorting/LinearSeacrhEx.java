package dsa.searchinsorting;

import java.util.Arrays;

public class LinearSeacrhEx {
    public static int linearSearch(int arr[],int x){
        for(int i=0;i<arr.length;i++){
            if(x==arr[i]){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int []arr={10,4,15,6,7,8,12,19};
        int pos=linearSearch(arr,12);
        System.out.println("Array values:"+Arrays.toString(arr));
        System.out.println("Pos:"+pos);
    }
}
