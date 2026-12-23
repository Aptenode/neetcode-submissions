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
I'm thinking of splitting the challenge in 3 parts
First we are going to split the list in two sublist.
Second we have to reverse the second list.
Third we have to merge the two list without returning anything.

time: O(n) we are going to run in worst case to the input couple of time sequentially but only once at a time so it's O(n) it's linear.
space: O(1) we are recycling the input so it's not going to cost anything.

*/


/*

2 -> 4 -> 6 -> 8 -> 10 -> null

l1=2 -> 4 -> 6 -> null
l2=8 -> 10 -> null


*/



public void reorderList(ListNode head) {
	
	ListNode l1 = head;
	ListNode l2 = this.getList2(head);
	
	l2 = this.reverseList(l2);

	this.mergeListes(l1, l2);
}



/*

l1=2 -> 4 -> 6 -> null
        l1
l2=8 -> 10 -> null
        l2
2 -> 8 -> 4 -> 10 -> null


 


tmp1=6 -> null

tmp2=null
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
prev=10 ->
tmp=null

10-> 8 -> null

head=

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

()-> 2 -> 4 -> 6 -> 8 -> 10 -> null
 s       f
*/

/*

()->2->4->6->8
sf
*/


private ListNode getList2(ListNode head) {
	ListNode start = new ListNode(0, head);

	ListNode fast = start;
	ListNode slow = start;

	while(fast != null && fast.next != null) {
		fast = fast.next.next;
		slow = slow.next;
	}

	ListNode tmp = slow.next;

	slow.next = null;	
	
	return tmp;
}

}
