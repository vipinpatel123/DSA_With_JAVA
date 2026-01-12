package dsa.linkedlistex3;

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
            return;
        }
        Node temp;
        temp=head;
        while(temp.getNext()!=null){
            temp=temp.getNext();
        }
        temp.setNext(p);
    }
    public void printList(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.getData()+"-->");
            temp=temp.getNext();
        }
        System.out.println();
    }
    public void deleteFirst(){
        if(head==null){
            System.out.println("Empty list");
            return;
        }
        head=head.getNext();
    }
    public void deleteLast(){
        if(head==null){
            System.out.println("Empty list");
            return;
        }
        if(head.getNext()==null){
            head=null;
            return;
        }
        Node temp,prev=null;
        temp=head;
        while(temp.getNext()!=null){
            prev=temp;
            temp=temp.getNext();
        }
        prev.setNext(null);

    }
    public void deleteLastv2(){
        if(head==null){
            System.out.println("Empty list");
            return;
        }
        if(head.getNext()==null){
            head=null;
            return;
        }
        Node temp;
        temp=head;
        while(temp.getNext().getNext()!=null){

            temp=temp.getNext();
        }
        temp.setNext(null);

    }
    public void deleteAny(int x){
        if(head==null){
            System.out.println("Empty list");
            return;
        }
        if(head.getData()==x){
            head=head.getNext();
            return;
        }
        Node temp,prev=null;
        temp=head;
        while(temp!=null && temp.getData()!=x){
            prev=temp;
            temp=temp.getNext();
        }
        if(temp==null){
            System.out.println("Node not found");
        }else{
            prev.setNext(temp.getNext());
        }
    }
    public int countNodes(){
        int count=0;
        Node p=head;
        while(p!=null){
              count++;
              p=p.getNext();
        }
        return count;
    }
    public void addAtPos(int val,int pos){
        if(pos<=-1 || pos>countNodes()){
            throw new IllegalArgumentException("Invalid pos");
        }
        Node temp;
        Node p=new Node(val);
        if(pos==0){
            p.setNext(head);
            head=p;
            return;
        }
        int i=0;
        temp=head;
        while(i<pos-1){
            i++;
            temp=temp.getNext();
        }
        p.setNext(temp.getNext());
        temp.setNext(p);
    }

}

