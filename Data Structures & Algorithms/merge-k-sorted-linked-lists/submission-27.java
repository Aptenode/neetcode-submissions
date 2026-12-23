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

//time: O(nlogn) where n is the number of elements of all the lists
//space: O(n) where n is the number of elements that we are going to store temporary


//run through all the lists 2 by 2 and merge the two current list in an temporary list and erase the current list by the temporary


/*

[[1->1->2->3->4->5],[3,6]]
            ^
// 0        1         2
l1=[1,2,4]
l2=[1,3,5]
currentNodes=1->1->2->3->4->5->null



*/

public ListNode mergeKLists(ListNode[] lists) {
	if(lists.length < 1) {
		return null;
	}


	while(lists.length > 1) {
		List<ListNode> currentNodes = new ArrayList<>();
		for(int i = 0; i < lists.length; i+=2) {
			ListNode list1 = lists[i];
			ListNode list2 = null;
			
			if(i + 1 < lists.length) {
				list2 = lists[i + 1];
			}
			currentNodes.add(mergeLists(list1, list2));		
		}
		
		lists = currentNodes.toArray(new ListNode[] {});
	}

	return lists[0];
}


/*
l1=[1->2->4->null
             ^
l2=[1->3->5->null
          ^
()->1->1->2->3->4->5->null

s               d
*/

private ListNode mergeLists(ListNode l1, ListNode l2) {
	ListNode start = new ListNode();
	ListNode dummy = start;

	while(l1 != null && l2 != null) {
		int val1 = l1.val;
		int val2 = l2.val;

		if(val1 <= val2) {
			dummy.next = l1;
			l1 = l1.next;
		} else {
			dummy.next = l2;
			l2 = l2.next;
		}
		dummy = dummy.next;
	}

	if(l1 != null) {
		dummy.next = l1;
	} else if(l2 != null) {
		dummy.next = l2;
	}

	return start.next;
}

}






















