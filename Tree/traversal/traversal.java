import java.util.Scanner;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
        left = null;
        right = null;
    }
}
public class traversal {
    static Scanner sc = new Scanner(System.in);
    static Node buildTree(){
        System.out.print("Enter val(-1 for null):");
        int val = sc.nextInt();
        if(val == -1){
            return null;
        }
        Node root = new Node(val);
        System.out.println("Enter left root of "+val);
        root.left = buildTree();
        System.out.println("Enter right child of "+val);
        root.right = buildTree();
        return root;
    }
    static void inorder(Node root){
        if(root == null){
            return ;
        }
        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }
    static void preorder(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }
    static void postorder(Node root){
        if(root == null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }

    public static void main(String[] args) {
        Node root = buildTree();
        System.out.println("\ninorder Traversal");
        inorder(root);
        System.out.println("\ninorder Traversal");
        preorder(root);
        System.out.println("\ninorder Traversal");
        postorder(root);
    }
    
}
