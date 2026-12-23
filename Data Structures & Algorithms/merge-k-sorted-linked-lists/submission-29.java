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
[1,2,4],[1,3,5],[3,6]

[112345][3,6]


time:O(n^2)
space:O(n)


*/



/*
[1,2,4],[1,3,5],[3,6]
                 ^

tmp=[(1,1,2,3,4,5), 3,6]

*/

public ListNode mergeKLists(ListNode[] lists) {
	if(lists.length == 0) {
		return null;
	}

	
	while(lists.length > 1) {
		List<ListNode> tmp = new ArrayList<>();
		for(int i = 0; i < lists.length; i+=2) {
			ListNode l1 = lists[i];
			ListNode l2 = null;	
			if(i + 1  < lists.length) {
				l2 = lists[i + 1];
			}

			ListNode mergedList = this.mergeTwoLists(l1, l2);
			tmp.add(mergedList);
		}
		lists = tmp.toArray(new ListNode[tmp.size()]);
	}


	return lists[0];
}


/*

l1=1->2->4->null
            ^
l2=null
         ^ 

() 1->2->4->null

s                  ^
 




*/

private ListNode mergeTwoLists(ListNode l1, ListNode l2) {
	ListNode dummy = new ListNode();
	ListNode tmp = dummy;
	
	while(l1 != null && l2 != null) {
		
		if(l1.val <= l2.val) {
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

	return dummy.next;
}



}
