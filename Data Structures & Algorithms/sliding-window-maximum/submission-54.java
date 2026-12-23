class Solution {

/*
I'm thinking of using a Deque<int[]> with a sliding window algorithm. So with two pointers we are going to register values of the window in the map from the last. If a each new value, the current val is higher than what it is in the deck, we prune each smallest value. Each time we are move the left pointer we check that the deque highest value wasn't before or at the previous left index. So with a main loop we make move our window, and with a nested loop we keep update the deque. Each time we move left, we add the record to a result array.


time: O(n) where n is the number of element, we are going to run each of them once.

space: O(n), we are going in worst case, to store all the input's value in the deque.

*/


/*
[1,2,1,0,4,2,6], k = 3

         1  2  1  0  4  2  6  k = 3
               L     R
         0  1  2  3  4  5  6
   res=  2  2  0  0  0

deque=[[4,4]]


*/


private final static int VALUE = 0;
private final static int INDEX = 1;

public int[] maxSlidingWindow(int[] nums, int k) {
	// edges cases

	Deque<int[]> deque = new ArrayDeque<>();
	int[] result = new int[nums.length - k + 1];

	int left = 0;
	for(int right = 0; right < nums.length; right++) {
		int rightVal = nums[right];
		
		while(!deque.isEmpty() && rightVal >= deque.getLast()[VALUE]) {
			deque.removeLast();
		}
		
		deque.addLast(new int[] {rightVal, right});


		if(right - left + 1 >= k) {
			int[] current = deque.getFirst();
			if(current[INDEX] == left) {
				deque.removeFirst();
			}
			result[left++] = current[VALUE];
		}
	}

	return result;
}
}









