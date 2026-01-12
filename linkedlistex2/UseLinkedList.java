package dsacode.linkedlistex2;

public class UseLinkedList {
    public static void main(String[] args) {
        LinkedList list=new LinkedList();
        list.display();
        System.out.println("Total nodes:"+list.getCount());
        list.insert(10);
//        list.insert(7);
//        list.insert(5);
//        list.insert(19);
//        list.insert(9);
        list.display();
        System.out.println("Total nodes:"+list.getCount());
        list.delFirst();
        System.out.println("After deleting last node");
        list.display();

    }
}
