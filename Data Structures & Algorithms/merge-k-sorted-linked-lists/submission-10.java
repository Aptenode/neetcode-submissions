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
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length < 1) {
            return null;
        }

      
        while(lists.length > 1) {
            List<ListNode> tmp = new ArrayList<>();

            for (int i = 0; i < lists.length; i+=2) {
                ListNode list1 = lists[i];
                ListNode list2 = null;
                if (i + 1 < lists.length) {
                    list2 = lists[i + 1];
                }
                tmp.add(this.mergeLists(list1, list2));
            }
            lists = tmp.toArray(new ListNode[0]);
        }
        return lists[0];
    }


    private ListNode mergeLists(ListNode list1, ListNode list2) {
        ListNode start = new ListNode();
        ListNode dummy = start;

        while(list1 != null && list2 != null) {
            int val1 = list1.val;
            int val2 = list2.val;

            if (val1 <= val2) {
                dummy.next = list1;
                list1 = list1.next;
            } else {
                dummy.next = list2;
                list2 = list2.next;
            }

            dummy = dummy.next;
        }

        if (list1 != null) {
            dummy.next = list1;
        } else if (list2 != null) {
            dummy.next = list2;
        }

        return start.next;
    }
}
