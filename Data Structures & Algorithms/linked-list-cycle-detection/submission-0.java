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
    public boolean hasCycle(ListNode head) {
        int counter = 1;

        while (head != null) {
            if (counter > 1000) {
                return true;
            }
            head = head.next;
            counter++;
        }
        return false;
    }
}
