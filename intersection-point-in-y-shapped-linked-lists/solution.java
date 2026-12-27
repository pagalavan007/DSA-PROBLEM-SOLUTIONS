/* Structure of a Linked List node
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node intersectPoint(Node head1, Node head2) {
        // code here
        int n1=0;
        int n2=0;
        Node temp1=head1;
        Node temp2=head2;
        while(temp1!=null){
            temp1=temp1.next;
            n1++;
        }
        while(temp2!=null){
            temp2=temp2.next;
            n2++;
        }
        if(n1>n2){
            return collision(head1,head2,n1-n2);
        }
        else{
            return collision(head2,head1,n2-n1);
        }
        
        
    }
    public static Node collision(Node head1,Node head2,int d){
        Node t1=head1;
        Node t2=head2;
        while(d>0){
            d--;
            t1=t1.next;
        }
        while(t1!=t2){
            t1=t1.next;
            t2=t2.next;
        }
        return t1;

    }
}