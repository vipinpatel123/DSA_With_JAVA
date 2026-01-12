package dsa.problemsolving.linkedlist;

public class UseLinkedList {
    public static void main(String[] args) {
        LinkedList obj=new LinkedList();
        System.out.println("Total number of nodes present:"+obj.countNodes());
        obj.insert(5);
        obj.insert(10);
        obj.insert(7);
        obj.insert(2);
        obj.insert(12);
//        obj.append(10);
//        obj.append(20);
//        obj.append(30);
//        obj.append(40);
//        obj.prepend(10);
//        obj.prepend(20);
//        obj.prepend(30);
//        obj.prepend(40);

//        obj.printReverse();
        //System.out.println("Total number of nodes present:"+obj.countNodes());
        obj.printList();

    }
}
