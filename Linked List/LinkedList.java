class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class LinkedList{
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        Node head = new Node(arr[0]);
        Node curr = head;
        for(int i=1;i<arr.length;i++){
            curr.next = new Node(arr[i]);
            curr = curr.next;
        }
        curr.next = null ;
        Node next1 = head;
        while(next1!=null){
            System.out.println(next1.data);
            next1 = next1.next;
        }

    }
    

}