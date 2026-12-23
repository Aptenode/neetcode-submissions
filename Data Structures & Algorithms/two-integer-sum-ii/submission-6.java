
class Solution {


/*

I'm thinking of Something with two pointers.

And so, Because it's sorted in ascending order, we can move the right, so decrease it if our sum is > target and increase left if it is < target.

target 3
1,2,3,4
L     R
sum=4

time: O(n) where n is the number of elements from the input, and so we are running through them once.
space: O(1), we are going to use only primitive value.
*/


/*

target 3
1,2,3,4
L R
sum=3
0 1 2 3

res[1,2]
*/

public int[] twoSum(int[] numbers, int target) {
	
	int left = 0;
	int right = numbers.length - 1;

	while(left < right) {
		int sum = numbers[left] + numbers[right];

		if(sum == target) {
			return new int[] {left + 1, right + 1};
		} else if (sum < target) {
			left++;	
		} else {
			right--;
		}
	}

	return new int[] {};
}
}