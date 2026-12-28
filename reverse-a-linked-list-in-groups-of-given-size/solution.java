/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int key)
    {
        data = key;
        next = null;
    }
}*/

class Solution {
    public Node reverseKGroup(Node head, int k) {
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            Node knode=kfind(temp,k);
            
            if(knode==null){
                knode = temp;
                while(knode.next != null){
                    knode = knode.next;
                }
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

    public static Node kfind(Node temp, int k) {
        while (k > 1 && temp != null) {
            temp = temp.next;
            k--;
        }
        return temp;
    }

    public static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
