package dsa.circularlinkedlistex1;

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
    public void prepend(int x){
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
        head=p;
    }
    public void removeFirst(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        if(head.getNext()==head){
            head=null;
            return;
        }
        Node temp;
        temp=head;
        while(temp.getNext()!=head){
            temp=temp.getNext();
        }
        temp.setNext(head.getNext());
        head=head.getNext();
    }
    public void removeLast(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        if(head.getNext()==head){
            head=null;
            return;
        }
        Node temp,prev=null;
        temp=head;
        while(temp.getNext()!=head){
            prev=temp;
            temp=temp.getNext();
        }
        prev.setNext(head);
    }
    public void removeAny(int x){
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
            temp.setNext(head.getNext());
            head=head.getNext();
            return;
        }
        temp=head;
        Node prev=null;
        while(temp.getNext()!=head && temp.getData()!=x){
            prev=temp;
            temp=temp.getNext();
        }
        if(temp.getData()==x){
            prev.setNext(temp.getNext());
        }else{
            System.out.println("Node not found");

        }

    }
    public void removeLastv2(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        if(head.getNext()==head){
            head=null;
            return;
        }
        Node temp;
        temp=head;
        while(temp.getNext().getNext()!=head){
            temp=temp.getNext();
        }
        temp.setNext(head);
    }
    public void printList(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp=head;
        do{
            System.out.print(temp.getData()+"-->");
            temp=temp.getNext();
        }while(temp!=head);

    }

}

