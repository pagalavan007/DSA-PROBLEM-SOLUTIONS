/*
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/

class Solution {
    public Node addTwoLists(Node head1, Node head2) {
        // code here
        Node newhead1=reverse(head1);
        Node newhead2=reverse(head2);
        Node temp1=newhead1;
        Node temp2=newhead2;
        Node dummy=new Node(-1);
        Node curr=dummy;
        int sum=0;
        int carry=0;
        while(temp1!=null&&temp2!=null){
            sum=temp1.data+temp2.data+carry;
            carry=sum/10;
            sum=sum%10;
            Node node=new Node(sum);
            curr.next=node;
            curr=curr.next;
            temp1=temp1.next;
            temp2=temp2.next;
        }
        while(temp1!=null){
            sum=temp1.data+carry;
            carry=sum/10;
            sum=sum%10;
            Node node=new Node(sum);
            curr.next=node;
            curr=curr.next;
            temp1=temp1.next;
        }
        while(temp2!=null){
            sum=temp2.data+carry;
            carry=sum/10;
            sum=sum%10;
            Node node=new Node(sum);
            curr.next=node;
            curr=curr.next;
            temp2=temp2.next;
        }
        if(carry==1){
            Node node=new Node(1);
            curr.next=node;
            curr=curr.next;
        }
        Node he1=dummy.next;
        Node head=reverse(he1);
        while(head.data==0&&head.next!=null){
            head=head.next;
        }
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