package dsacode.dynamicqueue;

public class Queue {
    private Node front=null;
    private Node rear=null;

    public void enqueue(int x){
        Node p=new Node(x);
        if(front==null){
            front=p;
        }
        else {
            rear.setNext(p);
        }
        rear=p;
    }
    public int dequeue(){
        if(front==null){
            throw new QueueException("Queue Underlow");
        }
        int x;
        x=front.getData();
        front=front.getNext();
        if(front==null){
            rear=null;
        }
        return x;
    }
}
