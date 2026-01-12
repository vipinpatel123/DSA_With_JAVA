package dsacode.linkedlistex1;

public class Node {
    int data;
    Node next;
}
class UseNode{
    public static void main(String[] args) {
        Node first;
        first=new Node();
        first.data=10;

        Node second;
        second=new Node();
        second.data=20;

        Node third;
        third=new Node();
        third.data=30;

        first.next=second;
        second.next=third;
        Node temp;
        temp=first;
        while( temp!=null   )
        {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}

