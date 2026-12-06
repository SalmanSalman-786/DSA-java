class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class ArrayToList {

    public Node nodeList(int[] arr) {

        Node head = new Node(arr[0]);
        Node curr = head;

        for (int i = 1; i < arr.length; i++) {
            curr.next = new Node(arr[i]);
            curr = curr.next;
        }

        return head;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        ArrayToList obj = new ArrayToList();

        Node head = obj.nodeList(arr);

        // Print linked list
        Node curr = head;

        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }

        System.out.println("null");
    }
}