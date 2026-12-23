/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode firstPointer = head;
        ListNode secondPointer = head;
        ListNode previousNode = null;
        int counter = 0;

        //1 -> 2 -> 3 -> 4 -> null, n = 2
        //s
        //          ^         ^
        // previous = 2 -> 4 // counter=4
        while (secondPointer != null) {
            if (counter >= n) {
                previousNode = firstPointer;
                firstPointer = firstPointer.next;
            }
            secondPointer = secondPointer.next;
            counter++;
        }

        if (previousNode == null) {
            head = head.next;
        } else {
            previousNode.next = firstPointer.next;
        }

        return head;
    }
}
 