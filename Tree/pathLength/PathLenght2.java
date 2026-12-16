package Tree.pathLength;
import Tree.TreeUtils;
import Tree.TreeUtils.Node;
import java.util.*;
public class PathLenght2 {

    static List<List<Integer>> ans = new ArrayList<>();
    public static void DFS(Node root,int sum,int targetSum,List<Integer> path){
        if(root==null){
            return;
        }
        sum = sum+root.val;
        path.add(root.val);
        if(root.left==null && root.right==null){
            if(sum==targetSum){
                ans.add(new ArrayList<>(path));
            }
        }
        DFS(root.left,sum,targetSum,path);
        DFS(root.right,sum,targetSum,path);
        path.remove(path.size()-1);
    }
    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        int targetSum = 22;
        DFS(root, 0, targetSum, new ArrayList<>());
        System.out.println(ans);
    }
    
}
