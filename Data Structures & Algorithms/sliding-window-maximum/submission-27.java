class Solution {
public int[] maxSlidingWindow(int[] nums, int k) {
	if (k > nums.length) {
		throw new IllegalArgumentException("These inputs are incorrects");
	}

	int[] result = new int[nums.length - k + 1];
	Deque<Integer> queue = new ArrayDeque<>();
	
	//1 2 1 0 4 2 6 // k = 3
	//    L   R	
//    index//4
//   valeur//4

	int left = 0;
	for(int right = 0; right < nums.length; right++) {
		while(!queue.isEmpty() && nums[right] > nums[queue.getLast()]) {
			queue.removeLast();
		}
		queue.addLast(right);

		if (left > queue.getFirst()) {
			queue.removeFirst();
		}

		if (right + 1 >= k) {
			result[left++] = nums[queue.getFirst()];
		}
	}

	return result;
}  	
}
           