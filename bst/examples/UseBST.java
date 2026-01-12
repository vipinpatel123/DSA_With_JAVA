package dsa.bst.examples;

public class UseBST {
    public static void main(String[] args) {
        BST bst =new BST();
        bst.append(10);
        bst.append(5);
        bst.append(20);
        bst.append(3);
        bst.append(8);
        bst.append(15);
        bst.append(25);
        bst.preorder2();
    }
}
