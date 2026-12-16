package Tree.pathLength;
import Tree.TreeUtils;
import Tree.TreeUtils.Node;
import java.util.*;

public class PathLength {


    public static boolean Answer(Node root,int sum,int targetSum){
        if(root == null){
            return false;
        }

        sum = sum+root.val;

        if(root.left == null && root.right == null){
            if(sum==targetSum){
                return true;
            }
        }
        
        return Answer(root.left,sum,targetSum) || Answer(root.right,sum,targetSum);
        
        

    }

    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        int targetSum=22;
        if(Answer(root,0,targetSum)){
            System.out.println("path Exists");
        }
        
    }
    
}
