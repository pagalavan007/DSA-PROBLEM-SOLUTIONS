/* Structure of a Linked List Node
class Node {
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}*/

class Solution {
    Node divide(Node head) {
        // code here
        Node temp=head;
        Node even=new Node(-1);
        Node odd=new Node(-1);
        Node temp1=even;
        Node curr=even;
        Node temp2=odd;
        while(temp!=null){
            Node next=temp.next;
            if((temp.data)%2==0){
                even.next=temp;
                even=even.next;
                temp.next=null;
                
            }
            else{
                odd.next=temp;
                odd=odd.next;
                temp.next=null;
            }
            temp=next;
        }
        even.next=temp2.next;
        
        return curr.next;
    }
}