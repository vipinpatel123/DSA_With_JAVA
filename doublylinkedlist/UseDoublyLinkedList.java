package dsacode.doublylinkedlist;

public class UseDoublyLinkedList {
    public static void main(String[] args) {
        DoublyLinkedList dlist=new DoublyLinkedList();
        dlist.append(10);
//        dlist.append(20);
//        dlist.append(30);
//        dlist.append(40);
//        dlist.append(50);
        dlist.printList();
        dlist.delAny(20);
        System.out.println("After deleting 10");
        dlist.printList();
    }
}
