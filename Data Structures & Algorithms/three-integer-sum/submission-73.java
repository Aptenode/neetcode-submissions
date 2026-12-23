class Solution {

/*     
    time: O(n²)
    space: O(n) due to sorting.

-4,-1,-1,0,1,2
       K LR
 0  1  2 3 4 5
*/

private final int TARGET = 0;

public List<List<Integer>> threeSum(int[] nums) {
	List<List<Integer>> result = new ArrayList<>();

	Arrays.sort(nums);

	for(int k = 0; k < nums.length - 2; k++) {
		if(k > 0 && nums[k] == nums[k - 1]) {
			continue;
		}
		int left = k + 1;
		int right = nums.length - 1;

		while(left < right) {
			long sum = ((long) nums[k] + nums[left] + nums[right]);
			if(sum == TARGET) {
				result.add(Arrays.asList(nums[k] , nums[left] , nums[right]));
				while(left < right && nums[left] == nums[left + 1]) {
					left++;
				}

				while(left < right && nums[right] == nums[right - 1]) {
					right--;
				}

				left++; 
				right--;
			} else if(sum > TARGET) {
				right--;
			} else {
				left++;
			}
		}
	}


    	return result;
}
}
