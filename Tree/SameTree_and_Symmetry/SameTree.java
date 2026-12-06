import java.util.Scanner;

class Node{
    int val;
    Node left,right;
    Node(int val){
        this.val = val;
        left = null;
        right = null;
    }
}
public class SameTree {
    static Scanner sc = new Scanner(System.in);
    static Node buildTree(){
        System.out.println("Enter val(-1 for null):");
        int val = sc.nextInt();
        if(val == -1){
            return null;
        }
        Node root = new Node(val);
        System.out.println("Enter left node of "+val);
        root.left = buildTree();
        System.out.println("Enter right node of "+val);
        root.right = buildTree();

        return root;
    }
    static boolean SameTreeCheck(Node root1,Node root2){
        if(root1==null && root2==null){
            return true;
        }
        if(root1==null || root2==null){
            return false;
        }
        if(root1.val!=root2.val){
            return false;
        }
        boolean left = SameTreeCheck(root1.left,root2.left);
        boolean right = SameTreeCheck(root1.right, root2.right);

        return left && right;
    }
    public static void main(String[] args) {
        Node root1 = buildTree();
        Node root2 = buildTree();

        if(SameTreeCheck(root1, root2)){
            System.out.println("Win");
        }else{
            System.out.println("Loss");
        }
    }
    
}
