package dsacode.stackexample1;

import dsacode.stackexample2.StackOverflowException;
import dsacode.stackexample2.StackUnderflowException;

public class Stack {
    private int[]arr;
    private int tos;
    private int size;
    public Stack(int size){
        arr=new int[size];
        tos=-1;
        this.size=size;
    }
    public void push(int x)  {
        if(tos==size-1){
            StackOverflowException ex=new StackOverflowException("Stack Overflow");
            throw ex;
        }
        tos++;
        arr[tos]=x;
    }
    public int pop(){
        if(tos==-1){
            StackUnderflowException ex=new StackUnderflowException("Stack Underflow");
            throw ex;
        }
        int x;
        x=arr[tos];
        tos--;
        return x;

    }
    public int peek(){
        if(tos==-1){
            StackUnderflowException ex=new StackUnderflowException("Stack Underflow");
            throw ex;
        }
        int x;
        x=arr[tos];
        return x;

    }
}
