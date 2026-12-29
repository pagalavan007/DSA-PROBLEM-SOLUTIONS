/* Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public boolean detectLoop(Node head) {
        // code here
        HashMap<Node,Integer> map=new HashMap<>();
        Node temp=head;
        while(temp!=null){
            if(map.containsKey(temp)==true){
                return true;
            }
            else{
                map.put(temp,1);
            }
            temp=temp.next;
            
        }
        return false;
    }
}