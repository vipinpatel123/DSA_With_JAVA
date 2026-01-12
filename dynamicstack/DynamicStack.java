package dsa.dynamicstack;

public class DynamicStack {
    private Node tos;

    public DynamicStack() {
        this.tos = null;
    }
    public void push(int x){
        Node p=new Node(x);
        p.setNext(tos);
        tos=p;
        System.out.println("Pushed:"+x);
    }
    public int pop(){
        if(tos==null){
            throw new StackException("Stack underflow");
        }
        int x=tos.getData();
        tos=tos.getNext();
        return x;
    }
    public int peek(){
        if(tos==null){
            throw new StackException("Stack underflow");
        }
        int x=tos.getData();
        return x;
    }
    public boolean isEmpty(){
        return tos==null;
    }
}
