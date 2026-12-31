/*
class Node {
    int data;
    Node next;

    Node(int d)
    {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node segregate(Node head) {
        // code here
        Node zerohead=new Node(-1);
        Node onehead=new Node(-1);
        Node twohead=new Node(-1);
        Node zero=zerohead;
        Node one=onehead;
        Node two=twohead;
        Node temp=head;
        while(temp!=null){
            if(temp.data==0){
                zero.next=temp;
                zero=temp;
            }
            if(temp.data==1){
                one.next=temp;
                one=temp;
            }
            if(temp.data==2){
                two.next=temp;
                two=temp;
            }
            temp=temp.next;
        }
        head=(zerohead.next!=null)?zerohead.next:(onehead.next!=null)?onehead.next:twohead.next;
        zero.next=(onehead.next!=null)?onehead.next:twohead.next;
        one.next=(twohead.next!=null)?twohead.next:null;
        two.next=null;
        return head;
    }
}