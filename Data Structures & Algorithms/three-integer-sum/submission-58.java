class Solution {

/*

time: O(n^2), where n is the number of element of the input array. We first have to sort the array so it's in best case O(nlogn). After that we have to run through the array one time with one pointer. For each value of this pointer we have to run through the other value once with another loop. O(nlogn) +  O(n^2) =>  O(n^2)

space: O(1) we are going to use recycled the input array and use only primitive value.

*/



/*

Input: nums = [-1,0,1,2,-1,-4]

       -4  -1  -1  0  1  2
                   k   
        0   1   2  3  4  5

[[-1,-1,0],[-1,0,1],[]]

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












