/* Structure of a Linked List Node
class Node {
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}*/

class Solution {
    Node divide(Node head) {
        // code here
        HashMap<Integer,Integer> hmap=new HashMap<>();
        Node temp=head;
        int i=0;
        while(temp!=null){
            hmap.put(i,temp.data);
            i++;
            temp=temp.next;
        }
        i--;
        Node dummy=new Node(-1);
        Node tail=dummy;
        for(int x=0;x<=i;x++){
            if(hmap.get(x)%2==0){
                int val=hmap.get(x);
                Node node=new Node(val);
                tail.next=node;
                tail=node;
            }
        }
        for(int x=0;x<=i;x++){
            if(hmap.get(x)%2==1){
                int val=hmap.get(x);
                Node node=new Node(val);
                tail.next=node;
                tail=node;
            }
        }
        
        return dummy.next;
    }
}