public class n_jumb {
    public static Node getAnswer(Node head,int pos){
    
        int jump = pos+1;
        Node curr = head;
        for(int i = 0;i < jump;i++){
            curr = curr.next;
        }
        Node fast = curr;
        Node slow = head;
        while(fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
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

        head = getAnswer(head,2);
        
    }
}
