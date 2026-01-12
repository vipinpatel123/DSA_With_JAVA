package dsacode.queueexamples2;
import java.util.Scanner;
public class UsecircularQueue {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        int choice,x;
        CircularQueue obj=new CircularQueue(5);
        do{
            System.out.println("Select an operation");
            System.out.println("1.enqueue\n2.dequeue\n3.peek\n4.quit");
            System.out.print("Enter choice:");
            choice=kb.nextInt();
            switch(choice){
                case 1:
                    try{
                        System.out.println("Enter element to insert:");
                        x=kb.nextInt();
                        obj.enqueue(x);
                        System.out.println("Element inserted");
                    }catch(QueueException ex){
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 2:
                    try{
                        x=obj.dequeue();
                        System.out.println("Element deleted:"+x);
                    }catch(QueueException ex){
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 3:
                    try{
                        x=obj.peek();
                        System.out.println("Top element:"+x);
                    }catch(QueueException ex){
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Wrong option selected. Try again");
            }
        }while(choice!=4);
    }
}
