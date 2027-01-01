/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}*/
class Solution {
    public Node removeDuplicates(Node head) {
        // code here
        Node temp=head;
        Node prev=head;
        HashSet<Integer> set=new HashSet<>();
        while(temp!=null){
            if(set.contains(temp.data)){
                prev.next=temp.next;
            }
            else{
                set.add(temp.data);
                prev=temp;
            }
            temp=temp.next;
        }
        
        return head;
    }
}