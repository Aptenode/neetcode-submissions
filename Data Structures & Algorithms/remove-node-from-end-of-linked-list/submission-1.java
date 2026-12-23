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
        // [1,2,3,4], n = 2
        int listLength = 0;
        ListNode tmp = head;
        while (tmp != null) {
            tmp = tmp.next;
            listLength++;
        }
        // [1,2,3,4], n = 2, l=4

        ListNode start = head;
        //1 -> 2 -> 3 -> 4 -> null // n = 2, l=4
        //s
        //                     ^ 
        //previous = 4 -> null; // counter = 4;
        //1 -> 2 -> 4 -> null
        ListNode previous = null;

        int counter = 0;
        while (head != null) {
            if (counter == (listLength - n)) {
                if (previous == null) {
                    start = head.next;
                } else {
                    previous.next = head.next;
                }
            } else {
                previous = head;
            }
            head = head.next;
            counter++;
        }
        return start;
    }
}
 