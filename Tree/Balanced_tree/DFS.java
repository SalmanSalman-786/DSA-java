package Tree.Balanced_tree;

import java.util.*;
import Tree.TreeUtils;
import Tree.TreeUtils.Node;

public class DFS {

    private static int balanceCheck(Node root){
        if(root==null){
            return 0;
        }
        int left = balanceCheck(root.left);
        if(left == -1) return -1;
        int right = balanceCheck(root.right);
        if(right == -1) return -1;

        if(Math.abs(left-right)>1){
            return -1;
        }

        return Math.max(left,right)+1;

    }
    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        if(balanceCheck(root)==-1){
            System.out.println("Not balanced");
        }else{
        System.out.println("balanced");
        }
    }
}
