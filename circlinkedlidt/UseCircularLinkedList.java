package dsacode.circlinkedlidt;

public class UseCircularLinkedList {
    public static void main(String[] args) {
        CircularLinkedList list=new CircularLinkedList();
        list.display();
        list.prepend(10);
        list.prepend(20);
        list.prepend(30);
        list.display();
    }
}
