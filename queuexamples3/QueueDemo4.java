package dsacode.queuexamples3;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo4 {
    public static void main(String[] args) {
        Queue<Integer> q1=new LinkedList<>();
        System.out.println(q1.poll());
        System.out.println(q1.offer(10));
        System.out.println(q1.offer(20));
        System.out.println(q1.offer(30));
        System.out.println(q1.offer(40));
        System.out.println(q1.poll());


    }
}
