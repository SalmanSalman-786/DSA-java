package Tree;

import java.util.*;

import Tree.TreeUtils;
import Tree.TreeUtils.Node;

public class sample {

    
    static Map<Integer, int[]> map = new TreeMap<>();

    public static void dfs(Node root, int level, int hd) {
        if (root == null) {
            return;
        }
        if (!map.containsKey(hd)){
            map.put(hd, new int[]{root.val,level});
        }
        map.get(hd).add(int[]{root.val,level})
        dfs(root.left, level + 1, hd - 1);
        dfs(root.right, level + 1, hd + 1);

    }

    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        dfs(root, 0, 0);
        

    }

}
