package dsacode.stack_practical;

import java.util.Stack;

public class MinStack {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(-7);
        stack.push(9);
        stack.push(-6);
        stack.push(1);
        System.out.println("Before calling the method getMin() : "+stack);
        System.out.println("Minimum element of the stack is "+getMin(stack));
        System.out.println("After calling the method getMin() : "+stack);
    }

    private static int getMin(Stack<Integer> stack) {
        Stack<Integer> temp = new Stack<>();
        int minValue=stack.peek();
        while(!stack.empty()){
            int topElem = stack.pop();
            if(minValue>topElem){
                minValue=topElem;
            }
            temp.push(topElem);
        }
        while(!temp.empty()){
            stack.push(temp.pop());
        }
        return minValue;
    }
}
