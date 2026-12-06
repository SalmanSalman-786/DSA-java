class reverse{

    public static Node getAnswer(Node head){
        Node prev = null;
        Node curr = head;
        if(head.next==null){
            return head;
        }

        while(curr!=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next; 
        }
        return prev;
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