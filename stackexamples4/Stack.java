package dsacode.stackexamples4;


import java.util.ArrayList;
import java.util.List;

public class Stack {
    private List<Integer> arr;
    private int tos;
    public Stack(){
        arr=new ArrayList<>();
        tos=-1;

    }
    public void push(int x)  {
        tos++;
        arr.add(tos,x);
    }
    public int pop(){
        if(tos==-1){
           StackUnderflowException ex=new StackUnderflowException("Stack Underflow");
            throw ex;
        }
        int x;
        x=arr.remove(tos);
        tos--;
        return x;

    }
    public int peek(){
        if(tos==-1){
          StackUnderflowException ex=new StackUnderflowException("Stack Underflow");
            throw ex;
        }
        int x;
        x=arr.get(tos);
        return x;

    }
}
