public class swapNodes {
    
    public static Node getAnswer(Node head){
        Node dummy = new Node(0);
        dummy.next = head;
        Node prev = dummy;
        while(prev.next!=null && prev.next.next!=null){
            Node first = prev.next;
            Node second = first.next;

            first.next = second.next;
            second.next = first;
            prev.next = second;
            prev = first;
        }
        return dummy.next;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8};
        Node head = new Node(arr[0]);
        Node curr = head;
        for(int i=1;i<arr.length;i++){
            curr.next = new Node(arr[i]);
            curr = curr.next;
        }
        curr.next = null;
        head = getAnswer(head);
        curr = head;
        while(curr!=null){
            System.out.print(curr.data+"->");
            curr = curr.next;
        }
        System.out.println("NULL");
    }
}
