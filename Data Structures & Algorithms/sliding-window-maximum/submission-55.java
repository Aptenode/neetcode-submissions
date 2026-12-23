class Solution {

/*

I'm thinking of using pointers, with a Deck.
Each time i'm gonna register the best value of the window in the deck and it index, so add them from the last.
Each time the right pointer add a new value (val and index) i'm gonna remove all the smallest value inserted previously that now are on the left of the deck.

When we reach the max size of the window, we make move the left pointers, get the first val of the deck and add it to the final list. And purge the deck of the first value if the index corresponding to the left index.


time: O(n), I'm gonna run through the input once. so n corresponding to the length of the input.
space: O(n) I'm gonna store in worst case all the input in the deck.


*/


private final static int VALUE = 0;
private final static int INDEX = 1;

/*
   1  2  1  0  4  2  6  k = 3
            L     R
   0  1  2  3  4  5  6


deque=[{4,4}{2,5}]

result= 2 2 4 0 0
*/


public int[] maxSlidingWindow(int[] nums, int k) {
	int[] result = new int[nums.length - k + 1];
	
	Deque<int[]> deque = new ArrayDeque<>();

	int left = 0;
	for(int right = 0; right < nums.length; right++) {
		int currentNum = nums[right];

		while(!deque.isEmpty() && currentNum >= deque.getLast()[VALUE]) {
			deque.removeLast();
		}
		
		deque.addLast(new int[] {currentNum, right});
		
		if(right - left + 1 >= k) {
			int[] current = deque.getFirst();

			result[left] = current[VALUE];

			if(current[INDEX] == left) {
				deque.removeFirst();
			}

			left++;
		}
	}

	return result;
}
}








