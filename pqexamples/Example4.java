package dsa.pqexamples;

import java.util.PriorityQueue;
class Person implements Comparable<Person>{
    private int age;
    private String name;

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "age=" + age +
                ", name='" + name ;
    }

    @Override
    public int compareTo(Person o) {
        int x= this.age-o.age;
        return x;
    }
}
public class Example4 {
    public static void main(String[] args) {
        PriorityQueue<Person>pq=new PriorityQueue<>();
        pq.add(new Person(24,"Ravi"));
        pq.add(new Person(21,"Mayank"));
        pq.add(new Person(25,"Deepak"));
        pq.add(new Person(14,"Ishu"));
        pq.add(new Person(34,"Sachin"));
        pq.add(new Person(20,"Karan"));
        pq.add(new Person(14,"Arpit"));

       while(!pq.isEmpty()){
           System.out.println(pq.remove());
       }
    }
}
