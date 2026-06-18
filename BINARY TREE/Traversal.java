import java.util.*;

class Node{
    int data;
    Node left,right;
    Node(int data){
        this.data=data;
    }
}

class Function{
    // Inorder Traversal (Left → Root → Right)
    public static void inorder(Node root){
    if (root==null){
        return;
    }
    inorder(root.left);
    System.out.print(root.data+" ");
    inorder(root.right);
    }

    public static void preorder(Node root){
    if (root==null){
        return;
    }
    System.out.print(root.data+" ");
    preorder(root.left);
    preorder(root.right);
    }

    public static void postorder(Node root){
    if (root==null){
        return;
    }
    postorder(root.left);
    postorder(root.right);
    System.out.print(root.data+" ");
    }
    
}

public class Traversal{
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        System.out.print("Inorder: ");
        Function.inorder(root);
        System.out.println();
        System.out.print("Preorder: ");
        Function.preorder(root);
        System.out.println();
        System.out.print("postorder: ");
        Function.postorder(root);
    }
}