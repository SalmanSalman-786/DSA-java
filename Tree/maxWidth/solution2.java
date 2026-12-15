package Tree.maxWidth;
import Tree.TreeUtils;
import Tree.TreeUtils.Node;
import java.util.*;

class pair{
    Node node;
    int index;
    pair(Node node,int index){
        this.node = node;
        this.index = index;
    }
}
public class solution2 {
    int maxWidth = 0;
    public int bfsSolution(Node root){

        if(root==null){
            return maxWidth;
        }

        Queue<pair> queue = new LinkedList<>();
        queue.offer(new pair(root,0));
        while(!queue.isEmpty()){
            int size = queue.size();
            int first = queue.peek().index;
            int last = first;
            for(int i=0;i<size;i++){
                pair node = queue.poll();
                last = node.index;
                if(node.node.left!=null){
                    queue.offer(new pair(node.node.left,2*node.index));
                }
                if(node.node.right!=null){
                    queue.offer(new pair(node.node.right,2*node.index+1));
                }
            }
            maxWidth=Math.max(maxWidth,last-first+1);
        }
        return maxWidth;

    }
    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        solution2 obj = new solution2();
        System.out.println(obj.bfsSolution(root));

    }
}
