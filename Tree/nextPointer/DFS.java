package Tree.nextPointer;
import java.util.*;
import java.util.Scanner;

class Node{
    int val;
    Node left;
    Node right;
    Node next;
    Node(int val){
        this.val = val;
        left=right=next=null;
    }
}

public class DFS {
    static Scanner sc = new Scanner(System.in);

    private static Node buildTree(){
        System.out.println("enter node(-1):");
        int val = sc.nextInt();
        if(val == -1){
            return null;
        }
        Node node = new Node(val);
        System.out.println("Enter left node:");
        node.left = buildTree();
        System.out.println("Enter right node:");
        node.right = buildTree();

        return node;

    } 
    private static void dfs(Node root){
        if(root==null || root.left==null || root.right == null){
            return;
        }
        root.left.next = root.right;
        if(root.next!=null){
            root.right.next = root.next.left;
        }
        dfs(root.left);
        dfs(root.right);
    }
    public static void main(String[] args) {
        Node root = buildTree();
        dfs(root);
        
    }
}
