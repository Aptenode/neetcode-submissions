class Solution {

/*     
    time: O(n)
    space: O(n)


[1,2,1,0,4,2,6], k = 3


1  2  1  0  4  2  6
LR
0  1  2  3  4  5  6
deque=[6]

2  2  4  4  6
0  1  2  3  4
Sliding window + monotonic deque

*/

public int[] maxSlidingWindow(int[] nums, int k) {
	Deque<Integer> deque = new ArrayDeque<>();
	int[] result = new int[nums.length - k + 1];


	int left = 0;
	for(int right = 0; right < nums.length; right++) {
		int rightValue = nums[right];
		while(!deque.isEmpty() && rightValue >= nums[deque.getLast()]) {
			deque.removeLast();
		}

		deque.addLast(right);

		if(right - left + 1 == k) {
			result[left] = nums[deque.getFirst()];
			if(left == deque.getFirst()) {
				deque.removeFirst();
			}

			left++;
		}
	}

	return result;
}
}
