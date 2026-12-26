/* Structure of a linked list node
class Node {
    int data;
    Node next;

    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
*/

class Solution {
    public Node insertInMiddle(Node head, int x) {
        // code here
        Node temp=head;
        int i=0;
        if(temp==null){
            Node node=new Node(x);
            return node;
        }
        if(temp.next==null){
            Node node=new Node(x);
            head.next=node;
            node.next=null;
            return head;
        }
        while(temp!=null){
            i++;
            temp=temp.next;
        }
        int index=(i-1)/2;
        insertat(head,index,x);
        return head;
    }
    public static Node insertat(Node head,int index,int x){
        Node temp=head;
       
       
        
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        Node node=new Node(x);
        node.next=temp.next;
        temp.next=node;
        return head;
    }
}