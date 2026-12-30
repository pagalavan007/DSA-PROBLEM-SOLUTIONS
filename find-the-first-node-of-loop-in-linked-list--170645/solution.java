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
        HashMap<Node,Integer> hmap=new HashMap<>();
        Node temp=head;
       
        while(temp!=null){
            if(hmap.containsKey(temp)){
                
                return hmap.get(temp);
            }
            else{
                hmap.put(temp,temp.data);
                
            }
            temp=temp.next;
        }
        return -1;
    }
}