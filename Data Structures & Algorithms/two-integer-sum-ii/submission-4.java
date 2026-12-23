

class Solution {
public int[] twoSum(int[] numbers, int target) {

	if (numbers.length < 2) {
		throw new IllegalArgumentException("The input is not correct");
	}

	int left = 0;
	int right = numbers.length - 1;

	while(left < right) {
		int sum = numbers[left] + numbers[right];

		if (sum == target) {
			return new int[] {left + 1, right + 1};
		} else if (sum > target) {
			right--;
		} else {
			left++;
		}
	}

	return new int[] {};
}
}
