/* Structure of Linked List Node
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
    Node reverseList(Node head) {
        // code here
       List<Integer> temp=new ArrayList<>();
       Node curr=head;
       int i=0;
       while(curr!=null){
           i++;
           temp.add(curr.data);
           curr=curr.next;
           
       }
       
       Node curr2=head;
       while(curr2!=null){
           if(i>0){
           i--;
           curr2.data=temp.get(i);
           curr2=curr2.next;
           
           }
           
       }
       return head;
    }
    
}