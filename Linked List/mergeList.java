public class mergeList {
    public static Node getAnswer(Node list1,Node list2){
        Node dummy = new Node(0);
        Node curr = dummy;
        while(list1!=null && list2!=null){
            if(list1.data<=list2.data){
                curr.next = list1;
                curr = curr.next;
                list1 = list1.next;
            }
            else{
                curr.next = list2;
                curr = curr.next;
                list2 = list2.next;
            }
        }
        if(list1!=null){
            curr.next = list1;
        }
        if(list2!=null){
            curr.next = list2;
        }
        return dummy.next;
    }
    public static void main(String[] args) {
        int arr1[] = {1,2,4};
        int arr2[] = {1,3,4};
        Node head1 = new Node(arr1[0]);
        Node head2 = new Node(arr2[0]);
        Node curr1 = head1;
        Node curr2 = head2;
        for(int i=1;i<arr1.length;i++){
            curr1.next = new Node(arr1[i]);
            curr1 = curr1.next;
        }
        curr1.next = null;

        for(int i=1;i<arr2.length;i++){
            curr2.next = new Node(arr2[i]);
            curr2 = curr2.next;
        }
        curr2.next = null;

        Node head = getAnswer(head1, head2);
        Node curr = head;
        while(curr!=null){
            System.out.print(curr.data+"->");
            curr = curr.next;
        }
        System.out.println("NULL");

    }
    
}
