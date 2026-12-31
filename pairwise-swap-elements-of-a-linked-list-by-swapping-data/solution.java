/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
};*/

class Solution {
    public Node pairwiseSwap(Node head) {
        // code here
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            Node knode=temp.next;
            if(knode==null){
                if(prev!=null){
                    prev.next=temp;
                }
                break;
            }
        
        Node next=knode.next;
        knode.next=null;
        Node newhead=reverse(temp);
        if(temp==head){
            head=newhead;
        }
        else{
            prev.next=newhead;
        }
        prev=temp;
        temp=next;
        }
        return head;
    }
    public static Node reverse(Node temp){
        Node prev=null;
        while(temp!=null){
            Node curr=temp.next;
            temp.next=prev;
            prev=temp;
            temp=curr;
        }
        return prev;
    }
}