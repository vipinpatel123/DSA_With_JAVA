package dsa.dynmicqueue;

public class DynamicQueue {
    private Node front,rear;
    public DynamicQueue(){
        front=rear=null;
    }
    public void enqueue(int x){
        Node p=new Node(x);
        if(front==null)
            front=p;
        else
            rear.setNext(p);
        rear=p;
        System.out.println("Enqueued:"+x);
    }
    public int dequeue(){
        if(front==null){
            throw new QueueException("Queue Underflow");
        }
        int x=front.getData();
        front=front.getNext();
        if(front==null)
            rear=null;
        return x;
    }
}
