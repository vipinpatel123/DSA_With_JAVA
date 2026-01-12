package dsacode.queuexamples3;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

public class QueueDemo1 {
    public static void main(String[] args) {
        Queue<Integer> q2=new LinkedBlockingQueue<>(3);
        System.out.println(q2.add(10));
        System.out.println(q2.add(20));
        System.out.println(q2.add(30));
        System.out.println(q2.add(40));


    }
}
