public class cycle {

    public static boolean getAnswer(Node head){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {3,2,0,4};
        Node head = new Node(arr[0]);
        Node curr = head;
        for(int i=1;i<arr.length;i++){
            curr.next = new Node(arr[i]);
            curr = curr.next;
        }
        curr.next = head.next;

        if(getAnswer(head)){
            System.out.println("Cycle Detected");
        }else{
            System.out.println("No Cycle");
        }

    }
    
}
