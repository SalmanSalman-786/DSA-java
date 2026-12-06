public class rotateList {
    public static Node getAnswer(Node head , int k){
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        Node curr = head;
        int len = 1;
        while(curr.next!= null){
            len = len + 1;
            curr = curr.next;
        }
        k=k%len;
        if(k==0){
            return head;
        }
        curr.next = head;
        Node start = head;
        for(int i=1;i<len-k;i++){
            start = start.next;
        }
        head = start.next;
        start.next = null;
        return head;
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
        head = getAnswer(head, 2);
        curr = head;
        while(curr!=null){
            System.out.print(curr.data+"->");
            curr = curr.next;
        }
        System.out.println("NULL");
    }
}
