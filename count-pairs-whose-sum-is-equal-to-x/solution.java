/*Structure of a link list node
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}*/

class Solution {
    public int countPairs(Node head1, Node head2, int x) {
        // code here
        Node temp1=head1;
        Node temp2=head2;
        int count=0;
        HashSet<Integer> map=new HashSet<>();
        while(temp1!=null){
            map.add(temp1.data);
            temp1=temp1.next;
        }
        
        while(temp2!=null){
            if(map.contains(x-temp2.data)){
                count++;
            }
            temp2=temp2.next;
        }
        return count;
    }
}