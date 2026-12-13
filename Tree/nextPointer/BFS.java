package Tree.nextPointer;
import java.util.*;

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

public class BFS {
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
    private static void bfs(Node root){
        if(root == null){
        return;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){
                Node node = queue.poll();
                if(i!=size-1){
                    node.next = queue.peek();
                }
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
            }
        }
    }
    public static void main(String[] args) {
        Node root = buildTree();
        bfs(root);
        
    }
}
