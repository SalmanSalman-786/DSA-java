import java.util.*;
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
public class Bfs {
    static Scanner sc = new Scanner(System.in);
    static Node buildTree(){
        System.out.println("Enter value(-1 for null):");
        int val = sc.nextInt();
        if(val == -1){
            return null;
        }
        Node root = new Node(val);
        System.out.println("Enter left Node of "+val+":");
        root.left = buildTree();
        System.out.println("Enter right Node of "+val+":");
        root.right = buildTree();
        return root;
    }
    static List<List<Integer>> zigzag(Node root){
        List<List<Integer>> ans = new ArrayList<>();
        Queue<Node> queue = new java.util.LinkedList<>();
        if(root == null){
            return ans;
        }
        queue.offer(root);
        boolean flag = true;
        while(!queue.isEmpty()){
            int size = queue.size();
            LinkedList<Integer> level = new java.util.LinkedList<>();
            for(int i=0;i<size;i++){
                Node node = queue.poll();
                if(flag){
                    level.addLast(node.val);
                }else{
                    level.addFirst(node.val);
                }

                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }

            }
            ans.add(level);
            flag = !flag;
        }
        return ans;
    }
    public static void main(String[] args) {
        Node root = buildTree();
        System.out.println("\nZigZag print:");
        System.out.println(zigzag(root));
    }
}
