class Solution {

/*
I'm thinking of using pointers. First I have to sort the input array to be able to have the highest value to the right. I'm going to use a main loop that is going to defined and move the k pointer. A second loop will be in charge to move the left and right pointers. The complexe part it's to avoid duplications. I'm going to move the left and the right pointer based on the sum of all the index values, if it's < 0 i'm gonna make move the left pointer to the right…

time: O(n^2) where n is the number of element of the input. We are going to run through each of them twice approximatively. first with the k pointer and second with the left and right pointers. In addition we have the sorting that cost O(nlogn). So O(nlogn)+O(n^2) => O(n^2) 

space: O(n) we are going to store in worst case all the input in the result, aside we are using only primitive variable.


*/

private final static int TARGET = 0;



/*
 -4   -1  -1   0   1   2  2
       k       L       R
  0    1   2   3   4   5

[[-1,-1,2]]

*/
public List<List<Integer>> threeSum(int[] nums) {

	List<List<Integer>> result = new ArrayList<>();

	Arrays.sort(nums);

	for(int k = 0; k < nums.length - 2; k++) {
		//handle duplication with k
		if(k > 0 && nums[k - 1] == nums[k]) {
			continue;
		}

		int left = k + 1;
		int right = nums.length - 1;

		while(left < right) {
			int sum = nums[k] + nums[left] + nums[right];

			if(sum == TARGET) {
				result.add(Arrays.asList(nums[k], nums[left], nums[right]));
				while(left < right && nums[left] == nums[left + 1]) {
					left++;
				}

				while(left < right && nums[right] == nums[right - 1]) {
					right--;
				}

				left++;
				right--;
			} else if(sum < TARGET) {
				left++;
			} else {
				right--;
			}
		}
		
	}
    return result;
}
}
