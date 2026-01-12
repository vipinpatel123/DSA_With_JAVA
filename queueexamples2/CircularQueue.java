package dsacode.queueexamples2;

public class CircularQueue {
    private int [] arr;
    private int front,rear,size;

    public CircularQueue(int size){
        arr=new int[size];
        this.size=size;
        front=rear=-1;
    }
    public void enqueue(int x){
        if((front==0 && rear==size-1)|| (front==rear+1)){
            throw new QueueException("Queue overflow");
        }
        if(rear==size-1)
                rear=0;
        else
                rear++;
        arr[rear]=x;
        if(front==-1)
            front=0;
        return;
    }
    public int dequeue(){
        if(front==-1){
            throw new QueueException("Queue underflow");
        }
        int x;
        x=arr[front];
        if(front==rear){
            front=rear=-1;
        }else if(front==size-1){
            front=0;
        }else{
            front++;
        }
        return x;
    }
    public int peek(){
        if(front==-1){
            throw new QueueException("Queue underflow");
        }
        int x;
        x=arr[front];
        return x;
    }
}
