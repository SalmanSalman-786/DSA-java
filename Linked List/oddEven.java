public class oddEven {

    public static Node getAnswer(Node head){
        if(head==null || head.next==null){
            return head;
        }
        
        Node odd = head;
        Node even = head.next;

        Node evenHead = even;

        while(even!=null && even.next!=null){
            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;

    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        Node head = new Node(arr[0]);
        Node curr = head;
        for(int i=1;i<arr.length;i++){
            curr.next = new Node(arr[i]);
            curr = curr.next;
        }
        curr.next = null ;

        head = getAnswer(head);
        curr = head;
        while(curr!=null){
            System.err.print(curr.data+"->");
            curr = curr.next;
        }

        System.out.println("NULL");


    }
    
}
