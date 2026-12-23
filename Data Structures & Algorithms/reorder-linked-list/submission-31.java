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
I'm thinking of three process to do it by recycling the current input.
First split the list in two list
Second take the second list and reverse it.
Third merge the two list first on two element from each other list.



time: O(n) We have to run first on each element once so O(n) after we have to run on only half element so O(n / 2) and after we have to run through both split listes so it's O(n / 2 + n / 2); So   O(n) +  O(n / 2) +  O(n / 2 + n / 2) => O(n)

space: O(1) we are recycling the input, no additionnal space is required.

*/



/*

2 -> 4 -> 6 -> 8 -> 10 -> null

2 -> 4 -> 6 -> null
8 -> 10 -> null


*/

public void reorderList(ListNode head) {
	ListNode list1 = head;
	ListNode list2 = this.getList2(head);

	list2 = this.reverseLinkedList(list2);
	
	this.mergeLists(list1, list2);
}


/*



l1 = 2 -> 4 -> 6 -> null
          ^

l2 = 8 -> 10 -> null
          ^ 


tmp1= 4 -> 6 -> null
tmp2= 10 -> null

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
8 -> 10 -> null
     ^
10 -> 8 -> null

tmp null
previous 10 ->

*/

private ListNode reverseLinkedList(ListNode head) {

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

() -> 2 -> 4 -> 6 -> 8  -> null
^          s         f 


*/

private ListNode getList2(ListNode head) {
	ListNode start = new ListNode(0, head);

	ListNode slow = start;
	ListNode fast = start;
	

	while(fast != null && fast.next != null) {
		fast = fast.next.next;
		slow = slow.next;
	}
	ListNode list2 = slow.next;
	
	slow.next = null;	

	return list2;
}



}






