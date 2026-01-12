package dsa.queueexample2;

import dsa.queueexample2.Queue;


import java.util.Scanner;

public class UseQueue {

        public static void main(String[] args) {
            Scanner kb=new Scanner(System.in);
            System.out.println("Enter size");
            int size=kb.nextInt();
            Queue queue=new Queue(size);
            int choice,x;
            do{
                System.out.println("Select an operation:");
                System.out.println("1.Enqueue\n2Dequeue\n3.Peek\n4.Quit");
                choice=kb.nextInt();
                switch(choice){
                    case 1:
                        System.out.print("Enter element to be enqueued:");
                        try{
                            x=kb.nextInt();
                            queue.enqueue(x);
                            System.out.println("Enqueued:"+x);
                        }catch(QueueException ex){
                            System.out.println(ex.getMessage());
                        }
                        break;
                    case 2:
                        try{
                            x=queue.dequeue();
                            System.out.println("Dequeued:"+x);
                        }catch(QueueException ex){
                            System.out.println(ex.getMessage());
                        }
                        break;
                    case 3:
                        try{
                            x=queue.peek();
                            System.out.println("Front ele:"+x);
                        }catch(QueueException ex){
                            System.out.println(ex.getMessage());
                        }
                        break;
                    case 4:
                        System.out.println("Thank you");
                        break;
                    default:
                        System.out.println("Wrong choice! Try again");
                }
            }while(choice!=4);
    }
}
