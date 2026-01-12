package dsa.stackexample5;

import java.util.List;
import java.util.Stack;

public class UseStack {
    public static void main(String[] args) {
        List<Integer> myStack=new Stack<>();
        myStack.add(10);
        myStack.add(20);
        myStack.add(30);
        for(int i=0;i<myStack.size();i++){
            System.out.println("Element:"+myStack.get(i));
        }


    }
}
