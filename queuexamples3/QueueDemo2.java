package dsacode.queuexamples3;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

public class QueueDemo2 {
    public static void main(String[] args) {
        Queue<Integer> q2=new LinkedBlockingQueue<>(3);
        System.out.println(q2.offer(10));
        System.out.println(q2.offer(20));
        System.out.println(q2.offer(30));
        System.out.println(q2.offer(40));


    }
}
