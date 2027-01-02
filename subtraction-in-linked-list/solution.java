/*
Structure of LinkedList Node
class Node
{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/

class Solution {
    public Node subLinkedList(Node head1, Node head2) {
        // code here
        int n1=findlength(head1);
        int n2=findlength(head2);
        if(n2>n1){
            Node temporary=head1;
            head1=head2;
            head2=temporary;
        }
        Node tra1=head1;
        Node tra2=head2;
        if(n1==n2){
            while(tra1!=null&&tra2!=null){
                if(tra2.data>tra1.data){
                    Node temporary=head1;
                    head1=head2;
                    head2=temporary;
                    break;
                }
                else if(tra2.data<tra1.data){
                    break;
                }
                else{
                    tra1=tra1.next;
                    tra2=tra2.next;
                }
            }
            
        }
        Node temp1=reverse(head1);
        Node temp2=reverse(head2);
        int diff=0;
        Node dummy=new Node(-1);
        Node curr=dummy;
        int borrow=0;
        while(temp1!=null&&temp2!=null){
            diff=temp1.data-temp2.data-borrow;
            borrow=0;
            if(diff<0){
                diff=10+diff;
                borrow=1;
            }
            Node node=new Node(diff);
            curr.next=node;
            curr=curr.next;
            temp1=temp1.next;
            temp2=temp2.next;
        }
        while(temp1!=null){
            diff=temp1.data-borrow;
            borrow=0;
            if(diff<0){
                diff=10+diff;
                borrow=1;
            }
            Node node=new Node(diff);
            curr.next=node;
            curr=curr.next;
            temp1=temp1.next;
        }
        Node head=reverse(dummy.next);
        while(head.data==0&&head.next!=null){
            head=head.next;
        }
        return head;
    }
    public static int findlength(Node temp){
        int i=0;
        while(temp!=null){
            temp=temp.next;
            i++;
        }
        return i--;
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
}