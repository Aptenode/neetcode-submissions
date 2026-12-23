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
	if (lists.length < 1) {
		return null;
	}

	//[[1,2,4],[1,3,5],[3,6]]

	while(lists.length > 1) {
		List<ListNode> temp = new ArrayList();
		
		//[[1,2,4],[1,3,5],[3,6]]
		//                   i
		// l1=[1,2,4] l2=[1,3,5]
		// tmp= ( 1 -> 1 -> 2 -> 3 ->  4 -> 5 -> null, 3 -> 6 -> null)
		//    0       1      2
		//tmp= 
		for(int i = 0; i < lists.length; i+=2) {
			ListNode list1 = lists[i];
			ListNode list2 = null;
			if (i + 1 < lists.length) {
				list2 = lists[i + 1];
			}

			temp.add(this.mergeLinkedList(list1, list2));
		}
		
		lists = temp.toArray(new ListNode[] {});
	}	

	return lists[0];

}

private ListNode mergeLinkedList(ListNode l1, ListNode l2) {
	ListNode start = new ListNode();
	ListNode dummy = start;

	// l1= 1 -> 2 -> 4 -> null 
	//                    ^
	// l2= 1 -> 3 -> 5 -> null
        //               ^
	//() -> 1 -> 1 -> 2 -> 3 ->  4 -> 5 -> null
	//s                          ^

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


	if (l1 != null) {
		dummy.next = l1;
	} else if (l2 != null) {
		dummy.next = l2;
	}

	return start.next;
}

}
