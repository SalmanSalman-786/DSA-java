package Tree.leftView;

import Tree.TreeUtils;
import Tree.TreeUtils.Node;

import java.util.*;

public class leftView {
    private static ArrayList<Integer> bfsAnswer(Node root){
        ArrayList<Integer> ans = new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){
                Node node = queue.poll();
                if(i==0){
                    ans.add(node.val);
                }
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        System.out.println("left view:\n"+bfsAnswer(root));
    }
    
}
