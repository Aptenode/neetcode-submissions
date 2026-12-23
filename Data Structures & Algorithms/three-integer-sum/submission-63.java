class Solution {

/*
I'm thinking of using pointers, 3 to be more specific. but first I have to sort the array. 
After that i have to start from the begining with the pointer k. and add left pointer to k + 1, and right to the end of the array.
After doing the sum of the three values behind pointer, if the sum is equal to 0 i'm gonna move the right to right - 1 and left to left + 1 at the same time to find an new equality from the k value. if the sum is inferior to the target so 0 i'm gonna try to 
find higher result and so i'm gonna move only the left pointer to left + 1. on the same pattern if the result i supperior than 0 i'm gonna looking for a smaller result and so i'm gonna move the right pointer.

time: 0(nlogn) where n is the length of the input array. We are going to sort it, we suppose that the best time complexity of Array.sort is n log n. In addition we are going to run through the input with the main loop once so O(n). We have nested loop, that is going to cost O(n^2). I'm thinking so to an O(n^2) complexity.

space: 0(n) we are returning an List<List<Integer>> so in worst case it's gonna store all the input so O(n). In addition we are going to use Array.sort, that I guess create an array of the size of the input in memory.

*/


private final static int TARGET = 0;

/*
 [-4,-1,-1,0,1,2]
      

   -4  -1  -1  0  1  2
    k   L            R
    0   1   2  3  4  5

[[-1, -1, 2][-1, 0, -1]]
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
		
		//todo check if it's <=
		while(left < right) {
			

			int sum = nums[k] + nums[left] + nums[right];

			if(sum == TARGET) {
				result.add(Arrays.asList(nums[k],nums[left], nums[right]));
				while(left < right && nums[left] == nums[left + 1]) {
					left++;
				}

				while(left < right && nums[right] == nums[right - 1]) {
					right--;
				}			

				left++;
				right--;
			} else if( sum < TARGET) {
				left++;
			} else {
				right--;
			}
		}
	
	}

	return result;

}
}