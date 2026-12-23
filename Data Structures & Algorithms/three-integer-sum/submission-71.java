class Solution {


/*

I'm thinking of an iterative approach with 3 pointers.
First I'm gonna sort the input, second with a main loop i'm gonna define the start point behind the k index.
With a nested loop each time i'm gonna move two other pointers ont the k's left.
The left pointer is going to start at k + 1, and the right at the end of the input.

Each time if the sum == 0 i'm gonna save the values.
I have to handle the duplication, so each time i'm Moving k i'm gonna check that the previous value wasn't same. If it was i'm gonna skip the lap.
The same for the right and left value, if we find a sum == 0 i'm gonna skip the next equal values for each of them.

time: O(n^2) where n is the lenght of the input, we are going to have a nested loop and so run through them twice. We are first going to sort the input but we can simplify O(n^2) + O(nlogn) to O(n^2)
space: O(1) we are going to use only primitive variable, so the auxiliary space is going to cost O(1). But if we think of the return list it's going to be O(n).

*/

private final static int TARGET = 0;


/*
-1,0,1,2,-1,-4

               -4  -1  -1  0  1  2
                           k  L  R

                0   1   2  3  4  5

[[-1,-1,2][-1,0,1]]

*/


public List<List<Integer>> threeSum(int[] nums) {
	Arrays.sort(nums); 	

	List<List<Integer>> result = new ArrayList<>();

	for(int k = 0; k < nums.length - 2; k++) {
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