package dsa.heapex;

import java.util.Scanner;

public class Heap {
    public static void main(String[] args) {
        int []heap=new int[10];
        Scanner kb=new Scanner(System.in);
        for(int i=1;i<heap.length;i++){
            System.out.println("Enter element");
            int x=kb.nextInt();
            insHeap(heap,i,x);
        }
        System.out.println("Final heap is");
        for(int x:heap){
            System.out.println(x);
        }

    }

    private static void insHeap(int[] heap, int i, int x) {
        int par,child;
        par=child=i;
        while(child>1){
            par=child/2;
            if(heap[par]>x){
                heap[child]=x;
                return;
            }
            heap[child]=heap[par];
            child=par;
        }
        heap[1]=x;
    }
}
