public class palindrome {

    public static boolean getAnswer(Node head){
        if(head == null || head.next==null){
            return true;
        }
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast=fast.next.next;
        }
        Node prev = null;
        Node curr = slow;
        while(curr!=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node last = prev;
        Node first = head;
        while(last!=null){
            if(last.data != first.data){
                return false;
            }
            first = first.next;
            last = last.next;
            
        }
        return true;

    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 2};

        Node head = new Node(arr[0]);
        Node curr = head;

        for (int i = 1; i < arr.length; i++) {
            curr.next = new Node(arr[i]);
            curr = curr.next;
        }

        System.out.println(getAnswer(head)
                ? "Palindrome"
                : "Not a palindrome");
    }
    
}
