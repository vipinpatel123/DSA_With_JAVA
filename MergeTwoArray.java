package dsacode;

import java.util.Arrays;

public class MergeTwoArray {
    public static void main(String[] args) {

        int [] arr1 = {1,2,3,4,5};
        int [] arr2 = {3,5,6,9,10,22};

        int [] ans = new int[arr1.length+arr2.length];

        int i=0;
        int j=0;
        int k=0;

        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                ans[k++]=arr1[i++];
            }else{
                ans[k++]=arr2[j++];
            }
        }

        while(i<arr1.length){
            ans[k++]=arr1[i++];
        }

        while(j<arr2.length){
            ans[k++]=arr2[j++];
        }

        for(int x: ans){
            System.out.print(x+" ");
        }

    }
}
