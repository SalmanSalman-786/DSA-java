package Tree.maxWidth;
import Tree.TreeUtils;
import Tree.TreeUtils.Node;
import java.util.*;


public class solution1 {

    static int maxWidth = 0;
    static List<Integer> firstIndex = new ArrayList<>();

    public static void dfsSolution(Node root,int level,int index){
        if(root==null){
            return;
        }
        if(level == firstIndex.size()){
            firstIndex.add(index);
        }
        maxWidth = Math.max(maxWidth,index-firstIndex.get(level)+1);
        dfsSolution(root.left,level+1,2*index);
        dfsSolution(root.right,level+1,2*index+1);

    }  
    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        dfsSolution(root,0,0);
        System.out.println(maxWidth);
    }
}
