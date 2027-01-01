/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
} */

class Solution {
    public Node mergeSort(Node head) {
        // code here
       if(head==null||head.next==null){
           return head;
       }
       Node midnode=findlength(head);
       Node lefthead=head;
       Node righthead=midnode.next;
       midnode.next=null;
       lefthead=mergeSort(lefthead);
       righthead=mergeSort(righthead);
       Node nhead=merge(lefthead,righthead);
       return nhead;
    }
    public static Node findlength(Node head){
        Node slow=head;
        Node fast=head.next;
        while(fast.next!=null&&fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static Node merge(Node lefthead,Node righthead){
        Node dummy=new Node(-1);
        Node temp=dummy;
        Node temp1=lefthead;
        Node temp2=righthead;
        while(temp1!=null&&temp2!=null){
            if(temp1.data<temp2.data){
                temp.next=temp1;
                temp1=temp1.next;
            }else{
                temp.next=temp2;
                temp2=temp2.next;
            }
            temp=temp.next;
        }
        while(temp1!=null){
            temp.next=temp1;
            temp1=temp1.next;
            temp=temp.next;
        }
        while(temp2!=null){
            temp.next=temp2;
            temp2=temp2.next;
            temp=temp.next;
        }
        return dummy.next;
    }
}