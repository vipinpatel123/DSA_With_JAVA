package dsacode.stackexample3;

import java.util.Scanner;

public class UseStack {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        Stack s=new Stack(5);
        int choice,x;
        do{
            System.out.println("Select an operation");
            System.out.println("1.Push\n2.Pop\n3.Peek\n4.Quit");
            choice=kb.nextInt();
            switch(choice){
                case 1:
                    try {
                        System.out.println("Enter ele to push:");
                        x = kb.nextInt();
                        s.push(x);
                        System.out.println("Pushed:" + x);
                    }catch(StackOverflowException ex){
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 2:
                    try{
                        x=s.pop();
                        System.out.println("Popped:"+x);
                    }catch(StackUnderflowException ex){
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 3:
                    try{
                        x=s.peek();
                        System.out.println("Top ele:"+x);
                    }catch(StackUnderflowException ex){
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Thank you for using the app. Have a good day!");
                    break;
                default:
                    System.out.println("Wromng choice. Try Again!");
            }
        }while(choice!=4);



    }
}
