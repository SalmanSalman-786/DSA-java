public class kGroupReverse {

    public static Node getAnswer(Node head, int k) {
        if (head == null || k <= 1) {
            return head;
        }

        Node dummy = new Node(0);
        dummy.next = head;
        Node leftGroup = dummy;

        while (true) {
            Node kthNode = leftGroup;

            for (int i = 0; i < k; i++) {
                kthNode = kthNode.next;

                if (kthNode == null) {
                    return dummy.next;
                }
            }

            Node rightGroup = kthNode.next;

            Node prev = rightGroup;
            Node curr = leftGroup.next;

            while (curr != rightGroup) {
                Node next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            Node temp = leftGroup.next;
            leftGroup.next = kthNode;
            leftGroup = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};

        Node head = new Node(arr[0]);
        Node curr = head;

        for (int i = 1; i < arr.length; i++) {
            curr.next = new Node(arr[i]);
            curr = curr.next;
        }

        head = getAnswer(head, 3);

        curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }

        System.out.println("null");
    }
}
