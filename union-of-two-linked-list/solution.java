/* Linked List Node Structure
class Node {
    public int data;
    public Node next;

    public Node(int x) {
        data = x;
        next = null;
    }

}*/
class Solution {
    public Node makeUnion(Node head1, Node head2) {
        HashSet<Integer> ss = new HashSet<>();
        Node dummy=new Node(0);
        Node tail=dummy;
        Node temp1 = head1;
        while(temp1!=null){
            if(ss.add(temp1.data)){
                Node node=new Node(temp1.data);
                tail.next=node;
                tail=node;
            }
            temp1=temp1.next;
        }
        Node temp2 = head2;
        while(temp2!=null){
            if(ss.add(temp2.data)){
                Node node=new Node(temp2.data);
                tail.next=node;
                tail=node;
            }
            temp2=temp2.next;
        }

        return dummy.next;
    }
}