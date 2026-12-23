class Solution {

/*

I'm thinking of using a two pointers approach. So i'm gonna use main loop with a k pointer, for each run, i'm gonna use two pointers right and left. and so im' gonna sum the value behind each pointer, if it's equal to the target so 0, i can save the values and move the pointers. if it's inferior i'm gonna move only the left, and else only the right.


time: O(n^2) where n is the length of the input, i'm gonna run through them with k pointer, and with a nest loop i'm gonna move left and right.
space: O(n) i'm gonna store the result in a list of list of integer, in worst case i'm gonna store all the input.


*/

private final static int TARGET = 0;


/*
-4  -1  -1  0  1  2
     k   L        R
 0   1   2  3  4  5



*/

public List<List<Integer>> threeSum(int[] nums) {
	List<List<Integer>> result = new ArrayList<>();

	Arrays.sort(nums);

	for(int k = 0; k < nums.length - 2; k++) {
		if(k > 0 && nums[k - 1] == nums[k]) {
			continue;
		}		


		int left = k + 1;
		int right = nums.length - 1;

		while(left < right) {
			int num = nums[k] + nums[left] + nums[right];

			if(num == TARGET) {
				result.add(Arrays.asList(nums[k], nums[left], nums[right]));
				
				while(left < right && nums[left] == nums[left + 1]) {
					left++;
				}

				while(left < right && nums[right] == nums[right - 1]) {
					right--;
				}
	
				left++;
				right--;
			} else if(num < TARGET) {
				left++;
			} else {
				right--;
			}
		}
	}

	return result;        
}
}
