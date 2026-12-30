/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int val) {
        data = val;
        next = null;
    }
} */
class Solution {
    public static void removeLoop(Node head) {
        Node slow = head;
        Node fast = head;
        Node temp = head;
        while (fast.next!= null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                

                // Find the starting node of the loop
                while (temp != slow) {
                    temp = temp.next;
                    slow = slow.next;
                }

                // Find the last node of the loop
                while (slow.next != temp) {
                    slow = slow.next;
                }

                slow.next = null;
                return;
            }
        }
    }
}