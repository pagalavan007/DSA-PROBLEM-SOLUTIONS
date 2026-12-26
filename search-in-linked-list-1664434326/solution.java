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
    public boolean searchKey(Node head, int key) {
        // Code here
        Node temp=head;
        if(temp.data==key){
            return true;
        }
        while(temp.data!=key){
           
            if(temp.next==null){
                break;
            }
            temp=temp.next;
            if(temp.data==key){
                return true;
            }
           
        }
        
        return false;
    }
}