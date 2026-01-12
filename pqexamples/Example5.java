package dsa.pqexamples;

import java.util.PriorityQueue;

public class Example5 {
    public static void main(String[] args) {
        PriorityQueue<StringBuffer>pq=new PriorityQueue<>();
        pq.add(new StringBuffer("Sachin"));
        pq.add(new StringBuffer("Rohit"));
        pq.add(new StringBuffer("Yash"));
        pq.add(new StringBuffer("Khushi"));
        pq.add(new StringBuffer("Karanveer"));
        pq.add(new StringBuffer("Sahil"));
        pq.add(new StringBuffer("Vatsalya"));
       while(!pq.isEmpty()){
           System.out.println(pq.remove());
       }
    }
}
