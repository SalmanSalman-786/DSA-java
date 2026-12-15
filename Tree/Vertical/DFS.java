
package Tree.Vertical;

import java.util.*;
import Tree.TreeUtils;
import Tree.TreeUtils.Node;

public class DFS {

    static List<int[]> list = new ArrayList<>();

    private static void dfsTraversal(Node root, int row, int col) {

        if (root == null) {
            return;
        }

        list.add(new int[]{col, row, root.val});

        dfsTraversal(root.left, row + 1, col - 1);
        dfsTraversal(root.right, row + 1, col + 1);
    }

    public static void main(String[] args) {

        Node root = TreeUtils.buildTree();

        // 1. DFS
        dfsTraversal(root, 0, 0);

        // 2. Sorting
        list.sort((a, b) -> {

            if (a[0] != b[0])
                return Integer.compare(a[0], b[0]);

            if (a[1] != b[1])
                return Integer.compare(a[1], b[1]);

            return Integer.compare(a[2], b[2]);
        });

        // 3. Grouping
        List<List<Integer>> ans = new ArrayList<>();

        int prevCol = Integer.MIN_VALUE;

        for (int[] node : list) {

            if (node[0] != prevCol) {
                ans.add(new ArrayList<>());
                prevCol = node[0];
            }

            ans.get(ans.size() - 1).add(node[2]);
        }

        System.out.println(ans);
    }
}
