package dsa.stackexample6;

import java.util.Stack;

public class UseStack {
    public static void main(String[] args) {
        Stack<Integer> myStack=new Stack<>();
        myStack.push(10);
        myStack.push(20);
        myStack.push(30);
        while(!myStack.empty()){
            System.out.println("Popped:"+myStack.pop());
        }


    }
}
