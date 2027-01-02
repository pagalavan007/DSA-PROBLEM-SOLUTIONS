/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node bottom;

    Node(int x) {
        data = x;
        next = null;
        bottom = null;
    }
}*/

class Solution {
    public Node flatten(Node head) {
        // code here
        if(head==null||head.next==null){
            return head;
        }
        
        Node mid=midfind(head);
        Node right=mid.next;
        mid.next=null;
        Node lefthead=flatten(head);
        Node righthead=flatten(right);
        Node root=merge(lefthead,righthead);
        return root;
    }
    public static Node midfind(Node temp){
        Node slow=temp;
        Node fast=temp;
        while(fast.next!=null&&fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static Node merge(Node head1,Node head2){
        Node temp1=head1;
        Node temp2=head2;
        Node dummy=new Node(-1);
        Node curr=dummy;
        while(temp1!=null&&temp2!=null){
            if(temp1.data<temp2.data){
                curr.bottom=temp1;
                temp1=temp1.bottom;
            }
            else{
                curr.bottom=temp2;
                temp2=temp2.bottom;
            }
            curr=curr.bottom;
        }
        while(temp1!=null){
            curr.bottom=temp1;
            temp1=temp1.bottom;
            curr=curr.bottom;
        }
        while(temp2!=null){
            curr.bottom=temp2;
            temp2=temp2.bottom;
            curr=curr.bottom;
        }
        Node root=dummy.bottom;
        return root;
    }
}