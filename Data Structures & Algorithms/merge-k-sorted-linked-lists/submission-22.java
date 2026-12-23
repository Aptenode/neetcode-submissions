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
	//                 ^
	//( 1 -> 1 -> 2 -> 3 -> 4 -> 5, [3,6])
	while(lists.length > 1) {
		
		List<ListNode> temporary = new ArrayList<>();
		for(int i= 0; i < lists.length; i+=2) {
			//[3,6]
			//null
			ListNode list1 = lists[i];
			ListNode list2 = null;
			if (i + 1 < lists.length) {
				list2 = lists[i + 1];
			}

			temporary.add(this.mergeLinkedLists(list1, list2));
		}

		lists = temporary.toArray(new ListNode[] {});

	}

	return lists[0];
}


private ListNode mergeLinkedLists(ListNode list1, ListNode list2) {
	
	ListNode start = new ListNode();
	ListNode dummy = start;
	//[1,2,4]
	//       ^
	//[1,3,5]
	//     ^
	//() -> 1 -> 1 -> 2 -> 3 -> 4 -> 5
	//s                    d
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

	if(list1 != null) {
		dummy.next = list1;
	} else if (list2 != null) {
		dummy.next = list2;
	}


	return start.next;
}
}
