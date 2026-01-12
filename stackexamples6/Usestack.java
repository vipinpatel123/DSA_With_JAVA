package dsacode.stackexamples6;

import java.util.Stack;

public class Usestack {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        for(int x:st){
            System.out.println("Popped:"+x);
        }
    }
}
