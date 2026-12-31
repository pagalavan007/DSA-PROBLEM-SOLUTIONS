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
        
        Node temp1=head1;
        Node temp2=head2;
        Node tail=new Node(-1);
        Node head=tail;
        while(temp1!=null&&temp2!=null){
            
            if(temp1.data<temp2.data){
                Node node =new Node(temp1.data);
                tail.next=node;
                tail=node;
                temp1=temp1.next;
                
            }
            else{
                Node node =new Node(temp2.data);
                tail.next=node;
                tail=node;
                temp2=temp2.next;
            }
            
        }
        while(temp1!=null){
            Node node =new Node(temp1.data);
            tail.next=node;
            tail=node;
            temp1=temp1.next;
        }
        while(temp2!=null){
            Node node =new Node(temp2.data);
            tail.next=node;
            tail=node;
            temp2=temp2.next;
        }
        head=head.next;
        return head;
    }
}