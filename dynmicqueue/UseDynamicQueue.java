package dsa.dynmicqueue;

public class UseDynamicQueue {
    public static void main(String[] args) {
        DynamicQueue obj=new DynamicQueue();
        obj.enqueue(10);
        obj.enqueue(20);
        obj.enqueue(30);
        obj.enqueue(40);
        System.out.println("Dequeued:"+obj.dequeue());
        System.out.println("Dequeued:"+obj.dequeue());
        System.out.println("Dequeued:"+obj.dequeue());
        System.out.println("Dequeued:"+obj.dequeue());
        System.out.println("Dequeued:"+obj.dequeue());


    }
}
