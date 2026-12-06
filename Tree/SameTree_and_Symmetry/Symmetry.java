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

public class Symmetry {
    static Scanner sc = new Scanner(System.in);
    static Node buildTree(){
        System.out.println("Enter val(-1for null):");
        int val = sc.nextInt();
        if(val == -1){
            return null;
        }
        Node root = new Node(val);
        root.left = buildTree();
        root.right = buildTree();
        return root;
    }
    static boolean SymmetryCheck(Node root1,Node root2){
        if(root1==null && root2==null){
            return true;
        }
        if(root1==null || root2==null){
            return false;
        }
        if(root1.val!=root2.val){
            return false;
        }
        return SymmetryCheck(root1.left, root2.right) && SymmetryCheck(root1.right, root2.left);
    }
    public static void main(String[] args) {
         Node root = buildTree();

        if (SymmetryCheck(root.left, root.right)) {
            System.out.println("Symmetric Tree");
        } else {
            System.out.println("Not Symmetric Tree");
        }
    }
    
}
