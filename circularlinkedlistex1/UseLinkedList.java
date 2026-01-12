package dsa.circularlinkedlistex1;

public class UseLinkedList {
    public static void main(String[] args) {
        LinkedList obj=new LinkedList();
        obj.append(10);
//        obj.append(20);
//        obj.append(30);
//        obj.append(40);
        obj.printList();
        obj.removeLastv2();
        System.out.println("After removing last node");
        obj.printList();

    }
}
