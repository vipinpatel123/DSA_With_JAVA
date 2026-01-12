package dsa.queueexample3;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.LinkedBlockingQueue;

public class Example2 {
    public static void main(String[] args) {


        Queue<Integer> queue=new LinkedBlockingQueue<>(3);

        Scanner kb=new Scanner(System.in);
        int choice,n;
        do{
            System.out.println("Select an operation:");
            System.out.println("1.Enqueue\n2.Dequeue\n3.Peek\n4.Quit");
            choice=kb.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter ele:");
                    n=kb.nextInt();
                    queue.add(n);
                    System.out.println("Added:"+n);
                    break;
                case 2:
                    try {
                        n = queue.remove();
                        System.out.println("Removed:" + n);
                    }catch(NoSuchElementException ex){
                        System.out.println("Queue underflow");
                    }
                    break;
                case 3:
                    try {
                        n = queue.element();
                        System.out.println("Front ele:" + n);
                    }catch(NoSuchElementException ex){
                        System.out.println("Queue underflow");
                    }
                    break;
                case 4:
                    System.out.println("Thnak you");
                    break;
                default:
                    System.out.println("Wrong choice. Try again");


            }

        }while(choice!=4);
    }
}
