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
        int ans=0;
        HashMap<Node,Integer> hmap=new HashMap<>();
        Node temp=head;
        int i=0;
        int j=0;
        while(temp!=null){
            if(hmap.containsKey(temp)){
                j=hmap.get(temp);
                break;
            }
            else{
                hmap.put(temp,i);
                i++;
            }
            temp=temp.next;
        }
        if(temp==null){
            return 0;
        }
        ans=i-j;
        
        return ans;
    }
}