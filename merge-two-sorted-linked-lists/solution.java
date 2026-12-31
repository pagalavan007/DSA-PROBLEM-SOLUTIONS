/*  Structure of Linked List Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
} */

class Solution {
    Node sortedMerge(Node head1, Node head2) {
        // code here
        List<Integer> hmap=new ArrayList<>();
        Node temp1=head1;
        Node temp2=head2;
        int i=0;
        while(temp1!=null){
            hmap.add(temp1.data);
            temp1=temp1.next;
            i++;
        }
        while(temp2!=null){
            hmap.add(temp2.data);
            temp2=temp2.next;
            i++;
        }
        Collections.sort(hmap);
        Node head=new Node(hmap.get(i-1));
        i--;
        Node temp=head;
        while(i>0){
            Node node=new Node(hmap.get(i-1));
            node.next=head;
            head=node;
            i--;
        }
        return head;
    }
}