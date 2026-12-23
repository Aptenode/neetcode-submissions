class Solution {

/*

I'm thinking of using 3 pointers, first we are going to sort the input array. the first is Moving with the main loop. And these last left and right are going to move with a nest loop. If the sum behind the indices values is equal to zero, i'm gonna store it in a List<List<Integer>> of result. If sum is < 0 i'm gonna move the left pointer to the right. And if sum > 0 i'm gonna move the right to the left. We have to handle duplication, by skiping for the first pointer the same value back to back. On the same principle for the two other pointers, we have when a sum = 0, to skip the next value if it's the same than previously.

time: O(n^2) where n is the length of the input, we are going to have nested loop, two run with first pointer on approximatively all the sample, and an other nested loop to make move the right and left pointer on all the sample to.

space: O(1) we are going to use only pritimive value, but if we include the result, it's gonna be O(n) where n is the length of the input, in worst case we are going to store all the input in the result.

*/

private final static int TARGET = 0;



/*

-4  -1  -1  0  1  2
     k      L  R
 0   1   2  3  4  5


[[-1,-1,2]]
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
				result.add(Arrays.asList(nums[k],nums[left], nums[right]));
				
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




