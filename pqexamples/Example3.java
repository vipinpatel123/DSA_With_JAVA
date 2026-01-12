package dsa.pqexamples;

import java.util.PriorityQueue;

public class Example3 {
    public static void main(String[] args) {
        PriorityQueue<String>pq=new PriorityQueue<>();
        pq.add("Sachin");
        pq.add("Rohit");
        pq.add("Yash");
        pq.add("Khushi");
        pq.add("Karanveer");
        pq.add("Sahil");
        pq.add("Vatsalya");
       while(!pq.isEmpty()){
           System.out.println(pq.remove());
       }
    }
}
