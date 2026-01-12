package dsacode.heaptree;

import java.util.Arrays;
import java.util.Scanner;

public class Heap {

    public void insHeap(int []arr,int value,int i){
        int childIndex=i,parIndex;
        while(childIndex>1){
            parIndex=childIndex/2;
            if(arr[parIndex]>value){
                arr[childIndex]=value;
                return;
            }
            arr[childIndex]=arr[parIndex];
            childIndex=parIndex;
        }
        arr[1]=value;
    }
}

class UseHeap{
    public static void main(String[] args) {
        Heap obj=new Heap();
        int []arr=new int[10];
        Scanner kb=new Scanner(System.in);
        for(int i=1;i<=9;i++){
            System.out.println("Enter value to be added to the heap");
            int value=kb.nextInt();
            obj.insHeap(arr,value,i);
        }
        System.out.println("The heap is");
        System.out.println(Arrays.toString(arr));
    }
}