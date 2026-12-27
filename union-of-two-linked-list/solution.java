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
        LinkedHashSet<Integer> ss = new LinkedHashSet<>();

        Node temp1 = head1;
        while(temp1 != null){
            ss.add(temp1.data);
            temp1 = temp1.next;
        }

        Node temp2 = head2;
        while(temp2 != null){
            ss.add(temp2.data);
            temp2 = temp2.next;
        }

        Node head = null;
        Node tail = null;

        for(int i : ss){
            Node node = new Node(i);

            if(head == null){
                head = node;
                tail = node;
            }
            else{
                tail.next = node;
                tail = node;
            }
        }

        return head;
    }
}