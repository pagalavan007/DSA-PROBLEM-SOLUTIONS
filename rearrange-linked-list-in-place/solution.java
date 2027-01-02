/* Structure of linked list Node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
}*/

class Solution {
    public Node inPlace(Node root) {
        // code Here
        Node temp1=root;
        Node slow=mid(root);
        Node slownext=slow.next;
        slow.next=null;
        Node temp2=reverse(slownext);
        Node dummy=new Node(-1);
        Node curr=dummy;
        
        while(temp1!=null&&temp2!=null){
            curr.next=temp1;
            temp1=temp1.next;
            curr=curr.next;
            
            curr.next=temp2;
            temp2=temp2.next;
            curr=curr.next;
            
            
        }
        while(temp1!=null){
            curr.next=temp1;
            curr=curr.next;
            temp1=temp1.next;
        }
        Node head=dummy.next;
        return head;
    }
    public static Node reverse(Node temp){
        Node curr=temp;
        Node prev=null;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
    public static Node mid(Node temp){
        Node slow=temp;
        Node fast=temp;
        while(fast.next!=null&&fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
}