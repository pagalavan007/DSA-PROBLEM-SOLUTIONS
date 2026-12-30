/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}*/

class Solution {
    public int lengthOfLoop(Node head) {
        // code here
        Node slow=head;
        Node fast=head;
        while(fast.next!=null&&fast.next.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            
            if(slow==fast){
                int count=1;
                fast=fast.next;
                while(slow!=fast){
                    count++;
                    fast=fast.next;
                    
                }
            return count;
            }
        }
        return 0;
    }
}