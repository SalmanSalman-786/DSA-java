package Tree.Balanced_tree;

import Tree.TreeUtils;
import Tree.TreeUtils.Node;
import java.util.*;

public class BFS {

    private static  boolean balanceCheck(Node root){
        if (root==null) {
            return true;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            Node node = queue.poll();
            int left = height(node.left);
            int right = height(node.right);
            if(Math.abs(left-right)>1){
                return false;
            }
            if(node.left!=null){
                queue.offer(node.left);
            }
            if(node.right!=null){
                queue.offer(node.right);
            }
        }
        return true;
    }
    private static int height(Node root){
        if(root==null){
            return 0;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        int height = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){
                Node node = queue.poll();
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                queue.offer(node.right);
                }
            }
            height++;
        }
        return height;
    }
    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        System.out.println(
            balanceCheck(root) ? "Balanced" : "Not Balanced"
        );

    }
}
