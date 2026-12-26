/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public boolean isPalindrome(Node head) {
        // code here
        Node temp=head;
        Node curr1=head;
        int size=0;
        while(temp!=null){
            temp=temp.next;
            size++;
        }
        int half=size/2;
        Node newhead=split(head,half);
        
        Node curr2=newhead;
        boolean ans=true;
        while(curr2!=null){
            if(curr1.data!=curr2.data){
                return false;
            }
            curr1=curr1.next;
            curr2=curr2.next;
            
        }
        
        return ans;
    }
    public static Node split(Node head,int half){
        int i=0;
        Node temp=head;
        while(i<half){
            temp=temp.next;
            i++;
        }
        Node curr=temp;
        Node prev=null;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        Node newhead=prev;
        return newhead;
    }
}