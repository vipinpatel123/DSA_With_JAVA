package dsacode.stackexamples5;


import java.util.ArrayList;
import java.util.List;

public class Stack {
    private List<Integer> arr;
    public Stack(){
        arr=new ArrayList<>();
    }
    public void push(int x)  {

        arr.add(x);
    }
    public int pop(){
        if(arr.isEmpty()){
           StackUnderflowException ex=new StackUnderflowException("Stack Underflow");
            throw ex;
        }
        int x;
        x=arr.remove(arr.size()-1);
        return x;

    }
    public int peek(){
        if(arr.isEmpty()){
          StackUnderflowException ex=new StackUnderflowException("Stack Underflow");
            throw ex;
        }
        int x;
        x=arr.get(arr.size()-1);
        return x;

    }
}
