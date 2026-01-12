package dsacode.stackexample1;

import dsacode.stackexample2.StackOverflowException;
import dsacode.stackexample2.StackUnderflowException;

public class UseStack {
    public static void main(String[] args) {
        Stack s=new Stack(5);
        int x=10;
        try{
            for(int i=1;i<=6;i++) {
                s.push(x);
                System.out.println("Pushed:" + x);
                x = x + 10;
            }
           }
            catch(StackOverflowException ex){
                System.out.println(ex.getMessage());
            }
        System.out.println("Top element of Stack is "+s.peek());
        try {
            for (int i = 1; i <= 6; i++) {
                x = s.pop();
                System.out.println("Popped:" + x);
            }
        }catch(StackUnderflowException ex){
            System.out.println(ex.getMessage());
        }

    }
}
