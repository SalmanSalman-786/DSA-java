package Tree.Cousins;

import java.util.*;
import Tree.TreeUtils;
import Tree.TreeUtils.Node;

public class DFS {

    static Node xParent;
    static Node yParent;
    static int xLevel;
    static int yLevel;

    private static boolean isCousins(Node root, int x, int y) {

        xParent = null;
        yParent = null;
        xLevel = -1;
        yLevel = -1;

        dfs(root, null, 0, x, y);

        return xParent != null &&
               yParent != null &&
               xParent != yParent &&
               xLevel == yLevel;
    }

    private static void dfs(Node root, Node parent,
                            int level, int x, int y) {

        if (root == null) {
            return;
        }

        if (root.val == x) {
            xParent = parent;
            xLevel = level;
        }

        if (root.val == y) {
            yParent = parent;
            yLevel = level;
        }

        dfs(root.left, root, level + 1, x, y);
        dfs(root.right, root, level + 1, x, y);
    }

    public static void main(String[] args) {

        Node root = TreeUtils.buildTree();

        System.out.println(isCousins(root, 4, 6));
    }
}