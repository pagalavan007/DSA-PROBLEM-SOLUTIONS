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
        List<Integer> temp=new ArrayList<>();
        Node curr=head;
        
        
        while(curr!=null){
            temp.add(curr.data);
            
            curr=curr.next;
        }
        Node curr2=head;
        Node prev=null;
        while(curr2!=null){
            Node next=curr2.next;
            curr2.next=prev;
            prev=curr2;
            curr2=next;
        }
        List<Integer> temp2=new ArrayList<>();
        Node curr3=prev;
        
        while(curr3!=null){
            temp2.add(curr3.data);
            
            curr3=curr3.next;
        }
        if(temp.equals(temp2)){
            return true;
        }
        return false;
        
    }
}