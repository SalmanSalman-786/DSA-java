public class Intersection {

    public static Node getIntersectionNode(Node headA , Node headB){
        Node curr1 = headA;
        Node curr2 = headB;
        while (curr1!=curr2){
            if(curr1==null){
                curr1 = headB;
            }else{
                curr1 = curr1.next;
            }
            if(curr2==null){
                curr2 = headA;
            }
            else{
                curr2 = curr2.next;
            }
        }
        return curr1;
    }
    public static void main(String[] args) {

        Node common = new Node(8);
        common.next = new Node(10);

        // List A: 1 -> 2 -> 8 -> 10
        Node headA = new Node(1);
        headA.next = new Node(2);
        headA.next.next = common;

        // List B: 3 -> 4 -> 5 -> 8 -> 10
        Node headB = new Node(3);
        headB.next = new Node(4);
        headB.next.next = new Node(5);
        headB.next.next.next = common;

        Node answer = getIntersectionNode(headA,headB);
        System.out.println(answer.data);
    }
}
