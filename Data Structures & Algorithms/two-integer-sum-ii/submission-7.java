class Solution {

/*

        1  2  3  4
        L        R
        0  1  2  3




time: O(n)
space: O(1)


*/


/*

        1  2  3  4
        L  R
        0  1  2  3

t=3

*/

public int[] twoSum(int[] numbers, int target) {
	
	int left = 0;
	int right = numbers.length - 1;

	while(left < right) {
		int sum = numbers[left] + numbers[right];
		if(sum == target) {
			return (new int[] {left + 1, right + 1});
		} else if(sum > target) {
			right--;
		} else {
			left++;
		}
	}

	return new int[] {};
}
}
