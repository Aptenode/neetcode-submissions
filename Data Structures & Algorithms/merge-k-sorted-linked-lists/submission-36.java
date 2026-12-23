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

/*
[1,2,4],[1,3,5],[3,6],[3,6]
     ^       ^


[1,2,4],
 ^

[1,3,5]
 ^

time: O(nlogn)
space: O(1)


*/


/*

[[1,1,2,3,4,5],[3,6]]                 
       ^
   0             1      2


*/

public ListNode mergeKLists(ListNode[] lists) {
	if(lists.length == 0) {
		return null;
	}

	while(lists.length > 1) {

		List<ListNode> currentLists = new ArrayList<>();
		for(int i = 0; i < lists.length; i+=2) {
			ListNode l1 = lists[i];
			ListNode l2 = null;

			if(i + 1 < lists.length) {
				l2 = lists[i + 1];
			}

			ListNode mergedLists = this.mergeTwoLists(l1, l2);
			currentLists.add(mergedLists);
		}

		lists = currentLists.toArray(new ListNode[currentLists.size()]);	

	}
	
	return lists[0];
}


/*

[1,2,4],
        ^

[1,3,5]
     ^


() -> 1 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
s                         ^
 
*/

private ListNode mergeTwoLists(ListNode l1, ListNode l2) {
	ListNode start = new ListNode();
	ListNode tmp = start;


	while(l1 != null && l2 != null) {
		int val1 = l1.val;
		int val2 = l2.val;

		if(val1 <= val2) {
			tmp.next = l1;
			l1 = l1.next;
		} else {
			tmp.next = l2;
			l2 = l2.next;
		}
		tmp = tmp.next;
	}

	if(l1 != null) {
		tmp.next = l1;
	} else if(l2 != null) {
		tmp.next = l2;
	}
	

	return start.next;
}

}










