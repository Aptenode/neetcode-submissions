class Solution {

/*

I'm thinking of using dichotomic search to reduce time complexity to O(log n) and so run through the half number of element of the input. 
I'm gonna use 3 pointers, left right and mid. I'm gonna set left a left, right at the end and mid in the middle.

I'm gonna check if mid's value is Superior than right's value, we are going to move left to mid + 1.
If it's not we move right to mid.
By doing that again and again while left < right we are going to find the minimum value and return mid's value.

*/


/*

         3  4  5  6  1  2
         L     M        R          
         0  1  2  3  4  5


*/

public int findMin(int[] nums) {
    

	int left = 0;
	int right = nums.length - 1;
	int mid = left;

	while(left < right) {
		mid = (right - left) / 2 + left;

		if(nums[mid] > nums[right]) {
			left = mid + 1;
		} else {
			right = mid;
		}
	}

	return nums[left];
}
}