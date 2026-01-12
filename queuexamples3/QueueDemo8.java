package dsacode.queuexamples3;

import java.util.Stack;

class Queue{
    private Stack<Integer>s1;
    private Stack<Integer> s2;
    public Queue(){
        s1=new Stack<>();
        s2=new Stack<>();
    }
    public void enqueue(int x){
        s1.push(x);
        System.out.println("Enqueue:"+x);
    }
    public int dequeue(){
        while(!s1.empty()){
            s2.push(s1.pop());
        }
        int x=s2.pop();
        while(!s2.empty()){
            s1.push(s2.pop());
        }
        return x;
    }

}
public class QueueDemo8 {
    public static void main(String[] args) {
        Queue obj=new Queue();
        obj.enqueue(10);
        obj.enqueue(20);
        obj.enqueue(30);
        System.out.println("Deleted:"+obj.dequeue());
        System.out.println("Deleted:"+obj.dequeue());
        obj.enqueue(40);
        obj.enqueue(50);
        System.out.println("Deleted:"+obj.dequeue());
        System.out.println("Deleted:"+obj.dequeue());
    }
}
