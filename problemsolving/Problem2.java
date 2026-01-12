package dsa.problemsolving;

import java.util.Stack;
class Queue{
    private Stack<Integer> s1;
    private Stack<Integer> s2;

    public Queue(){
        s1=new Stack();
        s2=new Stack();
    }
    public void enqueue(int x){
        s1.push(x);
        System.out.println("Enqueued:"+x);
    }
    public int dequeue(){
        if(s1.isEmpty()){
            throw new RuntimeException("Queue underflow");
        }
        while(!s1.isEmpty()){
            s2.push(s1.pop());
        }
        int x=s2.pop();
        while(!s2.isEmpty()){
            s1.push(s2.pop());
        }
        return x;
    }
}

public class Problem2 {

    public static void main(String[] args) {
        Queue q=new Queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Deleted:"+q.dequeue());
        System.out.println("Deleted:"+q.dequeue());
        System.out.println("Deleted:"+q.dequeue());
            }
}
