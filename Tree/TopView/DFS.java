package Tree.TopView;

import java.util.*;

import Tree.TreeUtils;
import Tree.TreeUtils.Node;

public class DFS{

    
    static Map<Integer, int[]> map = new TreeMap<>();

    public static void dfs(Node root, int level, int hd) {
        if (root == null) {
            return;
        }
        if (!map.containsKey(hd) || level < map.get(hd)[1]) {
            map.put(hd, new int[]{root.val,level});
        }
        dfs(root.left, level + 1, hd - 1);
        dfs(root.right, level + 1, hd + 1);

    }

    public static void main(String[] args) {
        Node root = TreeUtils.buildTree();
        dfs(root, 0, 0);
        ArrayList<Integer> ans = new ArrayList<>();
        for(int val[]:map.values()){
            ans.add(val[0]);
        }
        System.out.println(ans);

    }

}
