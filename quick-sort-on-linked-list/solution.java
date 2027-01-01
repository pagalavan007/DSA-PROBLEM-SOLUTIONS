/* Structure of linked list Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
};*/
class Solution {
    public static Node quickSort(Node head) {
        // code here
        if(head==null||head.next==null){
            return head;
        }
        Node pivot=partition(head);
        Node prev=null;
        Node temp1=head;
        while(temp1!=pivot){
            prev=temp1;
            temp1=temp1.next;
        }
        
        Node right=pivot.next;
        if(prev!=null){
            prev.next=null;
        }
        pivot.next=null;
        Node leftSorted=null;
        if(prev!=null){
          leftSorted=quickSort(head);
        }
        Node rightSorted=quickSort(right);
        if(leftSorted!=null){
            Node temp=leftSorted;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=pivot;
            pivot.next=rightSorted;
            head=leftSorted;
        }
        else{
            
            pivot.next=rightSorted;
            head=pivot;
        }
        return head;
        
        
    }
    public static Node partition(Node head){
        Node i=head;
        Node pivot=head;
        Node j=head.next;
        while(j!=null){
            if(j.data<=pivot.data){
                i=i.next;
                int temp=i.data;
                i.data=j.data;
                j.data=temp;
            }
            j=j.next;
        }
        int temp=i.data;
        i.data=pivot.data;
        pivot.data=temp;
        return i;
    }
}