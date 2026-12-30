/*
class Node {
    int data;
    Node next;

    Node(int x)
    {
        data = x;
        next = null;
    }
};
*/

class Solution {
    public int cycleStart(Node head) {
        // code here 
        Node slow=head;
        Node fast=head;
        Node temp=head;
       
        while(fast.next!=null&&fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                while(slow!=temp){
                    temp=temp.next;
                    slow=slow.next;
                }
                return slow.data;
            }
            
        }
        return -1;
    }
}