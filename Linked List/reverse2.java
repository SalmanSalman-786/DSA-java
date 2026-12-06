public class reverse2 {
    public static Node getAnswer(Node head,int left,int right){
        Node dummy = new Node(0);
        dummy.next = head;
        Node prevLeft = dummy;
        for(int i=1;i<left;i++){
            prevLeft = prevLeft.next;
        }
        Node curr = prevLeft.next;
        Node prev = null;
        for(int i=0;i<=(right-left);i++){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node leftNode = prevLeft.next;
        prevLeft.next = prev;
        leftNode.next = curr;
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
        head = getAnswer(head,3,7);
        curr = head;
        while(curr!=null){
            System.out.print(curr.data+"->");
            curr = curr.next;
        }
        System.out.println("NULL");

    }
}
