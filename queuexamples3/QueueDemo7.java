package dsacode.queuexamples3;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Scanner;

public class QueueDemo7 {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        Queue<Integer> q1=new LinkedList<>();

        int choice,x;

        do{
            System.out.println("Select an operation");
            System.out.println("1.Enqueue\n2.Dequeue\n3.Peek\n4.Quit");
            choice=kb.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter no to enqueue:");
                    x=kb.nextInt();
                    q1.add(x);
                    System.out.println("Enqueued:"+x);
                    break;
                case 2:
                    try{
                        x=q1.remove();
                        System.out.println("Dequeued:"+x);
                    }catch(NoSuchElementException nse){
                        System.out.println("Queue underflow");
                    }
                    break;
                case 3:
                    try{
                        x=q1.element();
                        System.out.println("Top element:"+x);
                    }catch(NoSuchElementException nse){
                        System.out.println("Queue underflow");
                    }
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                    default:
                        System.out.println("Wrong choice");
            }
        }while(choice!=4);



    }
}
