package dsa.problemsolving.linkedlist;

import java.util.Stack;

public class LinkedList {
    private Node head;

    public LinkedList() {
        this.head = null;
    }

    public void append(int x){
        Node p;
        p=new Node(x);
        if(head==null){
            head=p;
            return;
        }
        Node temp;
        temp=head;
        while(temp.getNext()!=null){
            temp=temp.getNext();
        }
        temp.setNext(p);
    }
    public void printList(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.getData()+"-->");
            temp=temp.getNext();
        }
        System.out.println();
    }
    public int countNodes(){
        int count=0;
        Node temp=head;
        while(temp!=null){
            ++count;
            temp=temp.getNext();
        }
        return count;
    }
    public int searchNode(int x){
        if(head==null){
            return 0;
        }
        int pos=1;
        Node temp=head;
        while(temp!=null){
            if(temp.getData()==x){
                return pos;
            }
            pos++;
            temp=temp.getNext();
        }
       return -1;
    }
    public void prepend(int x){
        Node p;
        p=new Node(x);
//        if(head==null){
//            head=p;
//            return;
//        }
        p.setNext(head);
        head=p;
    }
    public void printReverse(){
        Stack<Integer> st=new Stack<>();
        Node temp;
        temp=head;
        while(temp!=null){
            st.push(temp.getData());
            temp=temp.getNext();
        }
        while(!st.empty()){
            System.out.println(st.pop());
        }

    }
    public void insert(int x){
        Node p=new Node(x);
        if(head==null){
            head=p;
            return;
        }
        if(x<=head.getData()){
            p.setNext(head);
            head=p;
            return;
        }
        Node temp=head;
        Node prev=temp;
        while(temp!=null && temp.getData()<x){
            prev=temp;
            temp=temp.getNext();
        }
        if(temp==null){
            prev.setNext(p);
        }else{
            prev.setNext(p);
            p.setNext(temp);
        }
    }
}

