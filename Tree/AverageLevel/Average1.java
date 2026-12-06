package Tree.AverageLevel;

import java.util.*;
import Tree.TreeUtils;
import Tree.TreeUtils.Node;

public class Average1{
    static List<Integer> LevelAverage(Node root){
        List<Integer> ans = new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int sum = 0;
            int size = queue.size();
            for(int i=0 ; i < size ; i++){
                Node node = queue.poll();
                sum+=node.val;
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
            }
            ans.add(sum/size);
        }
        return ans;
    }
    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        System.out.println("Average of each level:");
        System.out.println(LevelAverage(root));
    }
}