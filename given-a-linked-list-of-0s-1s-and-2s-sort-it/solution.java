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
        ArrayList<Integer> list=new ArrayList<>();
        Node temp=head;
        int i=0;
        while(temp!=null){
            list.add(temp.data);
            temp=temp.next;
            i++;
        }
        Collections.sort(list);
        head=null;
        while(i>0){
            Node node=new Node(list.get(i-1));
            node.next=head;
            head=node;
            i--;
        }
        return head;
    }
}