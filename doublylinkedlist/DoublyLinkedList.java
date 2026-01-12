package dsacode.doublylinkedlist;

public class DoublyLinkedList {
    private Node head;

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
        p.setPrev(temp);
    }
    public void printList(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        System.out.println("Printing list in fwd dir");
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            System.out.println(temp.getData());
            prev=temp;
            temp=temp.getNext();
        }

    }
    public void prepend(int x){
        Node p;
        p=new Node(x);
        if(head==null){
            head=p;
            return;
        }
        p.setNext(head);
        head.setPrev(p);
        head=p;

    }
    public void delFirst(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        if(head.getNext()==null){
            head=null;
            return;
        }
        head=head.getNext();
        head.setPrev(null);
    }
    public void delLast(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        if(head.getNext()==null){
            head=null;
            return;
        }
        Node temp=head;
        while(temp.getNext()!=null){
            temp=temp.getNext();
        }
        temp.getPrev().setNext(null);
    }
    public void delAny(int x){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        if(head.getData()==x){
            head=head.getNext();
            if(head==null){
                return;
            }
           head.setPrev(null);
           return;
        }
        Node temp=head;

        while(temp.getNext()!=null && temp.getData()!=x){

            temp=temp.getNext();
        }
        if(temp.getData()==x){
            temp.getPrev().setNext(temp.getNext());
            if(temp.getNext()!=null){
                temp.getNext().setPrev(temp.getPrev());
            }
        }else{
            System.out.println("Node not found");
        }


    }
}
