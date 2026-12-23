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

So I'm thinking of three step.
First I need to split the list in two others list.
Second, I must reverse the second list.
Third I need to merge the two list.


time: O(n) I'm gonna run through all the input element once. First to split the input in two list O(n). Second I gonna run thourgh the half of the second list to reverse each element so it's O(n/2). Finaly i'm gonna merge the two list to reorder it so it's O(n) and so O(n) + O(n/2) + O(n) = O(n).

space: O(1) I'm recycling the input so I don't need extra memory aside primitive variable.

*/

public void reorderList(ListNode head) {
	ListNode list1 = head;
	ListNode list2 = this.getList2(head);
	
	list2 = this.reverseList(list2);

	this.mergeListes(list1, list2);
}


/*

2 -> 4 -> 6 -> null
     ^
8 -> 10 -> null
     ^

2 -> 8 -> 4 ->

*/


private void mergeListes(ListNode l1, ListNode l2) {
		
	while(l1 != null && l2 != null) {
		ListNode tmp1 = l1.next;
		ListNode tmp2 = l2.next;
		
		l1.next = l2;
		l2.next = tmp1;

		l1 = tmp1;
		l2 = tmp2;
	}

}



/*

8 -> 10 -> null
           ^
10 -> 8 -> null
tmp = null

prev = 10
*/

private ListNode reverseList(ListNode head) {
	ListNode previous = null;

	while(head != null) {
		ListNode tmp = head.next;
		head.next = previous;
		previous = head;
		head = tmp;
	}

	return previous;
}


/*
        2 -> 4 -> 6 -> 8 -> 10 -> null
	
()-> 2 -> 4 -> 6 -> 8 -> 10 -> null
^              s         f
2 -> 4 -> 6 -> null
8 -> 10 -> null
*/

private ListNode getList2(ListNode head) {
	ListNode start = new ListNode(0, head);

	ListNode slow = start;
	ListNode fast = start;	
	
	while(fast != null && fast.next != null) {
		slow = slow.next;
		fast = fast.next.next;
	}

	ListNode list2 = slow.next;
	slow.next = null;
	
	return list2;
}




}



































