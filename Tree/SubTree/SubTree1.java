package Tree.SubTree;

import java.util.*;
import Tree.TreeUtils;
import Tree.TreeUtils.Node;

public class SubTree1 {


    public static boolean checkSame(Node root1,Node root2){
        if(root1==null && root2==null){
            return true;
        }
        if(root1==null||root2==null){
            return false;
        }
        if(root1.val!=root2.val){
            return false;
        }
        return checkSame(root1.left,root2.left) && checkSame(root1.right,root2.right);

    }

    public static boolean isSubtree(Node root1,Node root2){
        if(root2==null){
            return true;
        }
        if(root1==null){
            return false;
        }

        if(checkSame(root1,root2)){
            return true;
        }
        
        return isSubtree(root1.left, root2) ||
               isSubtree(root1.right, root2);

    }


    public static void main(String[] args) {
        Node root1 = TreeUtils.buildTree();
        Node root2 = TreeUtils.buildTree();

        isSubtree(root1,root2);
    }
}