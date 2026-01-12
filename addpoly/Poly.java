package dsacode.addpoly;

public class Poly {
    private Node head;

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
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.getCoeff()+"+x^"+temp.getExp()+"+");
            temp=temp.getNext();
        }
    }
    public void add(Poly first,Poly sec){
        if(first.head==null && sec.head==null){
            System.out.println("Addition not possible");
            return;
        }
        Node f,s,p,temp=null;
        Node q;
        f=first.head;
        s=sec.head;
        while(f!=null && s!=null){
            p=new Node();
            if(head==null){
                head=p;
            }else{
                temp.setNext(p);
            }
            temp=p;
            if(f.getExp()<s.getExp()){
                p.setExp(f.getExp());
                p.setCoeff(f.getCoeff());
                f=f.getNext();
            }else if(s.getExp()<f.getExp()){
                p.setExp(s.getExp());
                p.setCoeff(s.getCoeff());
                s=s.getNext();
            }else{
                p.setExp(f.getExp());
                p.setCoeff(f.getCoeff()+s.getCoeff());
                f=f.getNext();
                s=s.getNext();
            }

        }
        if(f!=null){
            q=f;
        }else{
            q=s;
        }
        while(q!=null){
            p=new Node();
            if(head==null){
                head=p;
            }else{
                temp.setNext(p);
            }
            temp=p;
            p.setExp(q.getExp());
            p.setCoeff(q.getCoeff());
            q=q.getNext();
        }
    }
}
