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
    public ListNode reverseList(ListNode head) {
        if (head == null) {
            return null;
        }
        //null 0 -> 1 -> 2 -> 3
        //     ^
        // current : 0
        // previous: null
        // null 0 -> 1 -> 2 -> 3
        
        ListNode previousElement = null;
        ListNode currentElement = head;

        while(currentElement != null) {
           ListNode tmp = currentElement.next;
           currentElement.next = previousElement;
           previousElement = currentElement;
           currentElement = tmp;
        }
        return previousElement;
    }
}
