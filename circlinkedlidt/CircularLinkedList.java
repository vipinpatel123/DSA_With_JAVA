package dsacode.circlinkedlidt;

public class CircularLinkedList {
    private Node head;

    public void append(int x){
       Node p;
       p=new Node(x);
       if(head==null){
           head=p;
           p.setNext(p);
           return;
       }
       Node temp;
       temp=head;
       while(temp.getNext()!=head){
           temp=temp.getNext();
       }
       temp.setNext(p);
       p.setNext(head);
    }
    public void display(){
        if(head==null){
            System.out.println("List is empty!");
            return;
        }
        Node temp;
        temp=head;
        do{
            System.out.print(temp.getData()+"->");
            temp=temp.getNext();
        }while(temp!=head);
    }
    public void prepend(int x) {
        Node p;
        p = new Node(x);
        if (head == null) {
            head = p;
            p.setNext(p);
            return;
        }
        Node temp;
        temp = head;
        while (temp.getNext() != head) {
            temp = temp.getNext();
        }
        p.setNext(head);
        head = p;
        temp.setNext(p);
    }
    public void delFirst(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        if(head.getNext()==head){
            head=null;
            return;
        }
        Node temp;
        temp = head;
        while (temp.getNext() != head) {
            temp = temp.getNext();
        }
        head=head.getNext();
        temp.setNext(head);
    }
    public void delLast(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        if(head.getNext()==head){
            head=null;
            return;
        }
        Node temp,prev=null;
        temp = head;
        while (temp.getNext() != head) {
            prev=temp;
            temp = temp.getNext();
        }
        prev.setNext(head);
    }
    public void delAny(int x){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp;
        if(head.getData()==x){
            if(head.getNext()==head){
                head=null;
                return;
            }
            temp=head;
            while(temp.getNext()!=head){
                temp=temp.getNext();
            }
            head=head.getNext();
            temp.setNext(head);
            return;

        }
        temp=head;
        Node prev=null;
        while(temp.getData()!=x && temp.getNext()!=head){
            prev=temp;
            temp=temp.getNext();
        }
        if(temp.getData()==x){
            prev.setNext(temp.getNext());
        }else{
            System.out.println("Node not found");
        }

    }
}
