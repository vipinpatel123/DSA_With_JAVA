package dsacode.linkedlistex2;

public class LinkedList {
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
    }
   public void display(){
        if(head==null){
            System.out.println("List is empty!");
            return;
        }
        Node temp;
        temp=head;
        while(temp!=null){
            System.out.print(temp.getData()+"->");
            temp=temp.getNext();
        }
   }
   public int getCount(){
        int count=0;
        Node temp;
        temp=head;
        while(temp!=null){
            count++;
            temp=temp.getNext();
        }
        return count;

   }
   public int searchNode(int x){
        if(head==null){
            return 0;
        }
        int pos=0;
        Node temp;
        temp=head;
        while(temp!=null){
            pos++;
            if(temp.getData()==x){
                return pos;
            }
            temp=temp.getNext();
        }
        return -1;
   }
   public void prepend(int x){
        Node p=new Node(x);
        p.setNext(head);
        head=p;
   }
   public void insert(int x){
       Node p;
       p=new Node(x);
       if(head==null){
           head=p;
           return;
       }

       if(x<head.getData()){
           p.setNext(head);
           head=p;
           return;
       }
       Node temp=head;
       Node prev=null;
       while(temp!=null && temp.getData()<x){
           prev=temp;
           temp=temp.getNext();
       }
       if(temp==null){
           prev.setNext(p);
       }else{
           prev.setNext(p);
           p.setNext(temp);
       }
   }
   public void delFirst(){
        if(head==null){
            System.out.println("Empty list");
            return;
        }
        head=head.getNext();
   }
    public void delLast(){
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
    public void delLast2(){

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
    public void delAny(int x){
        if(head==null){
            System.out.println("Empty list");
            return;
        }
        if(head.getData()==x){
            head=head.getNext();
            return;
        }
        Node temp=head;
        Node prev=null;
        while(temp!=null && temp.getData()!=x){
            prev=temp;
            temp=temp.getNext();
        }
        if(temp==null){
            System.out.println("Node not found");
            return;
        }
        if(temp.getNext()==null){
            prev.setNext(null);
        }else{
            prev.setNext(temp.getNext());
        }
        System.out.println("Node deleted");
    }
}
