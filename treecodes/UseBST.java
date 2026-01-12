package dsacode.treecodes;

public class UseBST {
    public static void main(String[] args) {
        BST bst=new BST();
        bst.append(10);
        //bst.append(4);
        //bst.append(15);
        //bst.append(12);
        //bst.append(18);
       // bst.append(7);
        bst.inorder();
        boolean res=bst.deleteNode(20);
        if(res==true){
            System.out.println("Node deleted");
        }else
            System.out.println("Node not deleted");
        System.out.println("After del");
        bst.inorder();

    }
}
