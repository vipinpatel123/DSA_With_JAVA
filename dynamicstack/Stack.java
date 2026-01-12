package dsacode.dynamicstack;

public class Stack {
    private Node tos;

    public void push(int x){
        Node p;
        p=new Node(x);
        p.setNext(tos);
        tos=p;
    }
    public int pop(){
        if(isEmpty()){
            throw new StackException("Stack Underflow");
        }
        int x;
        x=tos.getData();
        tos=tos.getNext();
        return x;
    }
    public int peek(){
        if(isEmpty()){
            throw new StackException("Stack Underflow");
        }
        int x;
        x=tos.getData();
        return x;
    }
    public boolean isEmpty(){
        return tos==null;
    }
}
