
// two pointer pattern because the array is sorted
// Time complexity: O(n) because running through my array o n variable elements, it's linear
// Space complexity: O(1) because i'm story value in fix array and basic variable. it's fixe

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        if (numbers == null) {
            throw new IllegalArgumentException("The input array can't be null");
        }

        int left = 0;
        int right = numbers.length - 1;


        // A + B = target
        // target - A = B 
        // [1,2,3,4] t:3


        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum < target) {
                left++;
                continue;
            }

            if (sum > target) {
                right--;
                continue;
            }

            if (sum == target) {
                return new int[] {left + 1, right + 1};
            }
        }

        return new int[] {};
    }
}
