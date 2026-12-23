class Solution {




public int[] maxSlidingWindow(int[] nums, int k) {

	Deque<Integer> deque = new ArrayDeque<>();
	int[] result = new int[nums.length - k  + 1];

	

	//1  2  1  0  4  2  6 //k=3
	//         L     R
	//0  1  2  3  4  5  6
	//[4,2]
	//[2,2,4]

	int left = 0;
	for(int right = 0; right < nums.length; right++) {
		int rightVal = nums[right];

		while(!deque.isEmpty() && rightVal > nums[deque.getLast()]) {
			deque.removeLast();
		}
		deque.addLast(right);

		if (right - left + 1 >= k) {
			result[left++] = nums[deque.getFirst()];
		}

		if (left > deque.getFirst()) {
			deque.removeFirst();
		}

	}

	return result;
} 

}
