/* Structure of linked list Node
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node addOne(Node head) {
        // code here.
        Node newhead=reverse(head);
        Node temp=newhead;
        boolean carry=true;
        Node last=null;
        while(temp!=null){
            last=temp;
            if(temp.data<9){
                temp.data=temp.data+1;
                carry=false;
                break;
            }
            else{
                temp.data=0;
                temp=temp.next;
            }
        }
        if(carry==true){
            Node node=new Node(1);
            if(last!=null){
                last.next=node;
            }
            else{
                newhead=node;
            }
            
        }
        
        head=reverse(newhead);
        return head;
    }
    public static Node reverse(Node head){
        Node prev=null;
        Node curr=head;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
}