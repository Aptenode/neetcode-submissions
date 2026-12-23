class Solution {



//time: O(n^2) where we run through each value in worst case 2 time
//space: O(n) where in worst case we can store all the inputs as the result
public List<List<Integer>> threeSum(int[] nums) {
	List<List<Integer>> result = new ArrayList<>();

	Arrays.sort(nums);

	// -4  -1  -1  0  1  2
	//          k  L     R
	//  0   1   2  3  4  5
	//[-1,-1,2][-1,0,1]
	for(int k = 0; k < nums.length - 2; k++) {
		if(k > 0 && nums[k] == nums[k - 1]) {
			continue;
		}

		int left = k + 1;
		int right = nums.length - 1;

		while(left < right) {
			int sum = nums[k] + nums[left] + nums[right];

			if(sum == 0) {
				result.add(Arrays.asList(nums[k], nums[left], nums[right]));

				while(left < right && nums[left] == nums[left + 1]) {
					left++;
				}

				while(left < right && nums[right] == nums[right - 1]) {
					right--;
				}


				left++;
				right--;
			} else if (sum < 0) {
				left++;
			} else {
				right--;
     			}
	

		}

	}

	return result;
}
}