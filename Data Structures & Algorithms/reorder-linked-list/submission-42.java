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
    time: O(n)
    space: O(1)

2  4  6  8  10
      s     f


l1= 2  4  6
l2=10  8



*/


public void reorderList(ListNode head) {
	ListNode l1 = head;
	ListNode l2 = this.splitList(head);
	l2 = this.reverseList(l2);

	this.mergeLists(l1, l2);
}

/*

l1= 2  4  6
          ^

l2=10  8
          ^

2   10   4  8   6
*/

private void mergeLists(ListNode l1, ListNode l2) {
	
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
8  10  null
^
null 8 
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
2  4  6  8
      s     f
*/

private ListNode splitList(ListNode head) {
	ListNode slow = head;
	ListNode fast = head;

	while(fast != null && fast.next != null) {
		slow = slow.next;
		fast = fast.next.next;
	}

	ListNode l2 = slow.next;
	slow.next = null;
	return l2;
}

}











