package dsa.linkedlistex3;

public class UseLinkedList {
    public static void main(String[] args) {
        LinkedList obj=new LinkedList();
        obj.append(10);
        obj.append(20);
        obj.append(30);
        obj.printList();
        obj.addAtPos(40,6);
        obj.printList();

    }
}
