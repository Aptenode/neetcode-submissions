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

/*     
    time: O(N)
    space: O(1)
 [0,1,2,3]
        ^
3->2->1->0->null
tmp=null
prev=3

*/

class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode previous = null;
        
        while(head != null) {
            ListNode tmp = head.next;
            head.next = previous;
            previous = head;
            head = tmp;
        }

        return previous;
    }
}
