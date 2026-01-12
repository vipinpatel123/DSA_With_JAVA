package dsa.polynomialadd;

public class Poly {
    private Node head;

    public Poly() {
        this.head = null;
    }
    public void append(int coeff,int exp){
        Node p=new Node(coeff,exp);
        if(head==null){
            head=p;
            return;
        }
        Node temp=head;
        while(temp.getNext()!=null){
            temp=temp.getNext();
        }
        temp.setNext(p);
    }
    public void show(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.getCoeff()+"X^"+temp.getExp()+"+");
            temp=temp.getNext();
        }

        System.out.println("\b ");
    }
    public void add(Poly p1,Poly p2){
     if(p1.head==null && p2.head==null){
         System.out.println("Addition not possible");
         return;
        }
     Node p,temp=null,q=null;
     Node first,sec;
     first=p1.head;
     sec=p2.head;
     while(first!=null && sec!=null){
         p=new Node();
         if(head==null){
             head=p;
         }else{
             temp.setNext(p);
         }
         temp=p;
         if(first.getExp()<sec.getExp()){
             temp.setCoeff(first.getCoeff());
             temp.setExp(first.getExp());
             first=first.getNext();
         }else if(sec.getExp()<first.getExp()){
             temp.setCoeff(sec.getCoeff());
             temp.setExp(sec.getExp());
             sec=sec.getNext();
         }else{
             temp.setCoeff(first.getCoeff()+sec.getCoeff());
             temp.setExp(first.getExp());
             first=first.getNext();
             sec=sec.getNext();
         }
     }
     if(first!=null){
         q=first;
     }else{
         q=sec;
     }
     while(q!=null){
         p=new Node();
         if(head==null){
             head=p;
         }else{
             temp.setNext(p);
         }
         temp=p;
         temp.setCoeff(q.getCoeff());
         temp.setExp(q.getExp());
         q=q.getNext();
     }
    }
}
