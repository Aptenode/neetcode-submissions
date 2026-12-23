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

        ListNode fastPointer = head;
        ListNode slowPointer = head;        
        int lap = 0;

        // 1 -> 2 -> 3 -> 4 ->
        // S              F             
        //lap=3 // 

        while (fastPointer != null) {
            if (fastPointer.next == slowPointer) {
                return true;
            }
            if (lap % 2 > 0) {
                slowPointer = slowPointer.next;
            }
            lap++;
            fastPointer = fastPointer.next;
        }
        return false;
    }
}
