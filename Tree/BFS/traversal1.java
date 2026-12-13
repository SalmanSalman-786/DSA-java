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

public class traversal1 {

    static Scanner sc = new Scanner(System.in);

    static Node buildTree(){
        System.out.print("Enter val(-1for null):");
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
    static List<List<Integer>> BFS(Node root){

        List<List<Integer>> ans = new ArrayList<>();

        if(root == null){
            return ans;
        }

        Queue<Node> queue = new java.util.LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            List<Integer>arr = new ArrayList<>();
            int size = queue.size();
            for(int i=0;i<size;i++){
                Node res = queue.poll();
                arr.add(res.val);
                if(res.left!=null){
                    queue.offer(res.left);
                }
                if(res.right!=null){
                    queue.offer(res.right);
                }
            }
            ans.add(arr);
        }
        return ans;

    }
    public static void main(String[] args) {
        Node root = buildTree();
        System.out.println("BFS traversal");
        System.out.println(BFS(root));
    }
    
}
