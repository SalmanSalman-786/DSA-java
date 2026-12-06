public class MiddileElement {
    public static Node getAnswer(Node head){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        Node head = new Node(arr[0]);
        Node curr = head;
        for(int i = 1;i < arr.length;i++){
            curr.next = new Node(arr[i]);
            curr = curr.next;
        }
        curr.next = null;
        Node slow = getAnswer(head);
        while(slow!=null){
            System.out.print(slow.data+"->");
            slow = slow.next;
        }
        System.out.println("NULL");
    }
    
}
