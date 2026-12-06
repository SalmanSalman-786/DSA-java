
package Tree;

import java.util.Scanner;

public class TreeUtils {

    static Scanner sc = new Scanner(System.in);

    // Common Node class
    public static class Node {
        public int val;
        public Node left;
        public Node right;

        public Node(int val) {
            this.val = val;
            left = null;
            right = null;
        }
    }

    // Common Tree Building Method
    public static Node buildTree() {

        System.out.print("Enter value (-1 for null): ");
        int val = sc.nextInt();

        if (val == -1) {
            return null;
        }

        Node root = new Node(val);

        System.out.println("Enter left child of " + val);
        root.left = buildTree();

        System.out.println("Enter right child of " + val);
        root.right = buildTree();

        return root;
    }
}
